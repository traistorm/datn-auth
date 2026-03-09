package vnpt.tech.umgr.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.util.StringUtils;
import vnpt.tech.constants.Constants;
import vnpt.tech.converters.SetConverter;
import vnpt.tech.entities.jpa.core.IdEntity;
import vnpt.tech.constants.UserConstant;

import javax.persistence.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Created by quocvi3t on 11/16/17.
 */
@Entity
@Table(name="base_roles")
public class Role extends IdEntity {

    private Long organizationId = UserConstant.ROOT_ORGANIZATION;
    private String name;
    private String displayName;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String description;
    private Boolean type = false;

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    @ManyToMany
    @JoinTable(
            name = "base_role_privilege",
            joinColumns = @JoinColumn(name="role_id",referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name="privilege_id",referencedColumnName = "id")
    )
    private Set<Privilege> privileges = new HashSet<>();


    @ManyToMany(mappedBy = "roles")
    @JsonIgnoreProperties({"email","active","firstName","lastName","created","createdBy","updated","updatedBy","roles","authorities"})
    private Set<User> users;


    Integer qcLevel;

    String qcCreateLevel;

    public Role() {

    }

    public Set<User> getUsers() {
        return users;
    }

    public void setUsers(Set<User> users) {
        this.users = users;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Set<Privilege> getPrivileges() {
        return privileges;
    }

    public void setPrivileges(Set<Privilege> privileges) {
        this.privileges = privileges;
    }

    public Boolean getType() {
        return type;
    }

    public void setType(Boolean type) {
        this.type = type;
    }

    public Long getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(Long organizationId) {
        this.organizationId = organizationId;
    }

    public Integer getQcLevel() {
        return qcLevel;
    }

    public void setQcLevel(Integer qcLevel) {
        this.qcLevel = qcLevel;
    }

    public String getQcCreateLevel() {
        return qcCreateLevel;
    }

    public void setQcCreateLevel(String qcCreateLevel) {
        this.qcCreateLevel = qcCreateLevel;
    }

    public List<Integer> getQcCreateLevels() {
        ObjectMapper mapper = new ObjectMapper();
        if (!StringUtils.isEmpty(this.qcCreateLevel)) {
            try {
                TypeReference<List<Integer>> typeRef = new TypeReference<List<Integer>>() {
                };
                return mapper.readValue(this.qcCreateLevel, typeRef);
            } catch (IOException var4) {}
        }
        return new ArrayList<>();
    }
}
