package vnpt.tech.masterdata.endpoints;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vnpt.tech.core.CrudApiEndpoint;
import vnpt.tech.masterdata.models.Position;
import vnpt.tech.masterdata.service.PositionService;

@RestController
@RequestMapping("auth/api/position")
public class PositionEndPoint extends CrudApiEndpoint<Position, Long> {
    public PositionEndPoint(PositionService positionService) {
        super(positionService);
        this.baseUrl = "auth/api/position";
    }
}
