package vnpt.tech.umgr.services;

import io.github.jhipster.config.JHipsterProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vnpt.tech.masterdata.models.Area;
import vnpt.tech.masterdata.repositories.AreaRepository;
import vnpt.tech.umgr.models.Privilege;
import vnpt.tech.umgr.models.Role;
import vnpt.tech.umgr.models.User;
import vnpt.tech.exceptions.InvalidCredentialsException;
import vnpt.tech.constants.UserConstant;
import vnpt.tech.umgr.repositories.UserRepository;
import vnpt.tech.umgr.utils.SecurityUtils;

import javax.transaction.Transactional;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Created by quocvi3t on 11/15/17.
 */
@Service
@Transactional
public class AuthService {


    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    private final UserService userService;
    private final long tokenValidityInMilliseconds;
    private final long tokenValidityInMillisecondsForRememberMe;
    private final UserRepository userRepository;
    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    public AuthService(UserService userService, JHipsterProperties jHipsterProperties, UserRepository userRepository) {
        this.userService = userService;
        this.tokenValidityInMilliseconds =
                1000 * jHipsterProperties.getSecurity().getAuthentication().getJwt().getTokenValidityInSeconds();
        this.tokenValidityInMillisecondsForRememberMe =
                1000 * jHipsterProperties.getSecurity().getAuthentication().getJwt().getTokenValidityInSecondsForRememberMe();
        this.userRepository = userRepository;
    }


    public String token(String email, String password, Boolean rememberMe) {
        logger.info("Generate token for user: {}", email);
        User user = userService.authenticate(email, password);
        logger.info("Validate user {}", email);
        if(user == null) {
            throw new InvalidCredentialsException();
        }

        Date validity;
        long now = (new Date()).getTime();
        if (rememberMe) {
            validity = new Date(now + this.tokenValidityInMillisecondsForRememberMe);
        } else {
            validity = new Date(now + this.tokenValidityInMilliseconds);
        }

        //TODO: find organizationId from username
//        Set<Long> organizationIds = userService.getOrganizationIdsByUserId(user.getId());

        String token = genToken(user,validity);

        //update jwtToken for user in database
        user.setJwtToken(token);
        userService.simpleUpdate(user);

//        UserLogin userLogin = userLoginRepository.findOneByEmailIgnoreCase(user.getEmail());
//        if(userLogin !=null) {
//            userLoginRepository.updateJwtToken(token,userLogin.getId());
//        } else {
//            userLoginRepository.save(user.toUserLogin());
//        }
        return token;
    }

    public String token(String account) {
        if( !SecurityUtils.isCurrentUserInRole(UserConstant.ROLE_SYSTEM_ADMIN)) {
            throw new InvalidCredentialsException();
        }
        long now = (new Date()).getTime();
        Date validity = new Date(now + this.tokenValidityInMilliseconds);
        User user = userService.findByEmail(account);
        if(user == null) {
            throw new InvalidCredentialsException();
        }
        String token = genToken(user,validity);
        return token;
    }

    private String genToken(User user,Date validity){
        if(user.getAreas() == null || user.getAreas().size() == 0){
            Area area = areaRepository.findFirstById(100L);
            Set<Area> areas = new HashSet<>();
            areas.add(area);
            user.setAreas(areas);
        }
        logger.info("Token generated for user {}", user.getEmail());
        return Jwts.builder()
                .setSubject(user.getEmail())
                .setExpiration(validity)
                .claim(UserConstant.JWT_SCOPE,getAuthorities(user))
                .claim(UserConstant.JWT_TENANT_ID, user.getTenantId())
                .claim(UserConstant.JWT_USER_ID, user.getId())
                .claim(UserConstant.JWT_AREA_ID, user.getAreas().stream().map(Area::getId).collect(Collectors.toList()))
                .claim(UserConstant.JWT_RESTRICTION, user.getRestriction())
                .signWith(SignatureAlgorithm.HS512, UserConstant.JWT_SECRET)
                .compact();
    }

    public boolean validateToken() {
        String token = SecurityUtils.getCurrentUserJWT();
        Claims claims = Jwts.parser()
            .setSigningKey(UserConstant.JWT_SECRET)
            .parseClaimsJws(token)
            .getBody();
        String username = claims.getSubject();
        User user = this.userRepository.findOneWithRolesByEmail(username);
        return user != null;
    }

    public Set<String> getAuthorities(User user) {
        Set<String> authorities = new HashSet<>();
        for(Role role : user.getRoles()) {
            authorities.add(role.getName());
        }

        for(Role role : user.getRoles()) {
            for(Privilege privilege : role.getPrivileges()) {
                if(authorities.size() > 100){
                    break;
                }
                authorities.add(privilege.getName());
            }
        }
//        System.out.println("Token size " + estimateListSizeInBytes(authorities));
        return authorities;
    }

    public static long estimateListSizeInBytes(Set<String> list) {
        long totalBytes = 0;
        for (String s : list) {
            if (s != null) {
                // 2 byte cho mỗi ký tự UTF-16
                totalBytes += s.length() * 2;
            }
        }

        // Thêm overhead nhỏ cho mỗi reference (8 bytes / object reference)
        totalBytes += list.size() * 8;

        return totalBytes;
    }
}
