package com.TaskManageMent0.DTO;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserProfileUpdateDTO {
    public String userName;
    public String userOfficialEmail;
    public String department;
    public String designation;
    public String organizationName;
    public boolean active;
}