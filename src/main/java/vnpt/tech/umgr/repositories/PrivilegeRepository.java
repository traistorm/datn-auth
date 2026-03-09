package vnpt.tech.umgr.repositories;

import vnpt.tech.umgr.models.Privilege;
import vnpt.tech.core.CustomJpaRepository;
import vnpt.tech.umgr.models.Privilege;

/**
 * Created by quocvi3t on 11/13/17.
 */
public interface PrivilegeRepository extends CustomJpaRepository<Privilege,Long> {
    Privilege findFirstByName(String name);
}
