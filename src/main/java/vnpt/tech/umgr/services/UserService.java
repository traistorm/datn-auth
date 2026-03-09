package vnpt.tech.umgr.services;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import vnpt.tech.ErpCache;
import vnpt.tech.config.ApplicationProperties;
import vnpt.tech.constants.Constants;
import vnpt.tech.constants.UserConstant;
import vnpt.tech.core.*;
import vnpt.tech.entities.dto.auth.RestrictionDTO;
import vnpt.tech.exceptions.*;
import vnpt.tech.masterdata.models.*;
import vnpt.tech.masterdata.repositories.AreaRepository;
import vnpt.tech.masterdata.repositories.DepartmentRepository;
import vnpt.tech.masterdata.repositories.UserContractRepository;
import vnpt.tech.masterdata.service.PositionService;
import vnpt.tech.masterdata.service.UserDepartmentService;
import vnpt.tech.masterdata.service.UserPositionService;
import vnpt.tech.umgr.endpoints.vm.ResetPasswordVM;
import vnpt.tech.umgr.entities.EmailDomainRequestDTO;
import vnpt.tech.umgr.entities.PrivilegeDTO;
import vnpt.tech.umgr.entities.TokenDTO;
import vnpt.tech.umgr.entities.UserDTO;
import vnpt.tech.umgr.models.*;
import vnpt.tech.umgr.repositories.FireBaseTokenRepository;
import vnpt.tech.umgr.repositories.ModelRestrictionRepository;
import vnpt.tech.umgr.repositories.RoleRepository;
import vnpt.tech.umgr.repositories.UserRepository;
import vnpt.tech.umgr.utils.SecurityUtils;
import vnpt.tech.umgr.utils.StringUtils;
import vnpt.tech.utils.Common;
import vnpt.tech.utils.ExcelUtils;
import vnpt.tech.utils.ObjectMapperUtil;
import vnpt.tech.utils.RequestUtil;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.Transactional;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Created by quocvi3t on 11/14/17.
 */
@Service
@Transactional
@EnableConfigurationProperties(ApplicationProperties.class)
public class UserService extends CrudService<User,Long> {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private UserRepository userRepository;
    private MailService mailService;
    private final ApplicationProperties applicationProperties;

    @PersistenceContext
    private EntityManager entityManager;
    protected CacheService cacheService;
    private List<AuthenticationProvider> authenticationProviders;

    private final UserDepartmentService userDepartmentService;

    @Autowired
    private UserPositionService userPositionService;

    @Autowired
    private PositionService positionService;

    @Value("${gateway.host}")
    private String gateWay;

    @Value("${gateway.privateKey}")
    private String privateKey;

    @Value("${gateway.serviceId}")
    private String serviceId;

    private final DepartmentRepository departmentRepository;
    private RoleRepository roleRepository;

    private AreaRepository areaRepository;

    private RoleService roleService;

    private UserContractRepository userContractRepository;
    @Autowired
    private ModelRestrictionRepository modelRestrictionRepository;


    private FireBaseTokenRepository fireBaseTokenRepository;

    @Value("${baseUrl}")
    public String baseWebUrl;
    private static final String CONTRACT ="contractId";
    private static final String DEVICE_MODEL ="deviceModelId";

    @Autowired
    public void setFireBaseTokenRepository(FireBaseTokenRepository fireBaseTokenRepository) {
        this.fireBaseTokenRepository = fireBaseTokenRepository;
    }

    @Autowired
    public void setRoleService(RoleService roleService) {
        this.roleService = roleService;
    }

    @Autowired
    public void setRoleRepository(RoleRepository repository) {
        this.roleRepository = repository;
    }

    @Autowired
    public void setAreaRepository(AreaRepository areaRepository) {
        this.areaRepository = areaRepository;
    }

    @Autowired
    public void setAuthenticationProviders(List<AuthenticationProvider> authenticationProviders) {
        this.authenticationProviders = authenticationProviders;
    }
    @Autowired
    public void setCacheService(CacheService cacheService) {
        this.cacheService = cacheService;
    }


    public UserService(UserContractRepository userContractRepository, UserRepository userRepository, MailService mailService, ApplicationProperties applicationProperties,
                       UserDepartmentService userDepartmentService, DepartmentRepository departmentRepository) {
        this.userDepartmentService = userDepartmentService;
        this.departmentRepository = departmentRepository;
        this.repository = this.userRepository = userRepository;
        this.mailService = mailService;
        this.applicationProperties = applicationProperties;
        this.userContractRepository = userContractRepository;
    }

    public Boolean changePassword(User user) {
        logger.debug("Resetting password for user #{}",user.getId());
        // get userId login
        Long currentUserId = SecurityUtils.getCurrentUserId();

        User oldPasswordUser;
        // nếu là sửa chính mình
        if(user.getId().equals(currentUserId)){
            oldPasswordUser = simpleGet(user.getId());
        } else{
            oldPasswordUser = get(user.getId());
        }

        Boolean isAdmin = SecurityUtils.hasAnyAuthority(UserConstant.ROLE_SYSTEM_ADMIN, "ROLE_ORGANIZATION");

        if(!isAdmin){
            if(!oldPasswordUser.authenticate(user.getPassword())){// validate old password
                throw new InvalidCredentialsException();
            }
        }
        if(user.getNewPassword() == null || !user.getNewPassword().equals(user.getConfirmPassword())) { //validate new password and confirm password
            throw new InvalidPasswordException();
        } else {
            oldPasswordUser.setEncryptedPassword(user.getNewPassword());
            this.repository.save(oldPasswordUser);
            logger.info("Successfully reset password for user #{}",oldPasswordUser.getId());
            return true;
        }

    }

    public User authenticate(String email, String password) {
        User user;
        try {
            user = getUserForAuth(email);
            if(user == null) {
                logger.info("user is not found");
            }
            else if(user.getActive() !=null && user.getActive() && user.authenticate(password)) {
                return user;
            } else if(user.getActive() == null || !user.getActive()){
                throw new BadRequestAlertException("Account inactive", "userAndPermission", "inactiveAccount");
            } else {
                user = null;
            }
        } catch(EmailNotFoundException ex) {
            user = null;
        }

        //check other authentication provider, ex: Ldap
        if (user == null && password !=null && !password.isEmpty()) {
            for (AuthenticationProvider authenticationProvider : authenticationProviders) {
                user = authenticationProvider.authenticate(email, password);
                if (user != null) {
                    break;
                }
            }
        }
        //if user still null, return invalid credentials exception
        if(user == null) {
            throw new InvalidCredentialsException();
        }

        return user;

    }

    private User getUserForAuth(String email){
        User user = userRepository.findFirstByEmailIgnoreCase(email);
        if(user !=null){
            genRestriction(user);
        }
        return user;
    }

    private void genRestriction(User user){
        List<RestrictionDTO> restrictionDTOs = new ArrayList<>();
        List<ModelRestriction> modelRestrictions = modelRestrictionRepository.findAllByUserId(user.getId());
        Map<String,List<String>> restrictionMap = new HashMap<>();
        for(ModelRestriction res: modelRestrictions){
            List<String> values = restrictionMap.get(res.getFieldName());
            if(values ==null) values = new ArrayList<>();
            values.add(res.getFieldValue().toString());
            restrictionMap.put(res.getFieldName(),values);
        }
        for(Map.Entry<String,List<String>> entry: restrictionMap.entrySet()){
            RestrictionDTO dto = new RestrictionDTO(entry.getKey(),entry.getValue());
            restrictionDTOs.add(dto);
        }
        user.setRestriction(restrictionDTOs);

    }

    public User findByEmail(String account) {
        User user = this.userRepository.findFirstByEmailIgnoreCase(account);
        if(user == null) {
            throw new EmailNotFoundException();
        }
        return user;
    }

    public User getByEmail(String account) {
        User user = this.userRepository.findFirstByEmailIgnoreCase(account);
        return user;
    }


    public User findUserWithAuthorities(String account) {
        User user = this.userRepository.findOneWithRolesByEmail(account);
        if(user == null) {
            throw new EmailNotFoundException();
        }
        for(Role role : user.getRoles()) {
            user.getAuthorities().add(role.getName());
            for(Privilege privilege : role.getPrivileges()) {
                user.getAuthorities().add(privilege.getName());
            }
            setModule(user,role);
        }
        setDepartments(user);
        setPositions(user);

        List<UserContract> userContracts = userContractRepository.findAllByUserId(user.getId());
        if (userContracts.size() > 0) {
            user.setQcContractIds(userContracts.stream().map(UserContract::getContractId).collect(Collectors.toSet()));
        }
        List<ModelRestriction> restrictions = modelRestrictionRepository.findAllByUserId(user.getId());
        for(ModelRestriction res: restrictions){
            if(res.getFieldName().equals(CONTRACT)){
                user.getContractIds().add(res.getFieldValue());
            }
            if(res.getFieldName().equals(DEVICE_MODEL)){
                user.getDeviceModelIds().add(res.getFieldValue());
            }
        }

        if (Objects.nonNull(user.getCreatedBy())) {
            User manager = userRepository.findFirstByEmailIgnoreCase(user.getCreatedBy());
            if (Objects.nonNull(manager)) {
                user.setManager(manager.getFullName());
            }
        }
        return user;
    }

    private void setModule(User user, Role role){
        Set<String> modules = UserConstant.MODULE_PERMISSION.get(role.getName());
        if(modules !=null && modules.size() > 0){
            user.getModules().addAll(modules);
        }
    }

    private void setDepartments(User user){
        List<UserDepartment> userDepartments = userDepartmentService.findAllByUserId(user.getId());
        if(!userDepartments.isEmpty()) {
            user.setDepartments(departmentRepository.findAllByIdIn(userDepartments.stream().map(UserDepartment::getDepartmentId).collect(Collectors.toList())));
        }
    }

    private void setPositions(User user){
        user.setPositions(positionService.findAllByUserId(user.getId()));
    }

    public User findOneWithRoles(Long id) {
        return this.userRepository.findOneWithRolesById(id);
    }

    public void activeUser(Long userId, String activationToken) {
        User user = userRepository.findOne(userId);
        if(user == null) {
            throw new EmailNotFoundException();
        }

        if(user.getActivationToken() != null && activationToken.equals(user.getActivationToken()) && StringUtils.checkExpireTime(user.getActivationTokenCreated(), applicationProperties.getActivation().getExpirePeriod())) {
            user.setActive(true);
            user.setActivationToken(null);
            user.setActivated(System.currentTimeMillis());
            update(userId, user);
            logger.debug("Activated user: #{}", userId);
        } else throw new TokenExpireTimeException();
    }

    public void activeUser(Long userId) {
        User user = userRepository.findOne(userId);
        user.setActive(true);
        user.setActivationToken(null);
        user.setActivated(System.currentTimeMillis());
        update(userId, user);
    }

    public void requestForgotPassword(String account) {
        User user = this.userRepository.findFirstByEmailIgnoreCase(account);
        if(user == null) {
            throw new EmailNotFoundException();
        }

        user.setForgotPasswordToken(UUID.randomUUID().toString());
        user.setForgotPasswordTokenCreated(System.currentTimeMillis());
        userRepository.save(user);
        if(applicationProperties.getActivation().isEnableMail())
        {
            mailService.sendPasswordResetMail(user);
            logger.debug("Request forgot password user: #{}", user.getId());
        }

    }

    public void changeForgotPassword(ResetPasswordVM resetPasswordVM) {
        User user = userRepository.findFirstByEmailIgnoreCase(resetPasswordVM.getEmail());
        if(user == null) throw new EmailNotFoundException();
        if(!resetPasswordVM.getNewPassword().equals(resetPasswordVM.getConfirmPassword())) throw new ConfirmPasswordException();

        if(user.getForgotPasswordToken() != null && resetPasswordVM.getForgotPasswordToken().equals(user.getForgotPasswordToken()) && StringUtils.checkExpireTime(user.getForgotPasswordTokenCreated(), applicationProperties.getActivation().getExpirePeriod())) {
            user.setPassword(resetPasswordVM.getNewPassword());
            user.setForgotPasswordToken(null);
            user.setForgotPasswordTokenCreated(null);
            user.setEncryptedPassword(resetPasswordVM.getNewPassword());
            userRepository.save(user);
            logger.debug("Change forgot password user: #{}", user.getId());
        } else throw new TokenExpireTimeException();
    }

    public void activeNewUser(ResetPasswordVM resetPasswordVM) {
        User user = userRepository.findFirstByEmailIgnoreCase(resetPasswordVM.getEmail());
        if(user == null) throw new EmailNotFoundException();
        if(!resetPasswordVM.getNewPassword().equals(resetPasswordVM.getConfirmPassword())) throw new ConfirmPasswordException();

        if(user.getActivationToken() != null && resetPasswordVM.getForgotPasswordToken().equals(user.getActivationToken()) && StringUtils.checkExpireTime(user.getActivationTokenCreated(), applicationProperties.getActivation().getExpirePeriod())) {
            user.setEncryptedPassword(resetPasswordVM.getNewPassword());
            user.setActivationToken(null);
            user.setActivationTokenCreated(null);
            user.setActive(true);
            userRepository.save(user);
            logger.debug("Change forgot password user: #{}", user.getId());
        } else throw new TokenExpireTimeException();
    }

    public User createLdapUser(User entity){
        entity.setTenantId(1L);
        entity.setActive(true);
        Area area = areaRepository.findFirstById(99L);
        Set<Area> areas = new HashSet<>();
        areas.add(area);
        entity.setAreas(areas);
        userRepository.save(entity);
        return entity;
    }

    @Override
    protected void beforeCreate(User entity) {
        entity.setTenantId(SecurityUtils.getTenantId());
        super.beforeCreate(entity);
        //hash password before saving
        entity.setTenantId(1L);
        if(isLdapAccount(entity.getEmail()) || Objects.nonNull(entity.getPassword())){
            entity.setActive(true);
        } else {
            String password = Common.randomString(8);
            entity.setEncryptedPassword(password);
            entity.setActivationToken(UUID.randomUUID().toString());
            entity.setActivationTokenCreated(System.currentTimeMillis());
            entity.setNewPassword(password);
            entity.setActive(null);
        }

        // check email is exist
        User user = this.userRepository.findFirstByEmailIgnoreCase(entity.getEmail());
        if(user != null) {
            throw new BadRequestAlertException("Account existed", "userAndPermission", "existedAccount");
        }

    }

    private Boolean isLdapAccount(String email){
        return email !=null && email.toLowerCase().contains(AuthConstants.TECH_MAIL);
    }

    @Override
    protected void afterCreate(User entity) {
        //lưu phòng ban
        if(Objects.nonNull(entity.getDepartments()) && entity.getDepartments().size() > 0) {
            for (Department department : entity.getDepartments()) {
                userDepartmentService.create(new UserDepartment(entity.getId(), department.getId()));
            }
        }

        // lưu chức vụ
        Optional.ofNullable(entity.getPositions())
                .orElse(Collections.emptySet())
                .forEach(position -> userPositionService.create(new UserPosition(null, entity.getId(), position.getId())));

        //lưu dự án cho người dùng
        if (Objects.nonNull(entity.getQcContractIds()) && entity.getQcContractIds().size() > 0) {
            List<UserContract> list = entity.getQcContractIds().stream().map(contractId -> new UserContract(entity.getId(), contractId)).collect(Collectors.toList());
            createUserContract(list);
        }

        if(entity.getActive() == null || !entity.getActive()){
            mailService.sendCreationEmail(entity);
        }
        saveRestriction(entity);
    }

    public void manualSendCreationMail(Long id){
        User user = get(id);
        mailService.sendCreationEmail(user);
    }

    @Override
    protected void beforeUpdate(User entity) {
        entity.setUpdated(System.currentTimeMillis());
        entity.setUpdatedBy(SecurityUtils.getCurrentUserLogin());
        User old = simpleGet(entity.getId());

        if(entity.getNewPassword() !=null && entity.getConfirmPassword() !=null){
            changePassword(entity);
        }

        if (entity.getAdminChangePassword() != null) {
            entity.setEncryptedPassword(entity.getAdminChangePassword());
            entity.setActive(true);
        } else {
            //password is not allowed to update here
            entity.setPassword(old.getPassword());
        }
        entity.setJwtToken(old.getJwtToken());
        entity.setActivationToken(old.getActivationToken());
        entity.setActivationTokenCreated(old.getActivationTokenCreated());
    }

    @Override
    protected void afterUpdate(User old, User updated) {
        super.afterUpdate(old, updated);

        if(Objects.nonNull(updated.getDepartments()) && (Objects.isNull(old.getDepartments()) || !old.getDepartments().equals(updated.getDepartments()))) {
            userDepartmentService.deleteAllByUserId(updated.getId());
            //lưu phòng ban
            if(!updated.getDepartments().isEmpty()) {
                for (Department department : updated.getDepartments()) {
                    userDepartmentService.create(new UserDepartment(updated.getId(), department.getId()));
                }
            }
        }

        // lưu chức vụ
        Set<Position> newPositions = Optional.ofNullable(updated.getPositions()).orElse(Collections.emptySet());
        Set<Position> oldPositions = Optional.ofNullable(old.getPositions()).orElse(Collections.emptySet());
        if (!newPositions.equals(oldPositions)) {
            userPositionService.deleteAllByUserId(updated.getId());
            newPositions.forEach(pos -> userPositionService.create(new UserPosition(null, updated.getId(), pos.getId())));
        }

        if (Objects.nonNull(updated.getQcContractIds()) && (Objects.isNull(old.getQcContractIds()) || !old.getQcContractIds().equals(updated.getQcContractIds()))) {
            deleteByUserId(updated.getId());

            //lưu dự án cho người dùng
            if (!updated.getQcContractIds().isEmpty()) {
                List<UserContract> list = updated.getQcContractIds().stream().map(contractId -> new UserContract(updated.getId(), contractId)).collect(Collectors.toList());
                createUserContract(list);
            }
        }
        saveRestriction(updated);


        // clear cache
//        cacheService.clear(ErpCache.ONE_WAY);
//        cacheService.clear(ErpCache.TWO_WAY);
    }

    private void saveRestriction(User user){
        Set<String> contractKeys = saveRestriction(user.getId(),CONTRACT,user.getContractIds());
        Set<String> modelKeys = saveRestriction(user.getId(),DEVICE_MODEL,user.getDeviceModelIds());
        contractKeys.addAll(modelKeys);
        if (user.getId() != null) {
            modelRestrictionRepository.deleteAllByUkeyNotInAndUserId(contractKeys, user.getId());
        }
    }
    private Set<String> saveRestriction(Long userId, String field, Set<Long> values){
        List<ModelRestriction> restrictions = new ArrayList<>();
        Set<String> keys = new HashSet<>();
        for(Long value: values){
            ModelRestriction res = new ModelRestriction(userId,field,value);
            restrictions.add(res);
            keys.add(res.getUkey());
        }
        if(keys.size() > 0){

            for(ModelRestriction res: restrictions){
                if(!modelRestrictionRepository.existsByUkey(res.getUkey())){
                    modelRestrictionRepository.save(res);
                }
            }

        }
        return keys;
    }

    @Override
    protected void beforeDelete(User entity) {
        super.beforeDelete(entity);
        if(entity.getRoles() != null && !entity.getRoles().isEmpty()){
            deleteRoleRelationByUserId(entity.getId());
        }
    }

    @Override
    public User get(Long id) {
        User user =  userRepository.findOneWithRolesById(id);
        setDepartments(user);
        setPositions(user);

        List<UserContract> userContracts = userContractRepository.findAllByUserId(id);
        if (userContracts.size() > 0) {
            user.setQcContractIds(userContracts.stream().map(UserContract::getContractId).collect(Collectors.toSet()));
        }
        List<ModelRestriction> restrictions = modelRestrictionRepository.findAllByUserId(id);
        for(ModelRestriction res: restrictions){
            if(res.getFieldName().equals(CONTRACT)){
                user.getContractIds().add(res.getFieldValue());
            }
            if(res.getFieldName().equals(DEVICE_MODEL)){
                user.getDeviceModelIds().add(res.getFieldValue());
            }
        }
        return user;
    }
    @Override
    public void deactivate(Long aLong) {
        User user = repository.findOne(aLong);
        if (Objects.nonNull(user.getActive())) {
            user.setActive(false);
        }
        user.setJwtToken(null);
        update(aLong, user);
    }

    @Override
    protected void afterDelete(User entity) {
        super.afterDelete(entity);
    }

    @Override
    public Page<User> search(String query, Pageable pageable) {
        query = addAreaCondition(query);
        return super.search(query, pageable);
    }

    public Page<User> getUserForInitiative(
            Long roleId, Long areaId, List<Long> departmentIds, Long adminDepartmentId, List<Long> positionIds, Long adminPositionId,
            String service, String query, Pageable pageable) {
        Set<BigInteger> userIds = userRepository.getUserByRole(10L);
        if (!userIds.isEmpty()) {
            query += ";(email=='*@vnpt-technology.vn*',id=in=" + vnpt.tech.utils.StringUtils.toString(userIds) + ")";
        } else {
            query += ";email=='*@vnpt-technology.vn*'";
        }
        return searchAdvance(roleId, areaId, departmentIds, adminDepartmentId, positionIds, adminPositionId, service, query, pageable);
    }

    public Page<User> searchAdvance(
            Long roleId, Long areaId, List<Long> departmentIds, Long adminDepartmentId, List<Long> positionIds, Long adminPositionId,
            String service, String query, Pageable pageable) {
        Set<Long> roleIds = new HashSet<>();
        if (adminDepartmentId != null) {
            query += ";(createdBy==" + SecurityUtils.getCurrentUserLogin() + "," + getDepartmentCondition(Collections.singletonList(adminDepartmentId)) + ")";
        }
        if (departmentIds != null && !departmentIds.isEmpty()) {
            query += ";" + getDepartmentCondition(departmentIds);
        }

        if (adminPositionId != null) {
            query += ";(createdBy==" + SecurityUtils.getCurrentUserLogin() + "," + getPositionCondition(Collections.singletonList(adminPositionId)) + ")";
        }
        if (positionIds != null && !positionIds.isEmpty()) {
            query += ";" + getPositionCondition(positionIds);
        }

        if (Objects.nonNull(service)) {
            switch (service) {
                case "SmartQcService":
                    if (!SecurityUtils.isAdmin()) {
                        if(Objects.isNull(roleId)) {
                            Set<Role> role = roleRepository.findAllByNameIn(SecurityUtils.isSmartQcPM() ?
                                    Arrays.asList(AuthConstants.ROLE_QC_CUSTOMER, AuthConstants.ROLE_QC_SUBPM, AuthConstants.ROLE_QC_PM) :
                                    Collections.singletonList(AuthConstants.ROLE_QC_EMPLOYEE));
                            role.forEach(r -> {
                                roleIds.add(r.getId());
                            });
                        }
                        if(SecurityUtils.isSmartQcSubPM()) {
                            query += ";createdBy==" + SecurityUtils.getCurrentUserLogin();
                        }
                    }
                    break;
                default:
                    query = addAreaCondition(query);
            }

        }

        if(roleId !=null){
            roleIds.add(roleId);
        }

        if(!roleIds.isEmpty()){
            query = addRoleCondition(query,roleIds);
        }
        if(areaId !=null){
            query = addAreaCondition(query,areaId);
        }
        Page<User> page = super.search(query, pageable);
        for(User user: page){
            user = userRepository.findOneWithRolesById(user.getId());
            setDepartments(user);
            setPositions(user);
        }
        return page;
    }

    public void deleteAvatar(Long userId) {
        User user = get(userId);
        if(user != null) {
            user.setUserAvatar(null);
            update(userId, user);
        }
    }

    public void deleteRoleRelationByUserId(Long userId){
        String query = "DELETE FROM base_user_role where user_id = " + userId;
        Query q = entityManager.createNativeQuery(query);
        q.executeUpdate();
    }

    public List<User> findAllByIdIn(Set<Long> ids){
        return userRepository.findAllByIdIn(ids);
    }

    public List<User> findAllByIdInAndActive(Set<Long> ids, Boolean active){
        return userRepository.findAllByIdInAndActive(ids, active);
    }

    public void activateMany(Set<Long> userIds){
        String query = "UPDATE base_users SET active = true WHERE id in :userIds";
        Query q = entityManager.createNativeQuery(query);
        q.setParameter("userIds", userIds);
        q.executeUpdate();
    }

    public ApiResponse saveFirebaseToken(TokenDTO token) {
        ApiResponse response = new ApiResponse();

        User user = userRepository.findFirstByEmailIgnoreCase(SecurityUtils.getCurrentUserLogin());
        if (!fireBaseTokenRepository.existsByTokenAndUser(token.getToken(), user)) {
            FireBaseToken fireBaseToken = new FireBaseToken();
            fireBaseToken.setToken(token.getToken());
            fireBaseToken.setUser(user);
            fireBaseTokenRepository.save(fireBaseToken);
        }

        return response;
    }

    public Boolean isAdmin(){
        User user = findOneWithRoles(SecurityUtils.getUserId());
        Boolean isAdmin = false;
        if(user.getRoles() !=null){
            for(Role role:user.getRoles()){
                if (role.getName().equals(UserConstant.ROLE_SYSTEM_ADMIN)) {
                    isAdmin = true;
                    break;
                }
            }
        }
        return isAdmin;
    }

    public void simpleUpdate(User user){
        userRepository.save(user);
    }

    public Set<Long> getAreaIds(){
        if(isAdmin()) return null;
        Set<BigInteger> bigIntegers = userRepository.getArea(SecurityUtils.getUserId());
        return Common.setBigToLong(bigIntegers);
    }

    public String genAreaCondition(String query){
        if(isAdmin()) return query;
        Set<BigInteger> bigIntegers = userRepository.getArea(SecurityUtils.getUserId());
        Set<Long> areaIds = Common.setBigToLong(bigIntegers);
        if(areaIds.size() > 0 && !areaIds.contains(Constants.ALL_AREA)){
            String areaCondition = vnpt.tech.utils.StringUtils.toString(bigIntegers);
            if(areaCondition !=null){
                if(query !=null && !query.isEmpty()){
                    query += ";";
                }
                query += "areaId=in=" + areaCondition;
            }
        }
        return query;
    }

    public String addAreaCondition(String query){
        if(isAdmin()) return query;
        Set<BigInteger> bigIntegers = userRepository.getArea(SecurityUtils.getUserId());
        Set<Long> areaIds = Common.setBigToLong(bigIntegers);
        if(areaIds.size() > 0 && !areaIds.contains(Constants.ALL_AREA)){
            Set<BigInteger> userIds = userRepository.getUserInArea(areaIds);
            if(userIds.size() > 0){
                String areaCondition = vnpt.tech.utils.StringUtils.toString(userIds);
                if(query !=null && !query.isEmpty()){
                    query += ";";
                }
                query += "id=in=" + areaCondition;
            } else {
                query = "id<0";
            }
        }
        return query;
    }

    public String addRoleCondition(String query, Set<Long> roleIds){
        Set<BigInteger> bigIntegers = userRepository.getUserInRole(roleIds);
        query +=";id=in="+ vnpt.tech.utils.StringUtils.toString(bigIntegers);
        return query;
    }

    public String addPrivilegeCondition(String query, List<String> privilegeNames){
        List<User> users = userRepository.getUserHavePrivilege(privilegeNames);
        Set<Long> bigIntegers = users.stream()
                .map(User::getId)
                .collect(Collectors.toSet());
        String idList = bigIntegers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        if (query != null && !query.isEmpty()) {
            query += ";";
        }
        query += "id=in=(" + idList + ")";
        return query;
    }

    public String addAreaCondition(String query,Long areaId){
        Set<BigInteger> bigIntegers = userRepository.getUserInArea(areaId);
        query +=";id=in="+ vnpt.tech.utils.StringUtils.toString(bigIntegers);
        return query;
    }

    public String getDepartmentCondition(List<Long> departmentIds){
        Set<BigInteger> bigIntegers = userRepository.getUserInDepartment(departmentIds);
        return "id=in="+ vnpt.tech.utils.StringUtils.toString(bigIntegers);
    }

    public String getPositionCondition(List<Long> positionIds){
        Set<BigInteger> bigIntegers = userRepository.getUserInPosition(positionIds);
        return "id=in="+ vnpt.tech.utils.StringUtils.toString(bigIntegers);
    }

    public ApiResponse importUser(MultipartFile file) throws IOException {
        ApiResponse apiResponse = new ApiResponse();
        InputStream in = file.getInputStream();
        Workbook workbook = new XSSFWorkbook(in);
        Workbook errorBook = createFileExcel("/TemplateCreateUser.xlsx");

        List<User> users = validateFileImport(errorBook, workbook, apiResponse);

        if (apiResponse.getCode().equals(ApiCode.SUCCESS)) {
            for (User user: users) {
                create(user);
            }
        }

        return apiResponse;
    }

    private void getImportUser(Row row, List<User> users) {

            if (!ExcelUtils.checkRowNotNull(row, 0, 8)) return ;

            User user = new User();

            String name = ExcelUtils.getValueAsString(row.getCell(0));
            user.setFullName(name);

            String email = ExcelUtils.getValueAsString(row.getCell(1));
            user.setEmail(email);

            if (ExcelUtils.checkCellNotNull(row.getCell(2))) {
                String phoneNumber = ExcelUtils.getValueAsString(row.getCell(2));
                user.setPhone(phoneNumber);
            }

            if (ExcelUtils.checkCellNotNull(row.getCell(3))) {
                String description = ExcelUtils.getValueAsString(row.getCell(3));
                user.setNote(description);
            }

            String area = ExcelUtils.getValueAsString(row.getCell(5));
            user.setAreas(Collections.singleton(areaRepository.findFirstByName(area)));

            String departmentName = ExcelUtils.getValueAsString(row.getCell(7));
            Department department = departmentRepository.findFirstByName(departmentName).orElse(null);
            if (department != null) {
                user.setDepartments(Collections.singleton(department));
            }

            String[] systemRoleName = ExcelUtils.getValueAsString(row.getCell(4)).split(";");
            String[] roles = ExcelUtils.getValueAsString(row.getCell(6)).split(";");
            List<String> roleName = Stream.concat(Arrays.stream(systemRoleName).map(String::trim), Arrays.stream(roles).map(String::trim)).collect(Collectors.toList());
            Set<Role> roleList = roleRepository.findAllByDisplayNameIn(roleName);
            user.setRoles(roleList);

            if (roleList.stream().anyMatch(r -> Objects.equals(r.getQcLevel(), 4))) {
                String[] contractName = ExcelUtils.getValueAsString(row.getCell(8)).split(";");
                List<BigInteger> contractIds = userContractRepository.getIdByContractName(Arrays.stream(contractName).map(String::trim).collect(Collectors.toList()));
                user.setQcContractIds(contractIds.stream().map(b -> b.longValue()).collect(Collectors.toSet()));
            }

            users.add(user);
    }

    private List<User> validateFileImport(Workbook errorBook, Workbook workbook, ApiResponse apiResponse) throws IOException {
        Sheet sheet = workbook.getSheetAt(0);
        Sheet errorSheet = errorBook.getSheetAt(0);

        StringBuilder errorNote = new StringBuilder();
        List<User> users = new ArrayList<>();

        Set<String> uniqueEmail = new HashSet<>();

        checkMinimumNumberOfRow(errorSheet, errorNote, apiResponse);
        int errorColumn = 1;
        for (int rowIndex = 1; rowIndex < sheet.getPhysicalNumberOfRows() ; rowIndex++) {
            errorNote = new StringBuilder();
            Row row = sheet.getRow(rowIndex);
            if (!ExcelUtils.checkRowNotNull(row, 0, 8)) continue;

            Cell name = row.getCell(0);
            checkRequireCell("Họ tên", name, errorNote);

            Cell email = row.getCell(1);
            String emailStr = checkEmail(email, errorNote);

            Cell phoneNumber = row.getCell(2);
            checkPhoneNumber(phoneNumber, errorNote);

            List<Role> roleList = roleService.getRoleByQcLevels();

            Cell systemRoles = row.getCell(4);
            checkRole("Quyền hệ thống", systemRoles, errorNote, roleList, true);

            Cell area = row.getCell(5);
            checkArea(area, errorNote);

            Cell roles = row.getCell(6);
            checkRole("Vai trò", roles, errorNote, roleList, false);

            checkRoleQC(systemRoles, roles, roleList, errorNote);

            Cell department = row.getCell(7);
            checkDepartment(department, errorNote);

            if (Objects.nonNull(emailStr)  && uniqueEmail.contains(emailStr)) {
                errorNote.append("Email đã khai báo trong file. ");
            } else {
                uniqueEmail.add(emailStr);
            }

            Cell contract = row.getCell(8);
            checkContract(roles, contract, errorNote);

            if (errorNote.length() > 0) {
                apiResponse.setCode(ApiCode.FAIL);
                Row responseRow = Objects.nonNull(errorSheet.getRow(errorColumn)) ? errorSheet.getRow(errorColumn) : errorSheet.createRow(errorColumn);
                writeErrorDataToFile(responseRow, row, 0, 9);
                Cell errorCell = responseRow.createCell(9);
                errorCell.setCellValue(errorNote.toString());
                errorColumn++;
            } else {
                getImportUser(row, users);
            }
        }

        if (apiResponse.getCode().equals(ApiCode.FAIL)) {
            String fileName = "attachment/reports/user_import_"+System.currentTimeMillis()+".xlsx";
            saveFile(errorBook, fileName);
            apiResponse.setData(fileName);
        }
        return users;
    }

    private void checkRoleQC(Cell systemRoles, Cell roles, List<Role> roleList, StringBuilder errorNote) {

        String sysRoleStr = ExcelUtils.getValueAsString(systemRoles);
        String roleStr = ExcelUtils.getValueAsString(roles);
        if (Objects.nonNull(sysRoleStr) && Objects.nonNull(roleStr) && sysRoleStr.contains("Hệ thống Smart QC")) {
            String[] roleArr = roleStr.split(";");
            boolean haveQcRole = true;
            for (String role: roleArr) {
                if (roleList.stream().anyMatch(r -> r.getDisplayName().equals(role.trim()) && r.getType().equals(false) && Objects.nonNull(r.getQcLevel()))) {
                    haveQcRole = false;
                }
            }
            if (!haveQcRole) {
                errorNote.append("Tài khoàn có quyền với SmartQC, vui lòng chọn vai trò tương ứng");
            }
        }
    }

    private void checkContract(Cell roles, Cell contract, StringBuilder errorNote) {
        String roleName = ExcelUtils.getValueAsString(roles);
        String contractName = ExcelUtils.getValueAsString(contract);

        if (Objects.nonNull(roleName) && roleName.contains("Khách hàng (SmartQC)")) {
           if (Objects.isNull(contractName)) {
               errorNote.append("Đối với quyền khách hàng (SmartQC) bắt buộc phải có dự án");
               return;
           }
           String[] names = contractName.split(";");
           for (String name: names) {
               if (Objects.isNull(userContractRepository.existsByContractName(name.trim()))) {
                   errorNote.append("Dự án ").append(name).append(" không tồn tại");
               }
           }
        }
    }

    private void checkDepartment(Cell department, StringBuilder errorNote) {
        if (checkRequireCell("Phòng ban", department, errorNote)) {

            if (!departmentRepository.existsByName(ExcelUtils.getValueAsString(department))) {
                errorNote.append("Phòng ban ").append(ExcelUtils.getValueAsString(department).trim()).append(" không tồn tại. ");
            }
        }
    }

    private void checkRole(String cellName, Cell roles, StringBuilder errorNote, List<Role> roleList, boolean type) {
        if (checkRequireCell(cellName, roles, errorNote)) {
            String[] roleArr = ExcelUtils.getValueAsString(roles).split(";");
            for (String role: roleArr) {
                if (roleList.stream().noneMatch(r -> r.getDisplayName().equals(role.trim()) && r.getType().equals(type))) {
                    errorNote.append(cellName).append(" ").append(role.trim()).append(" không tồn tại hoặc tài khoản không có quyền tạo. ");
                }
            }
        }
    }

    private void checkArea(Cell area, StringBuilder errorNote) {
        if (checkRequireCell("Khu vực", area, errorNote)) {
            if (!areaRepository.existsByName(ExcelUtils.getValueAsString(area))) {
                errorNote.append("Khu vực không tồn tại. ");
            }
        }
    }

    private void checkSystemRole(Cell systemRoles, StringBuilder errorNote, List<Role> roleList) {
        if (checkRequireCell("Quyền hệ thống", systemRoles, errorNote)) {
            String[] roles = ExcelUtils.getValueAsString(systemRoles).split(";");
            for (String role: roles) {
                if (roleList.stream().noneMatch(r -> r.getDisplayName().equals(role.trim()) && r.getType())) {
                    errorNote.append("Quyền hệ thống ").append(role.trim()).append(" không tồn tại hoặc tài khoản không có quyền tạo. ");
                }
            }
        }
    }

    private void checkPhoneNumber(Cell phoneNumber, StringBuilder errorNote) {
        String phoneRegex = "^(0|\\+84|0084)(3[2-9]|5[2689]|7[06-9]|8[3-9]|9\\d)\\d{7}$";
        if (ExcelUtils.checkCellNotNull(phoneNumber) && ExcelUtils.getValueAsString(phoneNumber).matches(phoneRegex)) {
            errorNote.append("Số điện thoại không đúng định dạng");
        }
    }

    private String checkEmail(Cell email, StringBuilder errorNote) {
        if (!checkRequireCell("Tài khoản", email, errorNote)) return null;
        String emailStr = email.getStringCellValue();
//        String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
//        if (!emailStr.matches(EMAIL_REGEX)) {
//            errorNote.append("Email không đúng format. ");
//        }
        if (userRepository.existsByEmail(emailStr)) {
            errorNote.append("Email đã tồn tại. ");
        }
        return emailStr;
    }

    private boolean checkRequireCell(String cellName, Cell cell, StringBuilder errorNote) {
        if (!ExcelUtils.checkCellNotNull(cell)) {
            errorNote.append(cellName +" là bắt buộc. ");
            return false;
        }
        return true;
    }

    private boolean checkMinimumNumberOfRow(Sheet sheet, StringBuilder errorNote, ApiResponse apiResponse) {
        if (sheet.getPhysicalNumberOfRows() < 2) {
            Row row = sheet.createRow(1);
            Cell cell = row.createCell(0);
            errorNote.append("File import trống");
            apiResponse.setCode(ApiCode.FAIL);
            cell.setCellValue(errorNote.toString());
            errorNote = new StringBuilder();
            logger.info("errorNote: {}", errorNote);
        }
        return apiResponse.getCode().equals(ApiCode.FAIL);
    }


    private XSSFWorkbook createFileExcel(String templateName) throws IOException {
        ClassLoader classLoader = getClass().getClassLoader();
        XSSFWorkbook workbook;
        try {
            FileInputStream inputStream = new FileInputStream(classLoader.getResource("template").getPath() + templateName);
            workbook = new XSSFWorkbook(inputStream);
        } catch (Exception e) {
            InputStream inputStream = classLoader.getResourceAsStream("/template" + templateName);
            workbook = new XSSFWorkbook(inputStream);
        }
        return workbook;
    }

    private void saveFile(Workbook workbook, String fileName) {
        // lưu file
        try {
            FileOutputStream outputStream = new FileOutputStream(System.getProperty("user.dir") + "/" + fileName);
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ApiResponse getUserCreateTemplate() throws IOException {
        XSSFWorkbook workbook = createFileExcel("/TemplateCreateUser.xlsx");

        Sheet paramSheet = workbook.getSheetAt(1);

        List<Area> areas = areaRepository.findAll();
        List<Department> departments = departmentRepository.findAll();
        List<Role> allRole = roleService.getRoleByQcLevels();
        List<Role> systemRole = allRole.stream().filter(role -> role.getType()).collect(Collectors.toList());
        List<Role> userRole = allRole.stream().filter(role -> !role.getType()).collect(Collectors.toList());

        int numberOfRow = Math.max(Math.max(areas.size(), departments.size()), Math.max(systemRole.size(), userRole.size()));

        for (int i = 0; i < numberOfRow; i++) {
            Row row = paramSheet.createRow(i + 1);
            if (systemRole.size() > i) {
                Cell cell = row.createCell(0);
                cell.setCellValue(systemRole.get(i).getDisplayName());
            }
            if (areas.size() > i) {
                Cell cell = row.createCell(1);
                cell.setCellValue(areas.get(i).getName());
            }
            if (userRole.size() > i) {
                Cell cell = row.createCell(2);
                cell.setCellValue(userRole.get(i).getDisplayName());
            }
            if (departments.size() > i) {
                Cell cell = row.createCell(3);
                cell.setCellValue(departments.get(i).getName());
            }
        }

        String fileName = "attachment/reports/"+System.currentTimeMillis() + ".xlsx";
        FileOutputStream outputStream = new FileOutputStream(System.getProperty("user.dir") + "/" + fileName);
        workbook.write(outputStream);
        workbook.close();
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setData(fileName);
        return apiResponse;
    }

    public List<User> getSmartQcUser(List<String> roles) {
        String email = SecurityUtils.getCurrentUserLogin();
        return userRepository.getAllSmartQcUser(roles);
    }


    public List<User> getUserHavePrivilege(List<String> privileges, Pageable pageable) {
        return userRepository.getUserHavePrivilege(privileges);
    }

    public ApiResponse importUserSmartQC(MultipartFile file, Integer roleLvl) throws IOException {
        ApiResponse apiResponse = new ApiResponse();
        InputStream in = file.getInputStream();
        Workbook workbook = new XSSFWorkbook(in);
        Workbook errorSheet = createFileExcel( roleLvl.equals(1) ? "/TemplateCreateUserPM.xlsx" : "/TemplateCreateUserSubPM.xlsx");

        List<User> users = validateFileImportSmartQC(errorSheet, workbook, apiResponse, roleLvl);

        for (User user: users) {
            createSmartQCUser(user);
        }

        return apiResponse;
    }

    private void getImportUserSmartQC(Row row, List<User> users, Integer roleLvl) {

            User user = new User();

            String name = ExcelUtils.getValueAsString(row.getCell(0));
            user.setFullName(name);

            String email = ExcelUtils.getValueAsString(row.getCell(1));
            user.setEmail(email);

            if (ExcelUtils.checkCellNotNull(row.getCell(2))) {
                String password = ExcelUtils.getValueAsString(row.getCell(2));
                user.setPassword(password);
            }

            if (ExcelUtils.checkCellNotNull(row.getCell(3))) {
                String phoneNumber = ExcelUtils.getValueAsString(row.getCell(3));
                user.setPhone(phoneNumber);
            }

            if (ExcelUtils.checkCellNotNull(row.getCell(4))) {
                String description = ExcelUtils.getValueAsString(row.getCell(4));
                user.setNote(description);
            }


            String[] systemRoleName = new String[]{"Hệ thống Smart QC"};
            List<String> roleName;
            if (roleLvl.equals(1) || roleLvl.equals(0)) {
                String[] roles = ExcelUtils.getValueAsString(row.getCell(5)).split(";");
                roleName = Stream.concat(Arrays.stream(systemRoleName).map(String::trim), Arrays.stream(roles).map(String::trim)).collect(Collectors.toList());
            } else {
                roleName = Arrays.asList("Đội thi công (SmartQC)", "Hệ thống Smart QC");
            }

            Set<Role> roleList = roleRepository.findAllByDisplayNameIn(roleName);
            user.setRoles(roleList);

            if (roleLvl.equals(1) || roleLvl.equals(0)) {
                if (roleList.stream().anyMatch(r -> Objects.equals(r.getQcLevel(), 4))) {
                    String[] contractName = ExcelUtils.getValueAsString(row.getCell(6)).split(";");
                    List<BigInteger> contractIds = userContractRepository.getIdByContractName(Arrays.stream(contractName).map(String::trim).collect(Collectors.toList()));
                    user.setQcContractIds(contractIds.stream().map(BigInteger::longValue).collect(Collectors.toSet()));
                }
            }

            users.add(user);
    }

    private List<User> validateFileImportSmartQC(Workbook errorBook, Workbook workbook, ApiResponse apiResponse, Integer roleLvl) {
        Sheet sheet = workbook.getSheetAt(0);
        Sheet errorSheet = errorBook.getSheetAt(0);
        StringBuilder errorNote = new StringBuilder();

        Set<String> uniqueEmail = new HashSet<>();

        List<User> users = new ArrayList<>();

        checkMinimumNumberOfRow(errorSheet, errorNote, apiResponse);
        int errorColum = 1;
        for (int rowIndex = 1; rowIndex < sheet.getPhysicalNumberOfRows() ; rowIndex++) {
            errorNote = new StringBuilder();
            Row row = sheet.getRow(rowIndex);
            if (!ExcelUtils.checkRowNotNull(row, 0, 8)) continue;

            Cell name = row.getCell(0);
            checkRequireCell("Họ tên", name, errorNote);

            Cell email = row.getCell(1);
            String emailStr = checkEmail(email, errorNote);

            boolean isEmail = Objects.nonNull(emailStr) && emailStr.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
            Cell password = row.getCell(2);
            if (!isEmail) checkPassword(password, errorNote);

            Cell phoneNumber = row.getCell(3);
            checkPhoneNumber(phoneNumber, errorNote);

            if (Objects.nonNull(emailStr)  && uniqueEmail.contains(emailStr)) {
                errorNote.append("Email đã khai báo trong file. ");
            } else {
                uniqueEmail.add(emailStr);
            }

            if (roleLvl.equals(1) || roleLvl.equals(0)) {
                List<Role> roleList = roleRepository.findALLByQcLevelNotNullAndType(false);
                Cell roles = row.getCell(5);
                checkRoleQC(roles, roleList, errorNote);

                Cell contract = row.getCell(6);
                checkContract(roles, contract, errorNote);
            }

            if (errorNote.length() > 0) {
                apiResponse.setCode(ApiCode.FAIL);
                Row responseRow = Objects.nonNull(errorSheet.getRow(errorColum)) ? errorSheet.getRow(errorColum) : errorSheet.createRow(errorColum);
                writeErrorDataToFile(responseRow, row, 0, 7);
                Cell errorCell = responseRow.createCell(7);
                errorCell.setCellValue(errorNote.toString());
                errorColum++;
            } else {
                getImportUserSmartQC(row, users, roleLvl);
            }
        }

        if (apiResponse.getCode().equals(ApiCode.FAIL)) {
            String fileName = "attachment/reports/user_import_"+System.currentTimeMillis()+".xlsx";
            saveFile(errorBook, fileName);
            apiResponse.setData(fileName);
        }
        return users;
    }

    private void checkPassword(Cell password, StringBuilder errorNote) {
        if (ExcelUtils.checkCellNotNull(password)) {
            String pw = ExcelUtils.getValueAsString(password);
            if (Objects.nonNull(pw) && pw.length() < 8) {
                errorNote.append("Mật khẩu tổi thiểu 8 ký tự. ");
            }
        } else {
            errorNote.append("Mật khẩu là bắt buộc với tài khoản không phải email. ");
        }
    }

    private void checkRoleQC(Cell roles, List<Role> roleList, StringBuilder errorNote) {
        String roleStr = ExcelUtils.getValueAsString(roles);
        if (Objects.nonNull(roleStr)) {
            String[] roleArr = roleStr.split("[,;]");
            if (roleArr.length > 1) {
                errorNote.append("Vui lòng chỉ chọn một vai trò duy nhất. ");
                return;
            }
            for (String role: roleArr) {
                Optional<Role> roleOptional = roleList.stream().filter(e -> e.getDisplayName().toLowerCase().equals(role.toLowerCase().trim())).findFirst();
                if (!roleOptional.isPresent()) {
                    errorNote.append("Vui lòng chọn vai trò tương ứng thuộc hệ thống SmartQC. ");
                } else {
                    if (roleOptional.get().getQcLevel().equals(3)) {
                        errorNote.append("Tài khoản PM không có quyền tạo đội thi công. ");
                    } else {

                    }
                }
            }
        } else {
            errorNote.append("Vui lòng chọn vai trò tương ứng thuộc hệ thống SmartQC. ");
        }
    }

    public void requestForgotPasswordSmartQC(EmailDomainRequestDTO requestDTO) {
        User user = this.userRepository.findFirstByEmailIgnoreCase(requestDTO.getEmail());
        if(user == null) {
            throw new EmailNotFoundException();
        }

        user.setForgotPasswordToken(UUID.randomUUID().toString());
        user.setForgotPasswordTokenCreated(System.currentTimeMillis());
        userRepository.save(user);
        if(applicationProperties.getActivation().isEnableMail())
        {
            mailService.sendPasswordResetMailSmartQc(user, requestDTO.getDomain());
            logger.debug("Request forgot password user: #{}", user.getId());
        }
    }

    public User createSmartQCUser(User user) {
        beforeCreate(user);
        if (Objects.nonNull(user.getPassword())) {
            user.setEncryptedPassword(user.getPassword());
        }
        repository.save(user);
        afterCreateSmartQCUser(user);
        return user;
    }

    private void afterCreateSmartQCUser(User entity) {
        //lưu phòng ban
        if(Objects.nonNull(entity.getDepartments()) && entity.getDepartments().size() > 0) {
            for (Department department : entity.getDepartments()) {
                userDepartmentService.create(new UserDepartment(entity.getId(), department.getId()));
            }
        }

        // lưu chức vụ
        Optional.ofNullable(entity.getPositions())
                .orElse(Collections.emptySet())
                .forEach(position -> userPositionService.create(new UserPosition(null, entity.getId(), position.getId())));

        //lưu dự án cho người dùng
        if (Objects.nonNull(entity.getQcContractIds()) && entity.getQcContractIds().size() > 0) {
            List<UserContract> list = entity.getQcContractIds().stream().map(contractId -> new UserContract(entity.getId(), contractId)).collect(Collectors.toList());
            createUserContract(list);
        }

        if(entity.getActive() == null || !entity.getActive()){
            mailService.sendCreationEmailSmartQC(entity);
        }
    }


    public void writeErrorDataToFile(Row responseRow, Row row, Integer start, Integer end) {
        if (!ExcelUtils.checkRowNotNull(row, start, end)) {
            return;
        }
        for (int i = start; i < end; i++) {
            Cell responseCell = responseRow.createCell(i);
            if (ExcelUtils.checkCellNotNull(row.getCell(i))) {
                responseCell.setCellValue(ExcelUtils.getValueAsString(row.getCell(i)));
            }
        }
    }

    public String genActiveToken(Long userId) {
        User user = userRepository.findOne(userId);
        if (user == null) throw new EmailNotFoundException();

        StringBuilder tokenUrl = new StringBuilder(this.baseWebUrl).append("/#/reset-password?token=");
        if (Objects.nonNull(user.getActive()) && user.getActive()) {
            user.setForgotPasswordToken(UUID.randomUUID().toString());
            user.setForgotPasswordTokenCreated(System.currentTimeMillis());
            tokenUrl.append(user.getForgotPasswordToken()).append("&active=0");
        } else {
            user.setActivationToken(UUID.randomUUID().toString());
            user.setActivationTokenCreated(System.currentTimeMillis());
            tokenUrl.append(user.getActivationToken()).append("&active=1");
        }
        userRepository.save(user);
        tokenUrl.append("&email=").append(user.getEmail());
        return tokenUrl.toString();
    }

    public void deactivateMany(List<Long> ids) {
        ids.forEach(this::deactivate);
    }

    public Page<UserDTO> searchDto(Long roleId, Long areaId, List<Long> departmentIds, Long adminDepartmentId, List<Long> positionIds, Long adminPositionId,
                                   String service, String query, Pageable pageable) {
        query +=!query.isEmpty()?";email=='*@*'":"email=='*@*'";
        Page<User>  page = searchAdvance(roleId, areaId,departmentIds,adminDepartmentId,positionIds,adminPositionId,service,query, pageable);
        Page<UserDTO> userDTOPage = page.map(user -> {
            UserDTO dto = new UserDTO();
            dto.setId(user.getId());
            dto.setFullName(user.getFullName());
            dto.setEmail(user.getEmail());
            dto.setDepartments(user.getDepartments());
            dto.setPositions(user.getPositions());
            return dto;
        });
        return userDTOPage;
    }

    public Page<UserDTO> searchUserApprove(PrivilegeDTO dto, Pageable pageable) {
        String query = "";
        if (dto.getFullName() !=null && !dto.getFullName().isEmpty() ) {
            query = "fullName =='*"+ dto.getFullName() +"*'";
        }
        query = addPrivilegeCondition(query,dto.getPrivileges());
        Page<User> page = super.search(query, pageable);
        Page<UserDTO> userDTOPage = page.map(user -> {
            UserDTO d = new UserDTO();
            d.setId(user.getId());
            d.setFullName(user.getFullName()+ "-" + user.getEmail());
            d.setEmail(user.getEmail());
            return d;
        });
        return userDTOPage;
    }

    public String createUserContract(List<UserContract> userContracts) {
        String token = SecurityUtils.getCurrentUserJWT();
        String response = null;
        try {
            response = RequestUtil.sendInternalPostRequest( gateWay + "/smart-qc/api/user-contract/create-many", ObjectMapperUtil.toJsonString(userContracts), null,serviceId, privateKey);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public String deleteByUserId(Long userId) {
        String token = SecurityUtils.getCurrentUserJWT();
        String response = null;
        try {
            response = RequestUtil.callDELETERequest( gateWay + "/smart-qc/api/user-contract/delete-by-user-id?userId=" + userId ,token);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    @Cacheable(cacheNames = ErpCache.PERMISSION,key = "#userId.toString()",unless="#result == null")
    public Set<String> getAuthorities(Long userId) {
        User user = userRepository.findOneWithRolesById(userId);
        Set<String> authorities = new HashSet<>();
        for(Role role : user.getRoles()) {
            authorities.add(role.getName());
            for(Privilege privilege : role.getPrivileges()) {
                authorities.add(privilege.getName());
            }
        }
        return authorities;
    }
}
