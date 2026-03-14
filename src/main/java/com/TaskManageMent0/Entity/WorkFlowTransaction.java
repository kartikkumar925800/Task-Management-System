package com.TaskManageMent0.Entity;

import java.util.HashSet;
import java.util.Set;
import javax.persistence.*;
import com.TaskManageMent0.Enum.IssueStatus;
import com.TaskManageMent0.Enum.Role;

@Entity
@Table(name="work_folw_transactions")
public class WorkFlowTransaction {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="workflow_id",nullable=false)
    private WorkFlow workFlow;

    @Column(nullable=false)
    private IssueStatus fromStatus;
    
    @Column(nullable=false)
    private IssueStatus toStatus;
    
    private String name;
    
    @ElementCollection
    private Set<Role> allowedRole = new HashSet<>();

    // Standard Getters and Setters
    public WorkFlow getWorkFlow() { return workFlow; }
    public void setWorkFlow(WorkFlow workFlow) { this.workFlow = workFlow; }
    public IssueStatus getFromStatus() { return fromStatus; }
    public void setFromStatus(IssueStatus fromStatus) { this.fromStatus = fromStatus; }
    public IssueStatus getToStatus() { return toStatus; }
    public void setToStatus(IssueStatus toStatus) { this.toStatus = toStatus; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Set<Role> getAllowedRole() { return allowedRole; }
    public void setAllowedRole(Set<Role> allowedRole) { this.allowedRole = allowedRole; }
}