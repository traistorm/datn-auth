package vnpt.tech.masterdata.service;


import org.apache.commons.lang.StringUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;
import vnpt.tech.core.ApiCode;
import vnpt.tech.core.ApiResponse;
import vnpt.tech.core.CrudService;
import vnpt.tech.exceptions.BadRequestAlertException;
import vnpt.tech.masterdata.models.Department;
import vnpt.tech.masterdata.models.DepartmentPrefixRange;
import vnpt.tech.masterdata.models.UserDepartment;
import vnpt.tech.masterdata.repositories.DepartmentRepository;
import vnpt.tech.masterdata.repositories.UserDepartmentRepository;
import vnpt.tech.utils.ExcelUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;


@Service
public class DepartmentService extends CrudService<Department, Long> {
    private final DepartmentRepository departmentRepository;
    private final UserDepartmentRepository userDepartmentRepository;

    @Autowired
    private DepartmentPrefixRangeService departmentPrefixRangeService;

    private static final String[] DEPARTMENTS = {"VPTH", "BNL", "TCKT", "BQL DAĐT", "TTĐH THHL", "BCL", "PC&KSNB", "BC", "SPC", "HEC", "STC", "SCC", "PEO", "TKHL", "NMSXĐT", "DVKT", "VHHT"};

    public DepartmentService(DepartmentRepository departmentRepository, UserDepartmentRepository userDepartmentRepository) {
        this.userDepartmentRepository = userDepartmentRepository;
        this.repository = this.departmentRepository = departmentRepository;
    }

    public List<Department> getGroupInfo(List<Long> groupIds) {
        if (groupIds == null || groupIds.isEmpty()) return null;

        if (groupIds.contains(1L)) {
            List<Department> departments = super.findAll();
            renderDepartments(departments);
            return Arrays.stream(DEPARTMENTS)
                    .map(name -> departments.stream().filter(d -> d.getName().equals(name)).findFirst().orElse(null))
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
        }

        return null;
    }

    @Override
    protected void beforeCreate(Department entity) {
        super.beforeCreate(entity);
        if (departmentRepository.existsByName(entity.getName())) {
            throw new BadRequestAlertException("nameExisted", "Department", "nameExisted");
        }

        if (!CollectionUtils.isEmpty(entity.getPrefixRanges())) {
            for (DepartmentPrefixRange prefixRange : entity.getPrefixRanges()) {
                if (departmentPrefixRangeService.existsByDocumentPrefix(0L, prefixRange.getDocumentPrefixStart(), prefixRange.getDocumentPrefixEnd())) {
                    throw new BadRequestAlertException("documentPrefixExisted", "Department", "documentPrefixExisted");
                }
            }
        }
    }

    @Override
    protected void afterCreate(Department entity) {
        super.afterCreate(entity);

        departmentPrefixRangeService.create(entity.getPrefixRanges(), entity.getId());
    }

    @Override
    protected void beforeUpdate(Department entity) {
        super.beforeUpdate(entity);
        if (departmentRepository.existsByNameAndIdNot(entity.getName(), entity.getId())) {
            throw new BadRequestAlertException("nameExisted", "Department", "nameExisted");
        }

        if (!CollectionUtils.isEmpty(entity.getPrefixRanges())) {
            for (DepartmentPrefixRange prefixRange : entity.getPrefixRanges()) {
                if (departmentPrefixRangeService.existsByDocumentPrefix(entity.getId(), prefixRange.getDocumentPrefixStart(), prefixRange.getDocumentPrefixEnd())) {
                    throw new BadRequestAlertException("documentPrefixExisted", "Department", "documentPrefixExisted");
                }
            }
        }
    }

    @Override
    protected void afterUpdate(Department old, Department updated) {
        super.afterUpdate(old, updated);

        departmentPrefixRangeService.update(updated.getPrefixRanges(), updated.getId());
    }

    @Override
    protected void afterDelete(Department entity) {
        super.afterDelete(entity);
    }

    @Override
    public Page<Department> search(String query, Pageable pageable) {
        Page<Department> page = super.search(renderParams(query), pageable);
        renderDepartments(page.getContent());
        return page;
    }

    public Department findFirstByName(String departmentName) {
        return departmentRepository.findFirstByName(departmentName).orElse(null);
    }

    public List<Department> getListByQuery(String query, Pageable pageable) {
        Pageable expandedPageable = new PageRequest(pageable.getPageNumber(), 10000, pageable.getSort());
        Page<Department> fullPage = super.search(renderParams(query), expandedPageable);
        List<Department> allDepartments = fullPage.getContent();
        renderDepartments(allDepartments);

        return allDepartments;
    }

    public String renderParams(String query) {
        BigDecimal documentPrefix = null;
        if (StringUtils.isNotBlank(query)) {
            String documentPrefixString = "";
            try {
                query = URLDecoder.decode(query, StandardCharsets.UTF_8.toString());
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }

            String[] parts = query.split(";");
            for (String part : parts) {
                part = part.trim();
                if (part.startsWith("documentPrefix==")) {
                    documentPrefixString = part;
                    String value = part.split("==")[1].replace("\"", "").replace("*", "").trim();
                    if (StringUtils.isNotBlank(value)) {
                        try {
                            documentPrefix = new BigDecimal(value);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }

            query = query.replace(documentPrefixString + ";", "").trim();
            query = query.replace(documentPrefixString, "").trim();
        }

        if (documentPrefix != null) {
            Set<BigInteger> bigIntegers = departmentPrefixRangeService.getDepartmentIdByPrefix(documentPrefix);
            query += (StringUtils.isNotBlank(query) ? ";" : "") + "id=in=" + vnpt.tech.utils.StringUtils.toString(bigIntegers);
        }

        return query;
    }

    @Override
    public List<Department> findAll() {
        List<Department> result = super.findAll();

        renderDepartments(result);

        return result;
    }

    private void renderDepartments(List<Department> departments) {
        if (CollectionUtils.isEmpty(departments)) return;
        // Lấy list id của tất cả department trong page
        List<Long> departmentIds = departments.stream()
                .map(Department::getId)
                .collect(Collectors.toList());

        // 1. Lấy toàn bộ departmentId mà userDepartment tồn tại
        Set<Long> nonDeletableIds = userDepartmentRepository.findByDepartmentIdIn(departmentIds)
                .stream()
                .map(UserDepartment::getDepartmentId)
                .collect(Collectors.toSet());

        // 2. Lấy toàn bộ prefix ranges của tất cả departments
        List<DepartmentPrefixRange> allPrefixRanges =
                departmentPrefixRangeService.findByDepartmentIdInOrderByPriorityAsc(departmentIds);

        Map<Long, List<DepartmentPrefixRange>> prefixRangeMap = allPrefixRanges.stream()
                .collect(Collectors.groupingBy(DepartmentPrefixRange::getDepartmentId));

        // 3. Gán lại dữ liệu cho từng department
        for (Department department : departments) {
            if (nonDeletableIds.contains(department.getId())) {
                department.setAllowDelete(false);
            }

            List<DepartmentPrefixRange> ranges = prefixRangeMap.get(department.getId());
            if (!CollectionUtils.isEmpty(ranges)) {
                department.setPrefixRanges(ranges);
                department.setAllDocumentPrefixUsed();
            }
        }

    }


    public ApiResponse importDepartment(MultipartFile file) throws IOException {
        ApiResponse apiResponse = new ApiResponse();
        Workbook workbook = new XSSFWorkbook(file.getInputStream());
        Sheet sheet = workbook.getSheetAt(0);

        List<Department> departments = handleData(sheet, apiResponse);

        if (!ApiCode.FAIL.equals(apiResponse.getCode()) && !departments.isEmpty()) {
            // save department
            departmentRepository.save(departments);

            // save prefix ranges
            departmentPrefixRangeService.updateAndCreate(departments);

            String fileName = "attachment/department/import_success_" + System.currentTimeMillis() + ".xlsx";
            saveFile(workbook, fileName);
        } else {
            String fileName = "attachment/department/import_fail_" + System.currentTimeMillis() + ".xlsx";
            saveFile(workbook, fileName);
            apiResponse.setData(fileName);
        }
        return apiResponse;
    }

    private List<Department> handleData(Sheet sheet, ApiResponse apiResponse) {
        if (sheet.getPhysicalNumberOfRows() < 3 || sheet.getRow(1).getPhysicalNumberOfCells() < 4) {
            throw new BadRequestAlertException("File invalid format", "Department", "InvalidFormat");
        }

        // all departments
        Map<String, Department> departmentAllMap = super.findAll().stream()
                .collect(Collectors.toMap(Department::getName, Function.identity(), (a, b) -> a));

        // all prefix ranges
        List<DepartmentPrefixRange> prefixRangeAll = new ArrayList<>(departmentPrefixRangeService.getAll());
        List<DepartmentPrefixRange> prefixRangeAllNew = new ArrayList<>();

        List<Department> result = new ArrayList<>();

        for (int i = 2; i <= sheet.getPhysicalNumberOfRows(); i++) {
            Row row = sheet.getRow(i);
            Row nextRow = sheet.getRow(i + 1);
            if (i != 2 && isEmptyRow(row) && isEmptyRow(nextRow)) break; // 2 dòng trống thì break

            // validate name
            String name = ExcelUtils.getValueAsString(row.getCell(1));
            StringBuilder error = new StringBuilder();
            name = validateRequired(name, error);

            if (error.length() == 0) {
                Department dept = departmentAllMap.get(name);

                // validate range
                List<DepartmentPrefixRange> prefixRangeList = new ArrayList<>();
                for (int col = 2; col <= row.getLastCellNum() - 1; col += 2) { // Các cột từ 2 trở đi chứa start-end, 2 cột 1 cặp
                    String startStr = ExcelUtils.getValueAsString(row.getCell(col));
                    String endStr = ExcelUtils.getValueAsString(row.getCell(col + 1));

                    BigDecimal[] range = validateRange(startStr, endStr, name, departmentAllMap, prefixRangeAll, prefixRangeAllNew, error);

                    if (range[0] != null && range[1] != null) {
                        prefixRangeList.add(new DepartmentPrefixRange(range[0], range[1], col - 1L, null, null, name));
                    }
                }

                if (error.length() == 0) {
                    if (dept != null && dept.getId() != null) {
                        dept.setPrefixRanges(prefixRangeList);
                        super.beforeUpdate(dept);

                        result.add(dept);

                        prefixRangeAllNew.addAll(prefixRangeList);
                    } else if (dept != null) {
                        error.append(" Trùng tên đơn vị ").append(dept.getName()).append(", ");
                    } else if (Objects.nonNull(name)) {
                        Department newDept = new Department();
                        newDept.setName(name);
                        newDept.setPrefixRanges(prefixRangeList);
                        super.beforeCreate(newDept);

                        result.add(newDept);

                        prefixRangeAllNew.addAll(prefixRangeList);
                    }
                }
            }

            if (error.length() > 0) {
                apiResponse.setCode(ApiCode.FAIL);
                apiResponse.setMessage(ApiCode.FAIL_MSG);
                row.createCell(row.getLastCellNum()).setCellValue(error.toString());
            }
        }
        return result;
    }

    private boolean isEmptyRow(Row row) {
        return !ExcelUtils.checkRowNotNull(row, 0, 3);
    }

    private BigDecimal[] validateRange(String startStr, String endStr, String name,
                                       Map<String, Department> departmentAllMap,
                                       List<DepartmentPrefixRange> prefixRangeAll,
                                       List<DepartmentPrefixRange> prefixRangeAllNew,
                                       StringBuilder error) {
        BigDecimal start = validateQuantity(startStr, "Bắt đầu", error);
        BigDecimal end = validateQuantity(endStr, "Kết thúc", error);

        if (Objects.nonNull(name)) {
            if ((Objects.nonNull(start) ^ Objects.nonNull(end))) {
                error.append(" Nhập cả hai trường bắt đầu và kết thúc hoặc không điền trường nào, ");
            } else if (Objects.nonNull(start)) {
                if (start.compareTo(end) > 0) {
                    error.append(" Dải số (").append(start).append(", ").append(end).append(") kết thúc phải lớn hơn bắt đầu, ");
                }

                if (error.length() == 0) {
                    Department dept = departmentAllMap.get(name);
                    if (dept != null && dept.getId() != null) {
                        DepartmentPrefixRange conflict = findConflict(prefixRangeAll, dept.getId(), start, end);
                        if (conflict != null && !Objects.equals(conflict.getDocumentPrefixStart(), start) && !Objects.equals(conflict.getDocumentPrefixEnd(), end)) {
                            error.append(" Dải số (").append(start).append(", ").append(end).append(") đã được sử dụng bởi đơn vị ")
                                    .append(conflict.getDepartmentName()).append(" trong hệ thống, ");
                        }

                        if (conflict != null && Objects.equals(conflict.getDocumentPrefixStart(), start) && Objects.equals(conflict.getDocumentPrefixEnd(), end)) {
                            return new BigDecimal[]{null, null};
                        }
                    }

                    DepartmentPrefixRange newConflict = findConflict(prefixRangeAllNew, null, start, end);
                    if (newConflict != null) {
                        error.append(" Dải số (").append(start).append(", ").append(end).append(") đã được sử dụng bởi đơn vị ")
                                .append(newConflict.getDepartmentName()).append(", ");
                    }
                }
            }
        }
        return new BigDecimal[]{start, end};
    }

    private String validateRequired(String value, StringBuilder errorNote) {
        if (Objects.isNull(value) || value.trim().isEmpty()) {
            errorNote.append("Đơn vị không được bỏ trống, ");
            return null;
        }
        return value;
    }

    private BigDecimal validateQuantity(String value, String fieldName, StringBuilder errorNote) {
        if (Objects.isNull(value) || value.trim().isEmpty()) return null;
        try {
            BigDecimal quantity = new BigDecimal(value);
            if (quantity.compareTo(BigDecimal.ZERO) < 0) {
                errorNote.append(fieldName).append(" phải là số nguyên >= 0, ");
                return null;
            }
            return quantity;
        } catch (NumberFormatException e) {
            errorNote.append(fieldName).append(" phải là số nguyên >= 0, ");
            return null;
        }
    }

    private DepartmentPrefixRange findConflict(List<DepartmentPrefixRange> prefixRanges, Long departmentId,
                                               BigDecimal start, BigDecimal end) {
        return prefixRanges.stream()
                .filter(d -> Objects.nonNull(d.getDocumentPrefixStart()) && Objects.nonNull(d.getDocumentPrefixEnd()))
                .filter(d -> {
                    Set<BigDecimal> used = Optional.ofNullable(d.getDocumentPrefixUsed()).orElse(Collections.emptySet());

                    // kiểm tra 2 khoảng số có bị chồng lên nhau không
                    boolean overlaps = (Objects.isNull(departmentId) || !Objects.equals(d.getDepartmentId(), departmentId)) &&
                            start.compareTo(d.getDocumentPrefixEnd()) <= 0 && end.compareTo(d.getDocumentPrefixStart()) >= 0;

                    // kiểm tra bất kì số trong khoảng (start, end) có thuộc used hay ko
                    boolean usedCheck = Stream.iterate(start, i -> i.add(BigDecimal.ONE))
                            .limit(end.subtract(start).add(BigDecimal.ONE).intValue())
                            .anyMatch(used::contains);

                    return overlaps || usedCheck;

                })
                .findFirst()
                .orElse(null);


    }

    private void saveFile(Workbook workbook, String fileName) throws IOException {
        // build full path
        String fullPath = System.getProperty("user.dir") + File.separator + fileName;
        File file = new File(fullPath);

        // tạo thư mục cha nếu chưa có
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            if (!parent.mkdirs()) {
                throw new IOException("Không thể tạo thư mục: " + parent.getAbsolutePath());
            }
        }

        try (FileOutputStream outputStream = new FileOutputStream(file)) {
            workbook.write(outputStream);
        }
        workbook.close();
    }

    public String exportDepartment(String query, Pageable pageable) throws IOException {
        List<Department> departments = getListByQuery(query, pageable);

        XSSFWorkbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Departments");

        // Header
        int maxRanges = departments.stream()
                .mapToInt(d -> d.getPrefixRanges() == null ? 0 : d.getPrefixRanges().size())
                .max()
                .orElse(0);
        createHeader(sheet, workbook, maxRanges);

        // Style border cho data
        CellStyle dataStyle = createDataCellStyle(workbook);

        int rowIndex = 2; // bắt đầu từ dòng sau header
        for (Department department : departments) {
            Row row = sheet.createRow(rowIndex++);
            int col = 0;

            Cell stt = row.createCell(col++);
            stt.setCellValue(rowIndex - 2);
            stt.setCellStyle(dataStyle);

            Cell name = row.createCell(col++);
            name.setCellValue(department.getName());
            name.setCellStyle(dataStyle);

            String value = department.getAllDocumentPrefixUsed().stream()
                    .map(o -> String.format("%05d", o.intValueExact()))
                    .collect(Collectors.joining(", "));
            Cell used = row.createCell(col++);
            used.setCellValue(value);
            used.setCellStyle(dataStyle);

            List<DepartmentPrefixRange> prefixRanges = CollectionUtils.isEmpty(department.getPrefixRanges()) ? new ArrayList<>() : department.getPrefixRanges();
            for (int i = 0; i <= maxRanges - 1; i++) {
                Cell startCell = row.createCell(col++);
                startCell.setCellStyle(dataStyle);
                Cell endCell = row.createCell(col++);
                endCell.setCellStyle(dataStyle);

                if (i < prefixRanges.size()) {
                    DepartmentPrefixRange prefixRange = prefixRanges.get(i);
                    startCell.setCellValue(String.format("%05d", prefixRange.getDocumentPrefixStart().intValueExact()));
                    endCell.setCellValue(String.format("%05d", prefixRange.getDocumentPrefixEnd().intValueExact()));
                }
            }
        }


        String fileName = "attachment/department/department_export_" + System.currentTimeMillis() + ".xlsx";
        saveFile(workbook, fileName);
        return fileName;
    }


    private void createHeader(Sheet sheet, Workbook workbook, int maxRanges) {
        // Style cho header
        CellStyle headerStyle = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        headerStyle.setFont(font);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);

        headerStyle.setFillForegroundColor(IndexedColors.PALE_BLUE.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // Dòng 0
        Row row0 = sheet.createRow(0);
        row0.setHeightInPoints(20);

        // Dòng 1
        Row row1 = sheet.createRow(1);
        row1.setHeightInPoints(20);

        // Helper: apply border cho merged region
        BiConsumer<CellRangeAddress, Sheet> applyBorder = (range, s) -> {
            RegionUtil.setBorderTop(BorderStyle.THIN.getCode(), range, s);
            RegionUtil.setBorderBottom(BorderStyle.THIN.getCode(), range, s);
            RegionUtil.setBorderLeft(BorderStyle.THIN.getCode(), range, s);
            RegionUtil.setBorderRight(BorderStyle.THIN.getCode(), range, s);
        };

        // --- Cột Stt (merge row 0-1) ---
        Cell sttCell = row0.createCell(0);
        sttCell.setCellValue("STT");
        sttCell.setCellStyle(headerStyle);
        CellRangeAddress sttRange = new CellRangeAddress(0, 1, 0, 0);
        sheet.addMergedRegion(sttRange);
        applyBorder.accept(sttRange, sheet);

        // --- Cột Đơn Vị (merge row 0-1) ---
        Cell donViCell = row0.createCell(1);
        donViCell.setCellValue("Đơn Vị");
        donViCell.setCellStyle(headerStyle);
        CellRangeAddress donviRange = new CellRangeAddress(0, 1, 1, 1);
        sheet.addMergedRegion(donviRange);
        applyBorder.accept(donviRange, sheet);
        sheet.setColumnWidth(1, 5000);

        // --- Prefix đã sử dụng (merge row 0-1) ---
        Cell used = row0.createCell(2);
        used.setCellValue("Prefix đã sử dụng");
        used.setCellStyle(headerStyle);
        CellRangeAddress usedRange = new CellRangeAddress(0, 1, 2, 2);
        sheet.addMergedRegion(usedRange);
        applyBorder.accept(usedRange, sheet);
        sheet.setColumnWidth(2, 5000);

        // --- 3 nhóm Dải số (mỗi nhóm 2 cột con) ---
        int colIndex = 3;
        for (int i = 1; i <= maxRanges; i++) {
            // merge header "Dải số"
            Cell daiSoCell = row0.createCell(colIndex);
            daiSoCell.setCellValue("Dải số");
            daiSoCell.setCellStyle(headerStyle);

            CellRangeAddress daiSoRange = new CellRangeAddress(0, 0, colIndex, colIndex + 1);
            sheet.addMergedRegion(daiSoRange);
            applyBorder.accept(daiSoRange, sheet);

            // sub-headers: Bắt đầu, Kết thúc
            Cell batDauCell = row1.createCell(colIndex);
            batDauCell.setCellValue("Bắt đầu");
            batDauCell.setCellStyle(headerStyle);

            Cell ketThucCell = row1.createCell(colIndex + 1);
            ketThucCell.setCellValue("Kết thúc");
            ketThucCell.setCellStyle(headerStyle);

            colIndex += 2;
        }
    }

    public String templateImport() throws IOException {
        List<Department> departments = findAll();

        XSSFWorkbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Departments");

        // Header
        int maxRanges = departments.stream()
                .mapToInt(d -> d.getPrefixRanges() == null ? 0 : d.getPrefixRanges().size())
                .max()
                .orElse(0);
        createHeaderTemplateImport(sheet, workbook, maxRanges);

        // Style border cho data
        CellStyle dataStyle = createDataCellStyle(workbook);

        int rowIndex = 2; // bắt đầu từ dòng sau header
        for (Department department : departments) {
            Row row = sheet.createRow(rowIndex++);
            int col = 0;

            Cell stt = row.createCell(col++);
            stt.setCellValue(rowIndex - 2);
            stt.setCellStyle(dataStyle);

            Cell name = row.createCell(col++);
            name.setCellValue(department.getName());
            name.setCellStyle(dataStyle);

            List<DepartmentPrefixRange> prefixRanges = department.getPrefixRanges();
            for (int i = 0; i <= maxRanges - 1; i++) {
                Cell startCell = row.createCell(col++);
                startCell.setCellStyle(dataStyle);
                Cell endCell = row.createCell(col++);
                endCell.setCellStyle(dataStyle);

                if (i < prefixRanges.size()) {
                    DepartmentPrefixRange prefixRange = prefixRanges.get(i);
                    startCell.setCellValue(String.format("%05d", prefixRange.getDocumentPrefixStart().longValueExact()));
                    endCell.setCellValue(String.format("%05d", prefixRange.getDocumentPrefixEnd().longValueExact()));
                }
            }
        }


        String fileName = "attachment/department/department_template_" + System.currentTimeMillis() + ".xlsx";
        saveFile(workbook, fileName);
        return fileName;
    }


    private void createHeaderTemplateImport(Sheet sheet, Workbook workbook, int maxRanges) {
        // Style cho header
        CellStyle headerStyle = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        headerStyle.setFont(font);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);

        headerStyle.setFillForegroundColor(IndexedColors.PALE_BLUE.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // Dòng 0
        Row row0 = sheet.createRow(0);
        row0.setHeightInPoints(20);

        // Dòng 1
        Row row1 = sheet.createRow(1);
        row1.setHeightInPoints(20);

        // Helper: apply border cho merged region
        BiConsumer<CellRangeAddress, Sheet> applyBorder = (range, s) -> {
            RegionUtil.setBorderTop(BorderStyle.THIN.getCode(), range, s);
            RegionUtil.setBorderBottom(BorderStyle.THIN.getCode(), range, s);
            RegionUtil.setBorderLeft(BorderStyle.THIN.getCode(), range, s);
            RegionUtil.setBorderRight(BorderStyle.THIN.getCode(), range, s);
        };

        // --- Cột Stt (merge row 0-1) ---
        Cell sttCell = row0.createCell(0);
        sttCell.setCellValue("STT");
        sttCell.setCellStyle(headerStyle);
        CellRangeAddress sttRange = new CellRangeAddress(0, 1, 0, 0);
        sheet.addMergedRegion(sttRange);
        applyBorder.accept(sttRange, sheet);

        // --- Cột Đơn Vị (merge row 0-1) ---
        Cell donViCell = row0.createCell(1);
        donViCell.setCellValue("Đơn Vị");
        donViCell.setCellStyle(headerStyle);
        CellRangeAddress donviRange = new CellRangeAddress(0, 1, 1, 1);
        sheet.addMergedRegion(donviRange);
        applyBorder.accept(donviRange, sheet);
        sheet.setColumnWidth(1, 5000);

        // --- 3 nhóm Dải số (mỗi nhóm 2 cột con) ---
        int colIndex = 2;
        for (int i = 1; i <= maxRanges; i++) {
            // merge header "Dải số"
            Cell daiSoCell = row0.createCell(colIndex);
            daiSoCell.setCellValue("Dải số");
            daiSoCell.setCellStyle(headerStyle);

            CellRangeAddress daiSoRange = new CellRangeAddress(0, 0, colIndex, colIndex + 1);
            sheet.addMergedRegion(daiSoRange);
            applyBorder.accept(daiSoRange, sheet);

            // sub-headers: Bắt đầu, Kết thúc
            Cell batDauCell = row1.createCell(colIndex);
            batDauCell.setCellValue("Bắt đầu");
            batDauCell.setCellStyle(headerStyle);

            Cell ketThucCell = row1.createCell(colIndex + 1);
            ketThucCell.setCellValue("Kết thúc");
            ketThucCell.setCellStyle(headerStyle);

            colIndex += 2;
        }
    }


    // Style cho data cell
    private CellStyle createDataCellStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        return style;
    }


}
