package vnpt.tech.masterdata.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import vnpt.tech.core.CrudService;
import vnpt.tech.entities.jpa.core.IdEntity;
import vnpt.tech.masterdata.models.Department;
import vnpt.tech.masterdata.models.DepartmentPrefixRange;
import vnpt.tech.masterdata.repositories.DepartmentPrefixRangeRepository;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

@Slf4j
@Service
public class DepartmentPrefixRangeService extends CrudService<DepartmentPrefixRange, Long> {
    private final DepartmentPrefixRangeRepository departmentPrefixRangeRepository;

    @Autowired
    private DepartmentService departmentService;

    public DepartmentPrefixRangeService(DepartmentPrefixRangeRepository repository) {
        this.repository = this.departmentPrefixRangeRepository = repository;
    }

    public boolean existsByDocumentPrefix(Long departmentId, BigDecimal documentPrefixStart, BigDecimal documentPrefixEnd) {
        return departmentPrefixRangeRepository.existsByDocumentPrefix(departmentId, documentPrefixStart, documentPrefixEnd);
    }

    public List<DepartmentPrefixRange> findByDepartmentIdInOrderByPriorityAsc(List<Long> departmentIds) {
        return departmentPrefixRangeRepository.findByDepartmentIdInOrderByPriorityAsc(departmentIds);
    }

    public void create(List<DepartmentPrefixRange> prefixRanges, Long departmentId) {
        if (!CollectionUtils.isEmpty(prefixRanges) && Objects.nonNull(departmentId)) {
            List<DepartmentPrefixRange> finalPrefixRanges = prefixRanges;
            prefixRanges =
                    IntStream.range(0, prefixRanges.size())
                            .mapToObj(i -> {
                                DepartmentPrefixRange o = finalPrefixRanges.get(i);
                                o.setDepartmentId(departmentId);
                                o.setPriority((long) (i + 1)); // set priority từ 1
                                return o;
                            })
                            .collect(Collectors.toList());
            super.create(prefixRanges);
        }
    }

    public List<DepartmentPrefixRange> beforeUpdate(List<DepartmentPrefixRange> oldPrefixRanges,
                                                    List<DepartmentPrefixRange> newPrefixRanges, Long departmentId) {
        if (Objects.isNull(departmentId)) return new ArrayList<>();

        // Lấy các entity đã dùng
        List<DepartmentPrefixRange> oldRanges = new ArrayList<>();
        if (!CollectionUtils.isEmpty(oldPrefixRanges)) {
            oldRanges = oldPrefixRanges.stream()
                    .filter(pr -> !CollectionUtils.isEmpty(pr.getDocumentPrefixUsed()))
                    .map(pr -> {
                        DepartmentPrefixRange copy = new DepartmentPrefixRange();
                        copy.setDepartmentId(departmentId);
                        copy.setDocumentPrefixStart(pr.getDocumentPrefixStart());
                        copy.setDocumentPrefixEnd(pr.getDocumentPrefixEnd());
                        copy.setDocumentPrefixUsed(pr.getDocumentPrefixUsed());
                        return copy;
                    })
                    .collect(Collectors.toList());

        }
        // Các entity mới
        List<DepartmentPrefixRange> newRanges = new ArrayList<>();
        if (!CollectionUtils.isEmpty(newPrefixRanges)) {
            newRanges = newPrefixRanges.stream()
                    .filter(pr -> CollectionUtils.isEmpty(pr.getDocumentPrefixUsed()))
                    .map(pr -> {
                        DepartmentPrefixRange copy = new DepartmentPrefixRange();
                        copy.setDepartmentId(departmentId);
                        copy.setDocumentPrefixStart(pr.getDocumentPrefixStart());
                        copy.setDocumentPrefixEnd(pr.getDocumentPrefixEnd());
                        return copy;
                    })
                    .collect(Collectors.toList());
        }
        // Gộp lại và sort theo priority
        List<DepartmentPrefixRange> all = Stream.concat(oldRanges.stream(), newRanges.stream())
                .sorted(Comparator.comparing(DepartmentPrefixRange::getPriority, Comparator.nullsLast(Long::compareTo)))
                .collect(Collectors.toList());

        // set lại priority từ 1
        IntStream.range(0, all.size())
                .forEach(i -> all.get(i).setPriority((long) (i + 1)));

        return all;
    }


    public void update(List<DepartmentPrefixRange> prefixRanges, Long departmentId) {
        List<DepartmentPrefixRange> AllDepartmentPrefixRanges = beforeUpdate(
                departmentPrefixRangeRepository.findByDepartmentIdOrderByPriorityAsc(departmentId), prefixRanges, departmentId);
        if (!CollectionUtils.isEmpty(AllDepartmentPrefixRanges)) {
            departmentPrefixRangeRepository.deleteAllByDepartmentId(departmentId);
            super.create(AllDepartmentPrefixRanges);
        }
    }

    public void updateAndCreate(List<Department> departments) {
        if (CollectionUtils.isEmpty(departments)) return;

        List<Long> departmentIds = departments.stream().filter(Objects::nonNull).map(IdEntity::getId).collect(Collectors.toList());

        List<DepartmentPrefixRange> AllDepartmentPrefixRanges = new ArrayList<>();

        List<DepartmentPrefixRange> old = departmentPrefixRangeRepository.findByDepartmentIdInOrderByPriorityAsc(departmentIds);
        Map<Long, List<DepartmentPrefixRange>> oldMap = old.stream()
                .collect(Collectors.groupingBy(DepartmentPrefixRange::getDepartmentId));

        for (Department department : departments) {
            AllDepartmentPrefixRanges.addAll(beforeUpdate(oldMap.get(department.getId()), department.getPrefixRanges(), department.getId()));
        }


        if (!CollectionUtils.isEmpty(AllDepartmentPrefixRanges)) {
            departmentPrefixRangeRepository.deleteAllByDepartmentIdIn(departmentIds);
            super.create(AllDepartmentPrefixRanges);
        }
    }

    public List<DepartmentPrefixRange> getAll() {
        List<DepartmentPrefixRange> allDepartmentPrefixRanges = departmentPrefixRangeRepository.findAll();
        List<Department> departments = departmentService.findAll();

        Map<Long, String> departmentMap = departments.stream()
                .collect(Collectors.toMap(Department::getId, Department::getName));

        for (DepartmentPrefixRange prefixRange : allDepartmentPrefixRanges) {
            prefixRange.setDepartmentName(departmentMap.get(prefixRange.getDepartmentId()));
        }

        return allDepartmentPrefixRanges;
    }


    public String getDocumentPrefixLowestAvailable(Long departmentId) {
//        Department department = departmentService.findFirstByName(departmentName);
//        if (Objects.isNull(department)) return null;

        List<DepartmentPrefixRange> prefixRanges =
                departmentPrefixRangeRepository.findByDepartmentIdOrderByPriorityAsc(departmentId);

        for (DepartmentPrefixRange range : prefixRanges) {
            BigDecimal start = range.getDocumentPrefixStart();
            BigDecimal end = range.getDocumentPrefixEnd();

            Set<BigDecimal> used = Optional.ofNullable(range.getDocumentPrefixUsed())
                    .orElseGet(HashSet::new)
                    .stream()
                    .map(BigDecimal::stripTrailingZeros)
                    .collect(Collectors.toCollection(HashSet::new));

            for (BigDecimal current = start; current.compareTo(end) <= 0; current = current.add(BigDecimal.ONE)) {
                BigDecimal key = current.stripTrailingZeros();

                if (!used.contains(key)) {
                    used.add(key);
                    range.setDocumentPrefixUsed(used);
                    super.beforeUpdate(range);
                    departmentPrefixRangeRepository.save(range);

                    return String.format("%05d", current.longValueExact());
                }
            }
        }
        return null;
    }


    public void changeDocumentPrefixStatus(String status, BigDecimal documentPrefix) {
        if (documentPrefix == null || status == null) {
            throw new IllegalArgumentException("Document prefix and status must not be null");
        }

        documentPrefix = documentPrefix.stripTrailingZeros();
        DepartmentPrefixRange targetRange = departmentPrefixRangeRepository.findFirstByDocumentPrefix(documentPrefix);

        if (targetRange == null) {
            throw new IllegalArgumentException("No prefix range found for given documentPrefix");
        }

        Set<BigDecimal> used = Optional.ofNullable(targetRange.getDocumentPrefixUsed())
                .orElseGet(HashSet::new)
                .stream()
                .map(BigDecimal::stripTrailingZeros)
                .collect(Collectors.toCollection(HashSet::new));

        boolean changed = false;

        if ("USED".equalsIgnoreCase(status)) {
            if (!used.contains(documentPrefix)) {
                used.add(documentPrefix);
                changed = true;
            }
        } else if ("UNUSED".equalsIgnoreCase(status)) {
            if (used.contains(documentPrefix)) {
                used.remove(documentPrefix);
                changed = true;
            }
        } else {
            throw new IllegalArgumentException("Status must be either USED or UNUSED");
        }

        if (changed) {
            targetRange.setDocumentPrefixUsed(used);
            super.beforeUpdate(targetRange);
            departmentPrefixRangeRepository.save(targetRange);
        }

    }

    public Set<BigInteger> getDepartmentIdByPrefix(BigDecimal documentPrefix) {
        return departmentPrefixRangeRepository.getDepartmentIdByPrefix(documentPrefix);
    }

    public List<DepartmentPrefixRange> statDocumentPrefixByDepartmentIds(List<Long> departmentIds) {
        List<Object[]> result = departmentPrefixRangeRepository.statDocumentPrefixByDepartmentIds(departmentIds);
        if (result.isEmpty()) return null;
        return result.stream()
                .map(obj -> new DepartmentPrefixRange(((Number) obj[0]).longValue(), (String) obj[1], (BigDecimal) obj[2], (BigDecimal) obj[3], (BigDecimal) obj[4]))
                .collect(Collectors.toList());
    }
}
