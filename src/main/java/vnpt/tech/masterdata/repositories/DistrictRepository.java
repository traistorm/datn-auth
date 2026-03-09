package vnpt.tech.masterdata.repositories;

import org.springframework.stereotype.Repository;
import vnpt.tech.core.CustomJpaRepository;
import vnpt.tech.masterdata.models.District;

@Repository
public interface DistrictRepository extends CustomJpaRepository<District, Long> {
}
