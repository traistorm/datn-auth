package vnpt.tech.masterdata.endpoints;

import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import vnpt.tech.core.CrudApiEndpoint;
import vnpt.tech.masterdata.models.Area;
import vnpt.tech.masterdata.service.AreaService;

import java.util.List;

/**
 * Created by hiepnd
 * Date: 09/08/2021
 * Time: 2:57 PM
 * Contact me via mail hiepnd@vnpt-technology.vn
 */
@RestController
@RequestMapping("auth/api/area")
public class AreaEndPoint extends CrudApiEndpoint<Area, Long> {

    private AreaService areaService;

    public AreaEndPoint(AreaService service) {
        super(service);
        this.areaService = service;
        this.baseUrl = "auth/api/area";
    }

    @Override
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<List<Area>> list(Pageable pageable) {
        List<Area> page = areaService.findAllArea();
        HttpHeaders headers = new HttpHeaders();
        return new ResponseEntity<>(page,headers, HttpStatus.OK);
    }
}
