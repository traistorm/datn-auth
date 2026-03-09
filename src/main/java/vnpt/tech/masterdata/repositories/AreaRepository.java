package vnpt.tech.masterdata.repositories;

import org.springframework.stereotype.Repository;
import vnpt.tech.core.CustomJpaRepository;
import vnpt.tech.masterdata.models.Area;

import java.util.List;
import java.util.Set;

/**
 * Created by hiepnd
 * Date: 09/08/2021
 * Time: 2:49 PM
 * Contact me via mail hiepnd@vnpt-technology.vn
 */
@Repository
public interface AreaRepository extends CustomJpaRepository<Area, Long> {
    Area findFirstByName(String n);
    Area findFirstById(Long id);
    List<Area> findAllByIdIn(Set<Long> ids);

    Boolean existsByName(String name);
}
