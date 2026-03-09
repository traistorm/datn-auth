package vnpt.tech.masterdata.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.experimental.FieldDefaults;
import vnpt.tech.entities.jpa.core.IdEntity;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "base_position")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Position extends IdEntity {
    String name;

    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Boolean allowDelete = true;
}
