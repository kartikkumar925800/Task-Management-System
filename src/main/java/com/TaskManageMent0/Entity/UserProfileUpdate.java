package com.TaskManageMent0.Entity;

import java.time.LocalDateTime;
import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="user_profile_update")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserProfileUpdate {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable=false)
    private String userName;
    
    @Column(unique=true,nullable=false)
    private String userOfficialEmail;
    
    private String department;
    private String designation;
    private String organozationName;
    
    private boolean active = true;
    private LocalDateTime createdAt = LocalDateTime.now();
}