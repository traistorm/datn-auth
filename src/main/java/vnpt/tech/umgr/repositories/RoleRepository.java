package vnpt.tech.umgr.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import vnpt.tech.umgr.models.Role;
import vnpt.tech.core.CustomJpaRepository;
import vnpt.tech.umgr.models.Role;

import java.util.List;
import java.util.Set;

/**
 * Created by quocvi3t on 11/13/17.c
 */
public interface RoleRepository extends CustomJpaRepository<Role,Long> {
    @EntityGraph(attributePaths = {"privileges","users"})
    Role findOneWithPrivilegesById(Long id);
    Role findFirstByName(String name);

    Set<Role> findAllByNameIn(List<String> names);
    Page<Role> findAllByNameNotIn(Set<String> defaultRoles, Pageable pageable);

    List<Role> findALLByQcLevelNotNullAndType(boolean type);

    List<Role> findAllByOrderByIdDesc();



    Set<Role> findAllByDisplayNameIn(List<String> name);
}

