package vnpt.tech.masterdata.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vnpt.tech.constants.Constants;
import vnpt.tech.core.CrudService;
import vnpt.tech.masterdata.models.Area;
import vnpt.tech.masterdata.repositories.AreaRepository;
import vnpt.tech.umgr.services.UserService;

import java.util.*;

/**
 * Created by hiepnd
 * Date: 09/08/2021
 * Time: 2:51 PM
 * Contact me via mail hiepnd@vnpt-technology.vn
 */
@Service
public class AreaService extends CrudService<Area, Long> {

    private AreaRepository areaRepository;
    private UserService userService;

    @Autowired
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    public AreaService(AreaRepository repository) {
        this.repository = this.areaRepository = repository;
    }

    public Area findByName(String name){
        return areaRepository.findFirstByName(name);
    }

    @Override
    public Page<Area> search(String query, Pageable pageable) {
        if(query !=null && !query.isEmpty()){
            query +=";id!=" + Constants.ALL_AREA;
        } else {
            query ="id!=" + Constants.ALL_AREA;
        }
        return super.search(query, pageable);
    }

    public List<Area> findAllArea(){
        Set<Long> areaIds = userService.getAreaIds();
        List<Area> areas = new LinkedList<>();
        if(areaIds == null || areaIds.contains(Constants.ALL_AREA)){
            areas = areaRepository.findAll();
        } else if(areaIds.size() > 0){
            areas = areaRepository.findAllByIdIn(areaIds);
        }
        List<Area> result = new LinkedList<>();
        Area all = null;
        for(Area area: areas){
            if(area.getId().equals(Constants.ALL_AREA)){
                all = area;
            } else {
                result.add(area);
            }
        }
        if(all !=null){
            result.add(0,all);
        }
        return result;
    }

    public Map<Long,Long> getMapDmsAgentId(){
        List<Area> areas = areaRepository.findAll();
        Map<Long,Long> map = new HashMap<>();
        for(Area area: areas){
            map.put(area.getId(), area.getDmsAgentId());
        }
        return map;
    }

    public Map<Long, Area> getAreaMap(){
        List<Area> areas = areaRepository.findAll();
        Map<Long, Area> map = new HashMap<>();
        for(Area area: areas){
            map.put(area.getId(), area);
        }
        return map;
    }
}
