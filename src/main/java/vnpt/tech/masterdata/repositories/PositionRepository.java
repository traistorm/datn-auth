package vnpt.tech.masterdata.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vnpt.tech.core.CustomJpaRepository;
import vnpt.tech.masterdata.models.Position;

import java.util.Set;

@Repository
public interface PositionRepository extends CustomJpaRepository<Position, Long> {

    Boolean existsByName(String name);

    Boolean existsByNameAndIdNot(String name, Long id);

    @Query(value = "SELECT * FROM base_position WHERE id in (select position_id from base_user_position where user_id = ?1)",
            nativeQuery = true)
    Set<Position> getAllByUserId(Long userId);
}
