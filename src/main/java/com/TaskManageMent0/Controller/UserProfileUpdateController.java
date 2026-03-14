package com.TaskManageMent0.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.TaskManageMent0.DTO.UserProfileUpdateDTO;
import com.TaskManageMent0.Service.UserProfileUpdateService;

@RestController
@RequestMapping("/api/update_profile")
public class UserProfileUpdateController {
    
    @Autowired
    private UserProfileUpdateService userProfileUpdateService;
    
    @PutMapping("/updateProfile")
    public ResponseEntity<UserProfileUpdateDTO> updateProfile(@RequestBody UserProfileUpdateDTO userUpdate) {
        return ResponseEntity.ok(userProfileUpdateService.updateUserProfile(userUpdate));
    }

    @GetMapping("/allProfile")
    public ResponseEntity<List<UserProfileUpdateDTO>> getAllProfile() {
        return ResponseEntity.ok(userProfileUpdateService.getAllProfile());
    }
    
    @GetMapping("/{email}")
    public ResponseEntity<UserProfileUpdateDTO> getProfileByUserEmail(@PathVariable String email) {
        return ResponseEntity.ok(userProfileUpdateService.getProfileByUserEmail(email));
    }
}