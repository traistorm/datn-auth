package vnpt.tech.umgr.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import vnpt.tech.entities.dto.auth.RestrictionDTO;
import vnpt.tech.entities.jpa.core.IdEntity;
import vnpt.tech.masterdata.models.Area;
import vnpt.tech.masterdata.models.Department;
import vnpt.tech.masterdata.models.Position;

import javax.persistence.*;
import javax.validation.constraints.Size;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Created by quocvi3t on 11/13/17.
 */
@Entity
@Table(name = "base_users")
public class User extends IdEntity {
    private static final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private String firstName;
    private String lastName;
    private Long activated; //timestamp activated
    @JsonIgnore
    private String activationToken;
    @JsonIgnore
    private Long activationTokenCreated; //timestamp
    @JsonIgnore
    private String forgotPasswordToken;
    @JsonIgnore
    private Long forgotPasswordTokenCreated; //timestamp
    private String langKey;

    @Size(min = 4, max = 255)
    @Column(length = 255, unique = true)
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @Transient
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String confirmPassword;

    @Transient
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String newPassword;

    @Transient
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String adminChangePassword;
    @Transient
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private List<RestrictionDTO> restriction;

    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_WRITE)
    private Set<Long> contractIds = new HashSet<>();

    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_WRITE)
    private Set<Long> deviceModelIds = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "base_user_role",
            joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id")
    )
    private Set<Role> roles;

    @ManyToMany
    @JoinTable(
            name = "base_user_area",
            joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "area_id", referencedColumnName = "id")
    )
    private Set<Area> areas;

    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_WRITE)
    Set<Long> qcContractIds = new HashSet<>();

    @JsonManagedReference
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "user")
    private Set<FireBaseToken> fireBaseTokens = new HashSet<>();


    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_WRITE)
    private Set<Department> departments;

    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_WRITE)
    private Set<Position> positions;


    @Transient
    @JsonProperty
    private Set<String> authorities;
    private String fullName;

    private String address;
    private String phone;
    private String note;

    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_WRITE)
    private String manager;

    public String getManager() {
        return manager;
    }

    public void setManager(String manager) {
        this.manager = manager;
    }

    @Lob
    private String userAvatar;

    //@Transient
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String jwtToken;

    @Transient
    @JsonProperty
    private Set<String> modules = new HashSet<>();

    public User(Long id, String fullName, String email) {
        this.email = email;
        this.fullName = fullName;
        setId(id);
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Long getActivated() {
        return activated;
    }

    public void setActivated(Long activated) {
        this.activated = activated;
    }

    public String getActivationToken() {
        return activationToken;
    }

    public void setActivationToken(String activationToken) {
        this.activationToken = activationToken;
    }

    public Long getActivationTokenCreated() {
        return activationTokenCreated;
    }

    public void setActivationTokenCreated(Long activationTokenCreated) {
        this.activationTokenCreated = activationTokenCreated;
    }

    public String getForgotPasswordToken() {
        return forgotPasswordToken;
    }

    public void setForgotPasswordToken(String forgotPasswordToken) {
        this.forgotPasswordToken = forgotPasswordToken;
    }

    public Long getForgotPasswordTokenCreated() {
        return forgotPasswordTokenCreated;
    }

    public void setForgotPasswordTokenCreated(Long forgotPasswordTokenCreated) {
        this.forgotPasswordTokenCreated = forgotPasswordTokenCreated;
    }

    public String getLangKey() {
        return langKey;
    }

    public void setLangKey(String langKey) {
        this.langKey = langKey;
    }



    public void setAuthorities(Set<String> authorities) {
        this.authorities = authorities;
    }

    public Set<String> getAuthorities() {
        return authorities;
    }

    public User() {
        this.roles = new HashSet<Role>();
        this.authorities = new HashSet<>();
    }

    public User(Long id,String fullName){
        this.setId(id);
        this.setFullName(fullName);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @JsonIgnore
    public void setEncryptedPassword(String password) {
        this.password = passwordEncoder.encode(password);
    }


    public Boolean authenticate(String password) {
        return passwordEncoder.matches(password,this.password);
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    public String getFullName() {
        return this.fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }


    public Set<Area> getAreas() {
        return areas;
    }

    public void setAreas(Set<Area> areas) {
        this.areas = areas;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public static BCryptPasswordEncoder getPasswordEncoder() {
        return passwordEncoder;
    }

    public Set<String> getModules() {
        return modules;
    }

    public void setModules(Set<String> modules) {
        this.modules = modules;
    }

    public Set<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(Set<Department> departments) {
        this.departments = departments;
    }

    public Set<Long> getQcContractIds() {
        return qcContractIds;
    }

    public void setQcContractIds(Set<Long> qcContractIds) {
        this.qcContractIds = qcContractIds;
    }

    public Set<FireBaseToken> getFireBaseTokens() {
        return fireBaseTokens;
    }

    public void setFireBaseTokens(Set<FireBaseToken> fireBaseTokens) {
        this.fireBaseTokens = fireBaseTokens;
    }

    public String getAdminChangePassword() {
        return adminChangePassword;
    }

    public void setAdminChangePassword(String adminChangePassword) {
        this.adminChangePassword = adminChangePassword;
    }

    public List<RestrictionDTO> getRestriction() {
        return restriction;
    }

    public void setRestriction(List<RestrictionDTO> restriction) {
        this.restriction = restriction;
    }

    public Set<Long> getContractIds() {
        return contractIds;
    }

    public void setContractIds(Set<Long> contractIds) {
        this.contractIds = contractIds;
    }

    public Set<Long> getDeviceModelIds() {
        return deviceModelIds;
    }

    public void setDeviceModelIds(Set<Long> deviceModelIds) {
        this.deviceModelIds = deviceModelIds;
    }

    public Set<Position> getPositions() {
        return positions;
    }

    public void setPositions(Set<Position> positions) {
        this.positions = positions;
    }
}
