package vnpt.tech.masterdata.models;

import lombok.*;
import lombok.experimental.FieldDefaults;

import javax.persistence.*;

@Entity
@Table(name = "base_user_contract")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserContract {

    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    Long id;

    Long userId;

    Long contractId;

    public UserContract(Long userId, Long contractId) {
        this.userId = userId;
        this.contractId = contractId;
    }
}
