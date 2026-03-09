package vnpt.tech.masterdata.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vnpt.tech.core.CrudService;
import vnpt.tech.masterdata.models.Area;
import vnpt.tech.masterdata.models.District;
import vnpt.tech.masterdata.repositories.DistrictRepository;

import java.util.Objects;

@Service
public class DistrictService extends CrudService<District, Long> {
    private DistrictRepository districtRepository;

    private AreaService areaService;

    public DistrictService(DistrictRepository repository) {
        this.repository = this.districtRepository = repository;
    }

    @Autowired
    public void setAreaService(AreaService areaService) {
        this.areaService = areaService;
    }

    @Override
    protected void beforeCreate(District entity) {
        super.beforeCreate(entity);
        // Set area name
        Area area = areaService.get(entity.getAreaId());
        if (Objects.nonNull(area)) {
            entity.setAreaName(area.getName());
        }
    }

    @Override
    protected void beforeUpdate(District entity) {
        super.beforeUpdate(entity);
        // Set area name
        Area area = areaService.get(entity.getAreaId());
        if (Objects.nonNull(area)) {
            entity.setAreaName(area.getName());
        }
    }
}
