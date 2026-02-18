package com.employ_management_system.Employ.Management.System.model;

import com.employ_management_system.Employ.Management.System.policy.LeavePolicy;
import com.employ_management_system.Employ.Management.System.policy.PermanentLeavePolicy;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Developer extends Employee {

    private final int yearsOfExperience;

    public Developer(Long id, String name, Long baseSalary, int yearsOfExperience) {
        super(id, name, baseSalary, new PermanentLeavePolicy());
        this.yearsOfExperience = yearsOfExperience;
    }

    public Developer(Long id, String name, Long baseSalary, int yearsOfExperience, LeavePolicy leavePolicy) {
        super(id, name, baseSalary, leavePolicy);
        this.yearsOfExperience = yearsOfExperience;
    }

    @Override
    public double calculateBonus() {
        return (getBaseSalary() * 0.15) + (yearsOfExperience * 5000);
    }
}
