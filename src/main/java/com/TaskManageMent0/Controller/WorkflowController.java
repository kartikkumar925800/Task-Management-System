package com.TaskManageMent0.Controller;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.TaskManageMent0.Entity.WorkFlow;
import com.TaskManageMent0.Entity.WorkFlowTransaction;
import com.TaskManageMent0.Enum.IssueStatus;
import com.TaskManageMent0.Enum.Role;
import com.TaskManageMent0.Service.WorkFlowService;

@RestController
@RequestMapping("/api/workflows")
public class WorkflowController {

    @Autowired
    private WorkFlowService workFlowService;

    @PostMapping("/create")
    public ResponseEntity<WorkFlow> create(@RequestBody WorkFlow wf) {
        return ResponseEntity.ok(workFlowService.createWorkFlow(wf));
    }
    
    @GetMapping("/all")
    public ResponseEntity<List<WorkFlow>> getAll() {
        return ResponseEntity.ok(workFlowService.getAllWorkFlowList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkFlow> getById(@PathVariable Long id) {
        return ResponseEntity.ok(workFlowService.workFlowGetById(id));
    }
    
    @PutMapping("/update/{id}")
    public ResponseEntity<WorkFlow> update(@PathVariable Long id, @RequestBody WorkFlow wf) {
        return ResponseEntity.ok(workFlowService.updateWorkFlow(id, wf));
    }
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        workFlowService.deleteWorkFlow(id);
        return ResponseEntity.ok("Deleted");
    }
    
    @GetMapping("/{id}/transaction")
    public ResponseEntity<List<WorkFlowTransaction>> allowed(@PathVariable Long id, @RequestParam IssueStatus fromStatus) {
        return ResponseEntity.ok(workFlowService.allowedTransactions(id, fromStatus));
    }
    
    @PostMapping("/{id}/valid-transaction")
    public ResponseEntity<Boolean> validTransactions(@PathVariable Long id,
                                                    @RequestParam IssueStatus fromStatus,
                                                    @RequestParam IssueStatus toStatus,
                                                    @RequestBody Set<Role> userRoles) {
        boolean allowed = workFlowService.isTransactionsAllowed(id, fromStatus, toStatus, userRoles);
        return ResponseEntity.ok(allowed);
    }
}