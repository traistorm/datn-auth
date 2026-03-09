package vnpt.tech.umgr.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vnpt.tech.core.CrudService;
import vnpt.tech.exceptions.*;
import vnpt.tech.exceptions.BadRequestAlertException;
import vnpt.tech.umgr.models.Role;
import vnpt.tech.umgr.models.User;
import vnpt.tech.umgr.repositories.RoleRepository;
import vnpt.tech.umgr.utils.SecurityUtils;
import vnpt.tech.constants.UserConstant;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.Transactional;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Created by quocvi3t on 11/16/17.
 */
@Service
@Transactional
public class RoleService extends CrudService<Role,Long> {
    private static Logger logger = LoggerFactory.getLogger(RoleService.class);
    @PersistenceContext
    private EntityManager entityManager;

    private UserService userService;

    @Autowired
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    RoleRepository roleRepository;
    public RoleService(RoleRepository repository) {
        this.repository = this.roleRepository = repository;
    }

    @Override
    public Role get(Long id) {
        return this.roleRepository.findOneWithPrivilegesById(id);
    }

    @Override
    public Page<Role> findAll(Pageable pageable){
        if(SecurityUtils.isCurrentUserInRole(UserConstant.ROLE_SYSTEM_ADMIN)){
            return roleRepository.findAll(pageable); // duoc tim thay tat ca cac role
        } else {
            Set<String> defaultRoles = new HashSet<>();
            defaultRoles.add(UserConstant.ROLE_SYSTEM_ADMIN); // khong duoc tim thay role system admin
            return roleRepository.findAllByNameNotIn(defaultRoles,pageable);
        }
    }

    @Override
    public Page<Role> search(String query, Pageable pageable) {
        if(!SecurityUtils.isCurrentUserInRole(UserConstant.ROLE_SYSTEM_ADMIN)){
            if(query.isEmpty()){
                query =  "name!="+ UserConstant.ROLE_SYSTEM_ADMIN;
            } else {
                query +=  ";name!="+ UserConstant.ROLE_SYSTEM_ADMIN;
            }
        }
        return super.search(query, pageable);
    }

    @Override
    protected void beforeCreate(Role entity) {
        entity.setTenantId(SecurityUtils.getTenantId());
        super.beforeCreate(entity);
        entity.setDisplayName(entity.getName());
        if(entity.getType() !=null && entity.getType()){
            throw new BadRequestAlertException("Cannot delete default role","role","defaultRole");
        }

        if(entity != null && entity.getPrivileges() != null && entity.getPrivileges().isEmpty())
            throw new RoleHasNoPrivilegeException();

        if(entity != null) {
            Role exist = this.roleRepository.findFirstByName(entity.getName());
            if(exist != null)
                throw new RoleAlreadyUsedException();
        }
    }


    @Override
    protected void beforeUpdate(Role entity) {
        super.beforeUpdate(entity);

        entity.setDisplayName(entity.getName());

        if(entity.getType()) {
            //can not delete a system object
            throw new UnauthorizedExpcetion("canNotEditSystemObject");
        }

        Role role = this.roleRepository.findFirstByName(entity.getName());
        if(role != null && !role.getId().equals(entity.getId())) {
            throw new RoleAlreadyUsedException();
        }
    }

    @Override
    protected void beforeDelete(Role entity) {
        super.beforeDelete(entity);

        if(entity.getType()) {
            //can not delete a system object
            throw new UnauthorizedExpcetion("canNotDeleteSystemObject");
        }

        if(entity.getPrivileges() != null && !entity.getPrivileges().isEmpty()){
            deletePrivilegeRelationByRoleId(entity.getId());
        }
    }

    public void deletePrivilegeRelationByRoleId(Long roleId){
        String query = "DELETE FROM base_role_privilege where role_id = " + roleId;
        Query q = entityManager.createNativeQuery(query);
        q.executeUpdate();
    }

    public List<Role> getRoleByQcLevels() {
        User currentUser = userService.findUserWithAuthorities(SecurityUtils.getCurrentUserLogin());
        List<Integer> qcLevels = currentUser.getRoles().stream()
                .filter(role -> Objects.nonNull(role.getQcLevel()))
                .map(Role::getQcCreateLevels)
                .flatMap(List::stream).collect(Collectors.toList()); // Convert back to a list

        List<Role> roles = roleRepository.findAllByOrderByIdDesc();
        
        if (isSubAdmin(currentUser)) {
            roles.removeIf(r ->
                    (
                        r.getType()
                        && currentUser.getRoles().stream().noneMatch(ur -> ur.getId().equals(r.getId()))
                        || Objects.equals(r.getName(), "ROLE_SUB_ADMIN")
                    )
                        ||
                    (
                        !r.getType()
                        && Objects.isNull(r.getQcLevel())
                        && !Objects.equals(r.getCreatedBy(), currentUser.getEmail())
                    )
            );
        } else if (!isAdmin(currentUser)) {
            roles.removeIf(r -> (Objects.isNull(r.getQcLevel()) || Objects.equals(r.getQcLevel(), 0)) && !r.getName().equals("ROLE_SMARTQC"));
        }
        
        roles.removeIf(r -> Objects.nonNull(r.getQcLevel())
                && !Objects.equals(r.getQcLevel(), 0)
                && !qcLevels.contains(r.getQcLevel())
        );

        return roles;
    }

    private boolean isSubAdmin(User user) {
        return user.getRoles().stream().anyMatch(r -> Objects.equals(r.getName(), "ROLE_SUB_ADMIN"));
    }

    private boolean isAdmin(User user) {
        return user.getRoles().stream().anyMatch(r -> Objects.equals(r.getName(), "ROLE_SYSTEM_ADMIN"));
    }

    public Set<Role> getDefaultRole(){
        List<String> defaultRoles = new ArrayList<>();
        defaultRoles.add(UserConstant.ROLE_INITIATIVE);
        defaultRoles.add("ROLE_INITIATIVE_CANDIDATE");
        return roleRepository.findAllByNameIn(defaultRoles);
    }
}
