package vnpt.tech.umgr.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import vnpt.tech.masterdata.models.Department;
import vnpt.tech.masterdata.models.Position;

import javax.persistence.Transient;
import java.util.Set;

public class UserDTO {
    private Long id;
    private String fullName;
    private String email;

    private Set<Department> departments;

    private Set<Position> positions;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(Set<Department> departments) {
        this.departments = departments;
    }

    public Set<Position> getPositions() {
        return positions;
    }

    public void setPositions(Set<Position> positions) {
        this.positions = positions;
    }
}
