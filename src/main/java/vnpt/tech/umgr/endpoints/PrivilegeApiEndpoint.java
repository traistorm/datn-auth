package vnpt.tech.umgr.endpoints;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vnpt.tech.umgr.models.Privilege;
import vnpt.tech.umgr.services.PrivilegeService;
import vnpt.tech.config.ApplicationProperties;
import vnpt.tech.core.CrudApiEndpoint;
import vnpt.tech.umgr.models.Privilege;

/**
 * Created by quocvi3t on 11/14/17.
 */
@RestController
@RequestMapping("/auth/api/privileges")
@EnableConfigurationProperties(ApplicationProperties.class)
public class PrivilegeApiEndpoint extends CrudApiEndpoint<Privilege,Long> {

    private static Logger logger = LoggerFactory.getLogger(PrivilegeApiEndpoint.class);
    private PrivilegeService privilegeService;

    @Autowired
    public PrivilegeApiEndpoint(PrivilegeService service) {
        super(service);
        this.privilegeService = service;
        this.baseUrl = "/auth/api/privileges";
    }
}
