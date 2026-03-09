package vnpt.tech.masterdata.service;

import org.springframework.stereotype.Service;
import vnpt.tech.core.CrudService;
import vnpt.tech.masterdata.models.UserDepartment;
import vnpt.tech.masterdata.repositories.UserDepartmentRepository;

import java.util.List;

@Service
public class UserDepartmentService extends CrudService<UserDepartment, Long> {

    private final UserDepartmentRepository userDepartmentRepository;

    public UserDepartmentService(UserDepartmentRepository userDepartmentRepository) {
        this.repository = this.userDepartmentRepository = userDepartmentRepository;
    }

    public void deleteAllByUserId(Long userId){
        userDepartmentRepository.deleteAllByUserId(userId);
    }

    public List<UserDepartment> findAllByUserId(Long userId){
        return userDepartmentRepository.findAllByUserId(userId);
    }
}
