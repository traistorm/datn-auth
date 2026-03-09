package vnpt.tech.umgr.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import vnpt.tech.umgr.models.FireBaseToken;
import vnpt.tech.umgr.models.User;

import java.util.List;

public interface FireBaseTokenRepository extends JpaRepository<FireBaseToken, Long> {
    List<FireBaseToken> findAllByUser(User user);

    @Query(nativeQuery = true, value = "Select * from base_user_firebase where user_id = ?1")
    List<FireBaseToken> getAllByUserId(Long id);

    Boolean existsByTokenAndUser(String token, User user);
}
