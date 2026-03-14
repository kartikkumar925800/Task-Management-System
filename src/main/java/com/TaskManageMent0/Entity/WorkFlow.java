package com.TaskManageMent0.Entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;
import lombok.*;

@Entity
@Table(name="work_flows")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkFlow {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique=true,nullable=false)
    private String workFlowName;
    
    @Column(length=1000)
    private String description;
    
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @OneToMany(mappedBy="workFlow", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WorkFlowTransaction> transactions = new ArrayList<>();
}