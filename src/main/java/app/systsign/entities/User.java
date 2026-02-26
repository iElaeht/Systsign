package app.systsign.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Users")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUser;

    @Column(nullable = false, unique = true, length = 36)
    private String uuidUser;

    @Column(nullable = false, unique = true, length = 40)
    private String username;

    @Column(length = 255)
    private String password;

    @Column(nullable = false, unique = true, length = 80)
    private String email;

    @Column(length = 80)
    private String backupEmail;

    @Column(length = 20)
    private String phoneNumber;

    private LocalDate birthDate;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('Male', 'Female', 'Other', 'Not Specified')")
    private Gender gender;

    // Ubicación y Auditoría
    @Column(nullable = false, length = 60)
    private String registrationIp;

    @Column(length = 60)
    private String lastIp;

    private LocalDateTime trustedIpDate;

    @Column(length = 100)
    private String country;

    @Column(length = 100)
    private String city;

    @Column(length = 100)
    private String district;

    // Configuración y Social
    @Enumerated(EnumType.STRING)
    private Role roles;

    private String socialId;
    private String authProvider;
    private String profilePicture;
    private String preferredTheme;
    private String languages;

    // Seguridad y Estado
    private Boolean twoFactorEnabled;
    private Boolean isDeleted;

    @Enumerated(EnumType.STRING)
    private State state;

    // Intentos y Bloqueos
    private Integer loginAttempts;
    private Integer tokenAttempts;
    private LocalDateTime tokenExpiration;
    private LocalDateTime penaltyTime;

    // Tokens y Fechas
    private String token;
    
    private LocalDateTime lastLogin;
    
    @Column(updatable = false)
    private LocalDateTime dateRegistration;

    // --- ENUMS INTERNOS ---
    public enum Gender { Male, Female, Other, @SerializedName("Not Specified") Not_Specified }
    public enum Role { User, Admin, Support, Moderator }
    public enum State { Active, Inactive, Suspicious, Ban, Restricted }

    // Método para ejecutarse antes de insertar
    @PrePersist
    protected void onCreate() {
        if (this.uuidUser == null) this.uuidUser = java.util.UUID.randomUUID().toString();
        if (this.dateRegistration == null) this.dateRegistration = LocalDateTime.now();
        if (this.isDeleted == null) this.isDeleted = false;
        if (this.loginAttempts == null) this.loginAttempts = 0;
        if (this.tokenAttempts == null) this.tokenAttempts = 0;
    }
}