package vnpt.tech.umgr.repositories;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vnpt.tech.umgr.models.User;
import vnpt.tech.core.CustomJpaRepository;
import vnpt.tech.core.CustomJpaRepository;
import vnpt.tech.umgr.models.User;

import java.math.BigInteger;
import java.util.List;
import java.util.Set;

/**
 * Created by quocvi3t on 11/13/17.
 */
@Repository
public interface UserRepository extends CustomJpaRepository<User,Long> {
    @EntityGraph(attributePaths = {"roles","areas"})
    User findOneWithRolesById(Long id);
    User findFirstByEmailIgnoreCase(String email);
    @EntityGraph(attributePaths = {"roles","areas"})
    User findOneWithRolesByEmail(String email);
    List<User> findAllByIdIn(Set<Long> ids);
    User findFirstByJwtToken(String token);
    @Modifying
    @Query(value = "UPDATE base_users SET jwt_token = NULL where id = ?1", nativeQuery = true)
    void clearJwtToken(Long id);
    User findFirstById(Long id);
    List<User> findAllByIdInAndActive(Set<Long> ids, Boolean active);

    @Query(value = "Select distinct(area_id)  from base_user_area where user_id = ?1", nativeQuery = true)
    Set<BigInteger> getArea(Long id);

    @Query(value = "Select distinct(user_id)  from base_user_area where area_id in ?1", nativeQuery = true)
    Set<BigInteger> getUserInArea(Set<Long> areaIds);

    @Query(value = "Select distinct(user_id)  from base_user_role where role_id in :roleIds", nativeQuery = true)
    Set<BigInteger> getUserInRole(@Param("roleIds") Set<Long> roleIds);

    @Query(value = "Select distinct(user_id)  from base_user_area where area_id = ?1", nativeQuery = true)
    Set<BigInteger> getUserInArea(Long areaId);

    @Query(value = "Select distinct(user_id)  from base_user_department where department_id in ?1", nativeQuery = true)
    Set<BigInteger> getUserInDepartment(List<Long> departmentId);

    @Query(value = "Select distinct(user_id)  from base_user_position where position_id in ?1", nativeQuery = true)
    Set<BigInteger> getUserInPosition(List<Long> positionId);

    @Query(value = "Select distinct(user_id)  from base_user_role where role_id  =?1 ", nativeQuery = true)
    Set<BigInteger> getUserByRole(Long roleId);

    Boolean existsByEmail(String email);

    @Query(value = "select distinct u.* from base_users u join base_user_role ur on u.id = ur.user_id join base_roles r on r.id = ur.role_id where r.name in :roles", nativeQuery = true)
    List<User> getAllSmartQcUser(@Param("roles") List<String> roles);


    @Query(nativeQuery = true, value = "SELECT DISTINCT u.* \n" +
            "FROM base_users u \n" +
            "JOIN base_user_role ur ON u.id = ur.user_id \n" +
            "JOIN base_roles r ON ur.role_id = r.id \n" +
            "LEFT JOIN base_role_privilege rp ON r.id = rp.role_id \n" +
            "LEFT JOIN base_privileges p ON rp.privilege_id = p.id \n" +
            "WHERE p.name IN :privileges AND u.active <> 0")
    List<User> getUserHavePrivilege(@Param("privileges") List<String> privileges);
}
