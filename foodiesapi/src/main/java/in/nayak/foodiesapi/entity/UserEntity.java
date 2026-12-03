package in.nayak.foodiesapi.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String name;
    private String email;
    private String password;

    @Builder.Default
    private String role = "Custemer";

    @Column(nullable = false)
    @Builder.Default
    private Boolean emailVerified = false;
}
