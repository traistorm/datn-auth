package vnpt.tech.masterdata.endpoints;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vnpt.tech.core.ApiResponse;
import vnpt.tech.core.CrudApiEndpoint;
import vnpt.tech.masterdata.models.Department;
import vnpt.tech.masterdata.models.DepartmentPrefixRange;
import vnpt.tech.masterdata.service.DepartmentPrefixRangeService;
import vnpt.tech.masterdata.service.DepartmentService;
import vnpt.tech.umgr.utils.SecurityUtils;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("auth/api/department")
public class DepartmentEndPoint extends CrudApiEndpoint<Department, Long> {
    private final Logger logger = LoggerFactory.getLogger(DepartmentEndPoint.class);
    private final DepartmentService departmentService;

    @Autowired
    private DepartmentPrefixRangeService departmentPrefixRangeService;

    public DepartmentEndPoint(DepartmentService departmentService) {
        super(departmentService);
        this.departmentService = departmentService;
        this.baseUrl = "/api/department";
    }

    @GetMapping("/stat-document-prefix-by-department-id")
    public List<DepartmentPrefixRange> statDocumentPrefixByDepartmentIds(@RequestParam("departmentIds") List<Long> departmentIds) {
        Long userId = SecurityUtils.getCurrentUserId();
        logger.info("Start: User {} request statDocumentPrefixByDepartmentIds with departmentId={}", userId, departmentIds);

        List<DepartmentPrefixRange> result = departmentPrefixRangeService.statDocumentPrefixByDepartmentIds(departmentIds);

        logger.info("End: User {} statDocumentPrefixByDepartmentIds result={} for departmentId={}", userId, result, departmentIds);
        return result;
    }

    @GetMapping("/get-group-info")
    public List<Department> getGroupInfo(@RequestParam("groupIds") List<Long> groupIds) {
        Long userId = SecurityUtils.getCurrentUserId();
        logger.info("Start: User {} request getGroupInfo with groupIds={}", userId, groupIds);

        List<Department> result = departmentService.getGroupInfo(groupIds);

        logger.info("End: User {} getGroupInfo result={} for groupIds={}", userId, result, groupIds);
        return result;
    }

    @GetMapping("/get-document-prefix-lowest-available")
    public String getDocumentPrefixLowestAvailable(@RequestParam("departmentId") Long departmentId) {
        Long userId = SecurityUtils.getCurrentUserId();
        logger.info("Start: User {} request getDocumentPrefixLowestAvailable with departmentId={}", userId, departmentId);

        String result = departmentPrefixRangeService.getDocumentPrefixLowestAvailable(departmentId);

        logger.info("End: User {} getDocumentPrefixLowestAvailable result={} for departmentId={}", userId, result, departmentId);
        return result;
    }

    @PostMapping("/change-document-prefix-status")
    public void changeDocumentPrefixStatus(
            @RequestParam("status") String status, // USED, UNUSED
            @RequestParam("documentPrefix") BigDecimal documentPrefix) {
        Long userId = SecurityUtils.getCurrentUserId();
        logger.info("Start: User {} request changeDocumentPrefixStatus", userId);

        departmentPrefixRangeService.changeDocumentPrefixStatus(status, documentPrefix);

        logger.info("End: User {} request changeDocumentPrefixStatus", userId);
    }

    @RequestMapping(path = "/import", method = RequestMethod.POST)
    public ApiResponse importDepartment(@RequestParam("file") MultipartFile file) throws Exception {
        logger.info("Import DepartmentEndPoint by {}", SecurityUtils.getCurrentUserLogin());
        return departmentService.importDepartment(file);
    }

    @RequestMapping(path = "/export", method = RequestMethod.GET)
    public ApiResponse exportDepartment(@RequestParam("query") String query, @PageableDefault(size = 20) Pageable pageable) throws Exception {
        logger.info("Export DepartmentEndPoint by {}", SecurityUtils.getCurrentUserLogin());
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setData(departmentService.exportDepartment(query, pageable));
        return apiResponse;
    }

    @RequestMapping(path = "/template-import", method = RequestMethod.GET)
    public ApiResponse templateImport() throws Exception {
        logger.info("Export templateImport by {}", SecurityUtils.getCurrentUserLogin());
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setData(departmentService.templateImport());
        return apiResponse;
    }

}
