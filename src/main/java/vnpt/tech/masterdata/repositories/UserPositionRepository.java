package vnpt.tech.masterdata.repositories;

import org.springframework.stereotype.Repository;
import vnpt.tech.core.CustomJpaRepository;
import vnpt.tech.masterdata.models.UserPosition;

@Repository
public interface UserPositionRepository extends CustomJpaRepository<UserPosition, Long> {

    void deleteAllByUserId(Long userId);

    Boolean existsByPositionId(Long positionId);
}
