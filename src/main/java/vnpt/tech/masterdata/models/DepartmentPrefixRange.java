package vnpt.tech.masterdata.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.experimental.FieldDefaults;
import vnpt.tech.entities.jpa.core.IdEntity;
import vnpt.tech.masterdata.converter.BigDecimalSetJsonConverter;

import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "base_department_prefix_range")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentPrefixRange extends IdEntity {
    BigDecimal documentPrefixStart;
    BigDecimal documentPrefixEnd;
    Long priority;
    Long departmentId;

    @Convert(converter = BigDecimalSetJsonConverter.class)
    Set<BigDecimal> documentPrefixUsed = new HashSet<>();

    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    String departmentName;

    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    BigDecimal totalDocumentPrefix;

    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    BigDecimal totalDocumentPrefixUsed;

    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    BigDecimal totalDocumentPrefixUnUsed;

    public DepartmentPrefixRange(BigDecimal documentPrefixStart, BigDecimal documentPrefixEnd, Long priority, Long departmentId, Set<BigDecimal> documentPrefixUsed, String departmentName) {
        this.documentPrefixStart = documentPrefixStart;
        this.documentPrefixEnd = documentPrefixEnd;
        this.priority = priority;
        this.departmentId = departmentId;
        this.documentPrefixUsed = documentPrefixUsed;
        this.departmentName = departmentName;
    }

    public DepartmentPrefixRange(Long departmentId, String departmentName, BigDecimal totalDocumentPrefix, BigDecimal totalDocumentPrefixUsed, BigDecimal totalDocumentPrefixUnUsed) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.totalDocumentPrefix = totalDocumentPrefix;
        this.totalDocumentPrefixUsed = totalDocumentPrefixUsed;
        this.totalDocumentPrefixUnUsed = totalDocumentPrefixUnUsed;
        this.documentPrefixUsed = null;
    }
}
