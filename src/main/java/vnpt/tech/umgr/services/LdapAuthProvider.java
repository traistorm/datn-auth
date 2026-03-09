package vnpt.tech.umgr.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import vnpt.tech.ldap.LdapClient;
import vnpt.tech.umgr.models.Role;
import vnpt.tech.config.ApplicationProperties;
import vnpt.tech.umgr.models.User;
import vnpt.tech.umgr.models.Role;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
@EnableConfigurationProperties(ApplicationProperties.class)
public class LdapAuthProvider implements AuthenticationProvider {
    private static final Logger logger = LoggerFactory.getLogger(LdapAuthProvider.class);
    private LdapClient ldapClient;
    private UserService userService;
    private RoleService roleService;

    private final ApplicationProperties applicationProperties;

    public LdapAuthProvider(LdapClient ldapClient, UserService userService, RoleService roleService, ApplicationProperties applicationProperties) {
        this.ldapClient = ldapClient;
        this.userService = userService;
        this.roleService = roleService;
        this.applicationProperties = applicationProperties;
    }

    public User authenticate(String email, String password) {
        User user = handleLDAP(email, password);
        logger.info("Authenticating by LDAP: {} {}", email, password);
        return user;
    }

    public User handleLDAP(String email, String password) {
        if(!applicationProperties.getLdap().isEnabled()) {
            return null;
        }

        User userLDAP = null;
        String checkLDAP = ldapClient.authenticate(email, password);
        if(checkLDAP != null) {
            userLDAP = userService.getByEmail(email);
            if(userLDAP == null) {
                // inser new user
                userLDAP = new User();
                userLDAP.setEmail(email);
                userLDAP.setEncryptedPassword(password);
                userLDAP.setFullName(checkLDAP);
                Set<Role> defaultRoles = roleService.getDefaultRole();
                if(defaultRoles !=null){
                    userLDAP.setRoles(defaultRoles);
                }
                userLDAP = userService.createLdapUser(userLDAP);
            }
        }
        return userLDAP;
    }
}
