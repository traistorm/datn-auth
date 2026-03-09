package vnpt.tech.umgr.repositories;

import org.springframework.data.jpa.repository.Query;
import vnpt.tech.core.CustomJpaRepository;
import vnpt.tech.umgr.models.ModelRestriction;

import java.math.BigInteger;
import java.util.List;
import java.util.Set;


public interface ModelRestrictionRepository extends CustomJpaRepository<ModelRestriction,Long> {
    List<ModelRestriction> findAllByUserId(Long userId);
    Boolean existsByUkey(String key);
    void deleteAllByUkeyNotInAndUserId(Set<String> keys, Long id);



}

