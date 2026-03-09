package vnpt.tech.masterdata.endpoints;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vnpt.tech.core.CrudApiEndpoint;
import vnpt.tech.masterdata.models.District;
import vnpt.tech.masterdata.service.DistrictService;

@RestController
@RequestMapping("auth/api/district")
public class DistrictEndpoint extends CrudApiEndpoint<District, Long> {
    private DistrictService districtService;

    public DistrictEndpoint(DistrictService service) {
        super(service);
        this.districtService = service;
        this.baseUrl = "auth/api/district";
    }
}
