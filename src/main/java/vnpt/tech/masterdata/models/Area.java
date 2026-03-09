package vnpt.tech.masterdata.models;

import vnpt.tech.entities.jpa.core.IdEntity;

import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * Created by hiepnd
 * Date: 09/08/2021
 * Time: 2:24 PM
 * Contact me via mail hiepnd@vnpt-technology.vn
 */
@Entity
@Table(name = "master_area")
public class Area extends IdEntity {
    private String code;
    private String name;
    private String dmsAreaName;
    private Long dmsAgentId;
    private String meshAreaName;
    private Long meshAreaId;

    public String getDmsAreaName() {
        return dmsAreaName;
    }

    public void setDmsAreaName(String dmsAreaName) {
        this.dmsAreaName = dmsAreaName;
    }

    public Long getDmsAgentId() {
        return dmsAgentId;
    }

    public void setDmsAgentId(Long dmsAgentId) {
        this.dmsAgentId = dmsAgentId;
    }

    public String getMeshAreaName() {
        return meshAreaName;
    }

    public void setMeshAreaName(String meshAreaName) {
        this.meshAreaName = meshAreaName;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getMeshAreaId() {
        return meshAreaId;
    }

    public void setMeshAreaId(Long meshAreaId) {
        this.meshAreaId = meshAreaId;
    }
}
