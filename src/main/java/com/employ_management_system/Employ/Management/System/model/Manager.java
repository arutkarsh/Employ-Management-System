package com.employ_management_system.Employ.Management.System.model;

import com.employ_management_system.Employ.Management.System.policy.LeavePolicy;
import com.employ_management_system.Employ.Management.System.policy.PermanentLeavePolicy;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Manager extends Employee {

    private final int teamSize;

    public Manager(Long id, String name, Long baseSalary, int teamSize) {
        super(id, name, baseSalary, new PermanentLeavePolicy());
        this.teamSize = teamSize;
    }

    public Manager(Long id, String name, Long baseSalary, int teamSize, LeavePolicy leavePolicy) {
        super(id, name, baseSalary, leavePolicy);
        this.teamSize = teamSize;
    }

    @Override
    public double calculateBonus() {
        return (0.25 * getBaseSalary()) + (2000 * teamSize);
    }
}
