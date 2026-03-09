package vnpt.tech.masterdata.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vnpt.tech.masterdata.models.UserContract;

import java.math.BigInteger;
import java.util.List;
import java.util.Set;

public interface UserContractRepository extends JpaRepository<UserContract, Long> {
    List<UserContract> findAllByUserId(Long userId);

    void deleteAllByUserId(Long userId);

    @Query(nativeQuery = true, value = "Select id from qc_contract where name = ?")
    Long existsByContractName(String name);

    @Query(nativeQuery = true, value = "Select id from qc_contract where name in :name")
    List<BigInteger> getIdByContractName(@Param("name") List<String> name);
}
