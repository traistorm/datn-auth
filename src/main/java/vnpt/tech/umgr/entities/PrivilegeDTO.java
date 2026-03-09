package vnpt.tech.umgr.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PrivilegeDTO {
    private List<String> privileges = new ArrayList<>();
    private String fullName;
}
