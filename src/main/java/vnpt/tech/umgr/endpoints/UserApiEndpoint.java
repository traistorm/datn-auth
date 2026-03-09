package vnpt.tech.umgr.endpoints;

import org.apache.poi.util.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vnpt.tech.config.ApplicationProperties;
import vnpt.tech.core.ApiResponse;
import vnpt.tech.core.CrudApiEndpoint;
import vnpt.tech.entities.jpa.core.GeneralEntity;
import vnpt.tech.umgr.endpoints.vm.ResetPasswordVM;
import vnpt.tech.umgr.entities.EmailDomainRequestDTO;
import vnpt.tech.umgr.entities.PrivilegeDTO;
import vnpt.tech.umgr.entities.TokenDTO;
import vnpt.tech.umgr.entities.UserDTO;
import vnpt.tech.umgr.models.User;
import vnpt.tech.umgr.services.UserService;
import vnpt.tech.umgr.utils.SecurityUtils;
import vnpt.tech.utils.FileUtils;
import vnpt.tech.utils.PaginationUtil;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Set;

/**
 * Created by quocvi3t on 11/14/17.
 */
@RestController
@RequestMapping("/auth/api/users")
@EnableConfigurationProperties(ApplicationProperties.class)
public class UserApiEndpoint extends CrudApiEndpoint<User,Long> {
    private static Logger logger = LoggerFactory.getLogger(UserApiEndpoint.class);
    private UserService userService;


    @Autowired
    public UserApiEndpoint(UserService service) {
        super(service);
        this.userService = service;
        this.baseUrl = "/auth/api/users";
    }

    @RequestMapping(path = "/authorities", method = RequestMethod.GET)
    public Set<String> getAuthorities(@RequestParam("userId") Long userId) {
        return userService.getAuthorities(userId);
    }

    @Override
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<List<User>> list(Pageable pageable) {
        Page<User> page = userService.findAll(pageable);
        if(page !=null){
            HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page,baseUrl);
            return new ResponseEntity<>(page.getContent(),headers, HttpStatus.OK);
        }
        return null;
    }


    @RequestMapping(path="/change-password", method = RequestMethod.POST)
    public void changePassword(@RequestBody User user) {
        userService.changePassword(user);
    }
    @RequestMapping(path = "/current-user",method = RequestMethod.GET)
    public User user(@RequestParam("currentPassword") String currentPassword) {
        String account = SecurityUtils.getCurrentUserLogin();
        return userService.authenticate(account,currentPassword);
    }

    @RequestMapping(path = "/current", method = RequestMethod.GET)
    public User currentUser() {
        String account = SecurityUtils.getCurrentUserLogin();
        return userService.findUserWithAuthorities(account);
    }

    @RequestMapping(path = "/forgot-password/init", method = RequestMethod.POST)
    public void requestForgotPassword(@RequestParam("email") String email) {
        userService.requestForgotPassword(email);
    }

    @RequestMapping(path = "/smartqc/forgot-password/init", method = RequestMethod.POST)
    public void requestForgotPasswordSmartQC(@RequestBody EmailDomainRequestDTO requestDTO) {
        userService.requestForgotPasswordSmartQC(requestDTO);
    }


    @RequestMapping(path = "/forgot-password/finish", method = RequestMethod.POST)
    public void changeForgotPassword(@RequestBody ResetPasswordVM resetPasswordVM) {
        userService.changeForgotPassword(resetPasswordVM);
    }

    @RequestMapping(path = "/active-new-user", method = RequestMethod.POST)
    public void activeNewUser(@RequestBody ResetPasswordVM resetPasswordVM) {
        userService.activeNewUser(resetPasswordVM);
    }

    @RequestMapping(path = "{userId}/activate", method = RequestMethod.POST)
    public void activateUser(@PathVariable("userId") Long userId, @RequestParam("token") String activationToken) {
        userService.activeUser(userId, activationToken);
    }
    @RequestMapping(path = "{userId}/manual-active", method = RequestMethod.POST)
    public void manualActive(@PathVariable("userId") Long userId) {
        userService.activeUser(userId);
    }


    @RequestMapping(path = "{userId}/deleteAvatar", method = RequestMethod.POST)
    public void deleteAvatar(@PathVariable("userId") Long userId) {
        userService.deleteAvatar(userId);
    }

    @RequestMapping(path = "/search-advance", method = RequestMethod.GET)
    public ResponseEntity<List<User>> getAdvance(@RequestParam(value = "roleId", required = false) Long roleId,
                                                 @RequestParam(value = "areaId", required = false) Long areaId,
                                                 @RequestParam(value = "departmentId", required = false) List<Long> departmentIds,
                                                 @RequestParam(value = "adminDepartmentId", required = false) Long adminDepartmentId,
                                                 @RequestParam(value = "positionId", required = false) List<Long> positionIds,
                                                 @RequestParam(value = "adminPositionId", required = false) Long adminPositionId,
                                                 @RequestParam(value = "service", required = false) String service,
                                                 @RequestParam("query") String query,
                                                 @PageableDefault(size = 20) Pageable pageable) {
        try {
            Page<User> page = userService.searchAdvance(roleId, areaId, departmentIds, adminDepartmentId, positionIds, adminPositionId, service, query, pageable);
            HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, baseUrl);
            return new ResponseEntity<>(page.getContent(), headers, HttpStatus.OK);
        } catch (Exception e) {
            return null;
        }
    }

    @RequestMapping(path = "/search-initiative", method = RequestMethod.GET)
    public ResponseEntity<List<User>> getUserForInitiative(@RequestParam(value = "roleId", required = false) Long roleId,
                                                           @RequestParam(value = "areaId", required = false) Long areaId,
                                                           @RequestParam(value = "departmentId", required = false) List<Long> departmentIds,
                                                           @RequestParam(value = "adminDepartmentId", required = false) Long adminDepartmentId,
                                                           @RequestParam(value = "positionId", required = false) List<Long> positionIds,
                                                           @RequestParam(value = "adminPositionId", required = false) Long adminPositionId,
                                                           @RequestParam(value = "service", required = false) String service,
                                                           @RequestParam("query") String query,
                                                           @PageableDefault(size = 20) Pageable pageable) {
        try {
            Page<User> page = userService.getUserForInitiative(roleId, areaId, departmentIds, adminDepartmentId, positionIds, adminPositionId, service, query, pageable);
            HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, baseUrl);
            return new ResponseEntity<>(page.getContent(), headers, HttpStatus.OK);
        } catch (Exception e) {
            return null;
        }
    }

    @RequestMapping(path="/import-user", method = RequestMethod.POST)
    public ApiResponse importUser(@RequestParam("file")MultipartFile file) throws IOException {
        return userService.importUser(file);
    }

    @RequestMapping(path="/import-user-smartqc", method = RequestMethod.POST)
    public ApiResponse importUserSmartQC(@RequestParam("file")MultipartFile file, @RequestParam(value = "roleLvl") Integer roleLvl) throws IOException {
        return userService.importUserSmartQC(file, roleLvl);
    }

    @RequestMapping(path="/firebase", method = RequestMethod.POST)
    public ApiResponse saveFirebaseToken(@RequestBody TokenDTO token) {
        return userService.saveFirebaseToken(token);
    }

    @RequestMapping(path="/template", method = RequestMethod.GET)
    public ApiResponse getUserCreateTemplate() throws IOException {
        return userService.getUserCreateTemplate();
    }

    @RequestMapping(path = "/smartqc-user", method = RequestMethod.GET)
    public List<User> getSmartQcUser(@RequestParam("roles") List<String> roles) {
        return userService.getSmartQcUser(roles);
    }

    @RequestMapping(path = "/smartqc-create", method = RequestMethod.POST)
    public User createSmartQcUser(@RequestBody User user) {
        return userService.createSmartQCUser(user);
    }


    @PostMapping(value = "/have-privileges")
    public ResponseEntity<List<User>> getUserHavePrivilege(@RequestBody PrivilegeDTO privileges, @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(userService.getUserHavePrivilege(privileges.getPrivileges(), pageable));
    }

    @RequestMapping(path = "/send-creation-mail", method = RequestMethod.GET)
    public void sendCreationMail(@RequestParam("id") Long id) {
        userService.manualSendCreationMail(id);
    }

    @GetMapping(value = "/active-url")
    @PreAuthorize("hasAnyAuthority('ROLE_SYSTEM_ADMIN', 'ROLE_SUB_ADMIN')")
    public GeneralEntity geActiveUrl(@RequestParam("userId") Long userId) {
        return new GeneralEntity(null, userService.genActiveToken(userId));
    }

    @RequestMapping(path="/batch-delete", method = RequestMethod.POST)
    @PreAuthorize("hasAnyAuthority('ROLE_SYSTEM_ADMIN', 'ROLE_SUB_ADMIN')")
    public Set<Long> batch_delete(@RequestBody Set<Long> listIDs) {
       return super.batch_delete(listIDs);
    }

    @RequestMapping(value = "{id}", method = RequestMethod.DELETE)
    @PreAuthorize("hasAnyAuthority('ROLE_SYSTEM_ADMIN', 'ROLE_SUB_ADMIN')")
    public void delete(@PathVariable(value = "id") Long id) {
        super.delete(id);
    }


    @PostMapping(value = "/deactivate")
    public void deactivateMany(@RequestBody List<Long> userIds) {
        userService.deactivateMany(userIds);
    }

    @RequestMapping(path="/simple-search", method = RequestMethod.GET)
    public ResponseEntity<List<UserDTO>>  searchDto(@RequestParam(value = "roleId", required = false) Long roleId,
                                                    @RequestParam(value = "areaId", required = false) Long areaId,
                                                    @RequestParam(value = "departmentId", required = false) List<Long> departmentIds,
                                                    @RequestParam(value = "adminDepartmentId", required = false) Long adminDepartmentId,
                                                    @RequestParam(value = "positionId", required = false) List<Long> positionIds,
                                                    @RequestParam(value = "adminPositionId", required = false) Long adminPositionId,
                                                    @RequestParam(value = "service", required = false) String service,
                                                    @RequestParam("query") String query, @PageableDefault(size = 20) Pageable pageable) {
        try{
            Page<UserDTO> page = userService.searchDto(roleId,areaId,departmentIds,adminDepartmentId,positionIds,adminPositionId,service,query, pageable);
            HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page,baseUrl);
            return new ResponseEntity<>(page.getContent(),headers, HttpStatus.OK);
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @RequestMapping(path="/search-mes", method = RequestMethod.POST)
    public ResponseEntity<List<UserDTO>>  getUserApprove(@RequestBody PrivilegeDTO dto, @PageableDefault(size = 20) Pageable pageable) {
        try{
            Page<UserDTO> page = userService.searchUserApprove(dto, pageable);
            HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page,baseUrl);
            return new ResponseEntity<>(page.getContent(),headers, HttpStatus.OK);
        } catch (Exception e){
            return null;
        }
    }
}
