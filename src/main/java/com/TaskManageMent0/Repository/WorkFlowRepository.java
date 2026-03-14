package com.TaskManageMent0.Repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.TaskManageMent0.Entity.WorkFlow;

@Repository
public interface WorkFlowRepository extends JpaRepository<WorkFlow,Long>{
    Optional<WorkFlow> fibdByWorkFlowName(String workFlowName);
}