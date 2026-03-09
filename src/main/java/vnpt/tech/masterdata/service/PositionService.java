package vnpt.tech.masterdata.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vnpt.tech.core.CrudService;
import vnpt.tech.exceptions.BadRequestAlertException;
import vnpt.tech.masterdata.models.Position;
import vnpt.tech.masterdata.repositories.PositionRepository;
import vnpt.tech.masterdata.repositories.UserPositionRepository;

import java.util.Set;


@Service
public class PositionService extends CrudService<Position, Long> {
    private final PositionRepository positionRepository;


    private final UserPositionRepository userPositionRepository;

    public PositionService(PositionRepository positionRepository, UserPositionRepository userPositionRepository) {
        this.userPositionRepository = userPositionRepository;
        this.repository = this.positionRepository = positionRepository;
    }

    @Override
    protected void beforeCreate(Position entity) {
        super.beforeCreate(entity);
        if (positionRepository.existsByName(entity.getName())) {
            throw new BadRequestAlertException("nameExisted", "Position", "nameExisted");
        }
    }

    @Override
    protected void beforeUpdate(Position entity) {
        super.beforeUpdate(entity);
        if (positionRepository.existsByNameAndIdNot(entity.getName(), entity.getId())) {
            throw new BadRequestAlertException("nameExisted", "Position", "nameExisted");
        }
    }

    @Override
    protected void afterCreate(Position entity) {
        super.afterCreate(entity);
    }

    @Override
    protected void afterUpdate(Position old, Position updated) {
        super.afterUpdate(old, updated);
    }

    @Override
    protected void afterDelete(Position entity) {
        super.afterDelete(entity);
    }

    @Override
    public Page<Position> search(String query, Pageable pageable) {
        Page<Position> result = super.search(query, pageable);
        for (Position position : result.getContent()) {
            if (userPositionRepository.existsByPositionId(position.getId())) {
                position.setAllowDelete(false);
            }
        }
        return result;
    }

    public Set<Position> findAllByUserId(Long userId) {
        return positionRepository.getAllByUserId(userId);
    }

}