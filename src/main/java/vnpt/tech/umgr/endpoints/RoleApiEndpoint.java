package vnpt.tech.umgr.endpoints;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vnpt.tech.umgr.models.Role;
import vnpt.tech.umgr.services.RoleService;
import vnpt.tech.config.ApplicationProperties;
import vnpt.tech.core.CrudApiEndpoint;
import vnpt.tech.umgr.models.Role;

import java.util.List;

/**
 * Created by quocvi3t on 11/14/17.
 */
@RestController
@RequestMapping("/auth/api/roles")
@EnableConfigurationProperties(ApplicationProperties.class)
public class RoleApiEndpoint extends CrudApiEndpoint<Role,Long> {

    private static Logger logger = LoggerFactory.getLogger(RoleApiEndpoint.class);
    private RoleService roleService;

    @Autowired
    public RoleApiEndpoint(RoleService service) {
        super(service);
        this.roleService = service;
        this.baseUrl = "/auth/api/roles";
    }

    @GetMapping("user-role")
    public List<Role> getCurrentUserValidRole() {
        return roleService.getRoleByQcLevels();
    }
}
