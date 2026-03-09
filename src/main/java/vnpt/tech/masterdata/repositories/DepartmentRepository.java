package vnpt.tech.masterdata.repositories;

import org.springframework.stereotype.Repository;
import vnpt.tech.core.CustomJpaRepository;
import vnpt.tech.masterdata.models.Department;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface DepartmentRepository extends CustomJpaRepository<Department, Long> {

    Set<Department> findAllByIdIn(List<Long> ids);

    Boolean existsByName(String name);

    Boolean existsByNameAndIdNot(String name, Long id);

    Optional<Department> findFirstByName(String name);
}
