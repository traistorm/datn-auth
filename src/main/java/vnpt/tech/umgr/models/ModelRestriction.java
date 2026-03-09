package vnpt.tech.umgr.models;

import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name = "base_model_restriction")
@Data
public class ModelRestriction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private String fieldName;
    private Long fieldValue;
    private String ukey;

    public ModelRestriction() {

    }

    public ModelRestriction( Long userId, String field, Long fieldValue) {
        this.userId = userId;
        this.fieldName = field;
        this.fieldValue = fieldValue;
        this.ukey = this.userId + this.fieldName + this.fieldValue;
    }
}
