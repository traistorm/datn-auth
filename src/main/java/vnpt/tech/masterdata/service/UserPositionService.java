package vnpt.tech.masterdata.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vnpt.tech.masterdata.models.UserPosition;
import vnpt.tech.masterdata.repositories.UserPositionRepository;

@Service
public class UserPositionService {

    @Autowired
    private UserPositionRepository userPositionRepository;

    public void deleteAllByUserId(Long userId) {
        userPositionRepository.deleteAllByUserId(userId);
    }

    public void create(UserPosition userPosition) {
        userPositionRepository.save(userPosition);
    }
}