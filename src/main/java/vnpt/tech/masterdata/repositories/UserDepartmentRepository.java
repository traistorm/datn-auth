package vnpt.tech.masterdata.repositories;

import org.springframework.stereotype.Repository;
import vnpt.tech.core.CustomJpaRepository;
import vnpt.tech.masterdata.models.UserDepartment;

import java.util.Arrays;
import java.util.List;

@Repository
public interface UserDepartmentRepository extends CustomJpaRepository<UserDepartment, Long> {
    List<UserDepartment> findAllByUserId(Long userId);

    void deleteAllByUserId(Long userId);

    Boolean existsByDepartmentId(Long departmentId);

    List<UserDepartment> findByDepartmentIdIn(List<Long> departmentIds);
}
