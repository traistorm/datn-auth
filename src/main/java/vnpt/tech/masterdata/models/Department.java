package vnpt.tech.masterdata.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.util.CollectionUtils;
import vnpt.tech.entities.jpa.core.IdEntity;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "base_department")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Department extends IdEntity {
    String code;

    String value;

    String name;

    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    Boolean allowDelete = true;


    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    List<DepartmentPrefixRange> prefixRanges = new ArrayList<>();


    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    Set<BigDecimal> allDocumentPrefixUsed = new HashSet<>();

    public void setAllDocumentPrefixUsed() {
        this.allDocumentPrefixUsed = (prefixRanges == null || CollectionUtils.isEmpty(prefixRanges)) ? new HashSet<>() :
                prefixRanges.stream()
                        .filter(r -> r.getDocumentPrefixUsed() != null)
                        .flatMap(r -> r.getDocumentPrefixUsed().stream())
                        .collect(Collectors.toSet());
    }
}
