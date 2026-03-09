package vnpt.tech.masterdata.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vnpt.tech.core.CustomJpaRepository;
import vnpt.tech.masterdata.models.DepartmentPrefixRange;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.Set;

@Repository
public interface DepartmentPrefixRangeRepository extends CustomJpaRepository<DepartmentPrefixRange, Long> {
    void deleteAllByDepartmentId(Long departmentId);

    void deleteAllByDepartmentIdIn(List<Long> departmentIds);

    List<DepartmentPrefixRange> findByDepartmentIdOrderByPriorityAsc(Long departmentId);

    List<DepartmentPrefixRange> findByDepartmentIdInOrderByPriorityAsc(List<Long> departmentIds);

    @Query(value = "SELECT * FROM base_department_prefix_range " +
            "WHERE :documentPrefix BETWEEN document_prefix_start AND document_prefix_end " +
            "ORDER BY priority ASC " +
            "LIMIT 1", nativeQuery = true)
    DepartmentPrefixRange findFirstByDocumentPrefix(@Param("documentPrefix") BigDecimal documentPrefix);


    @Query(value =
            "SELECT CASE WHEN EXISTS( " +
                    "   SELECT 1 " +
                    "   FROM base_department_prefix_range pr " +  // đổi alias
                    "   WHERE pr.department_id <> :currentId " +
                    "     AND ( " +
                    "         (:start <= pr.document_prefix_end AND :end >= pr.document_prefix_start) " +
                    "         OR JSON_CONTAINS(pr.document_prefix_used, CAST(:start AS JSON), '$') " +
                    "         OR JSON_CONTAINS(pr.document_prefix_used, CAST(:end AS JSON), '$') " +
                    "     ) " +
                    "   LIMIT 1 " +
                    ") THEN 'true' ELSE 'false' END",
            nativeQuery = true)
    boolean existsByDocumentPrefix(@Param("currentId") Long currentId,
                                   @Param("start") BigDecimal start,
                                   @Param("end") BigDecimal end);


    @Query(value =
            "SELECT seq.n " +
                    "FROM base_department_prefix_range r " +
                    "JOIN ( " +
                    "    SELECT a.a + 10*b.a + 100*c.a + 1000*d.a + 10000*e.a + 100000*f.a + 1000000*g.a AS n " +
                    "    FROM (SELECT 0 a UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 " +
                    "          UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9) a " +
                    "    CROSS JOIN (SELECT 0 a UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 " +
                    "          UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9) b " +
                    "    CROSS JOIN (SELECT 0 a UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 " +
                    "          UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9) c " +
                    "    CROSS JOIN (SELECT 0 a UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 " +
                    "          UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9) d " +
                    "    CROSS JOIN (SELECT 0 a UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 " +
                    "          UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9) e " +
                    "    CROSS JOIN (SELECT 0 a UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 " +
                    "          UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9) f " +
                    "    CROSS JOIN (SELECT 0 a UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 " +
                    "          UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9) g " +
                    ") seq " +
                    "WHERE r.department_id = :departmentId " +
                    "  AND seq.n BETWEEN r.document_prefix_start AND r.document_prefix_end " +
                    "  AND NOT JSON_CONTAINS(r.document_prefix_used, CAST(seq.n AS JSON), '$') " +
                    "ORDER BY r.priority ASC, seq.n ASC " +
                    "LIMIT 1",
            nativeQuery = true)
    BigDecimal findLowestAvailable(@Param("departmentId") Long departmentId);

    @Query(
            value = "SELECT DISTINCT department_id " +
                    "FROM base_department_prefix_range " +
                    "WHERE :documentPrefix BETWEEN document_prefix_start AND document_prefix_end",
            nativeQuery = true
    )
    Set<BigInteger> getDepartmentIdByPrefix(@Param("documentPrefix") BigDecimal documentPrefix);

    @Query(value =
            "SELECT " +
                    "  bpr.department_id, " +
                    "  bd.name AS department_name, " +
                    "  SUM(COALESCE(bpr.document_prefix_end, 0) - COALESCE(bpr.document_prefix_start, 0) + 1) AS totalDocumentPrefix, " +
                    "  SUM(COALESCE(JSON_LENGTH(bpr.document_prefix_used), 0)) AS totalDocumentPrefixUsed, " +
                    "  SUM((COALESCE(bpr.document_prefix_end, 0) - COALESCE(bpr.document_prefix_start, 0) + 1) - COALESCE(JSON_LENGTH(bpr.document_prefix_used), 0)) AS totalDocumentPrefixUnUsed " +
                    "FROM base_department_prefix_range bpr " +
                    "LEFT JOIN base_department bd ON bd.id = bpr.department_id " +
                    "WHERE bpr.department_id IN (:departmentIds) " +
                    "GROUP BY bpr.department_id, bd.name",
            nativeQuery = true)
    List<Object[]> statDocumentPrefixByDepartmentIds(@Param("departmentIds") List<Long> departmentIds);

}
