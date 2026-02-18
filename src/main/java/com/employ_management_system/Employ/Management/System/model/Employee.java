package com.employ_management_system.Employ.Management.System.model;

import com.employ_management_system.Employ.Management.System.policy.LeavePolicy;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@EqualsAndHashCode(of = "id")
@ToString(exclude = "leavePolicy")
public abstract class Employee {

    private final Long id;
    private final String name;
    private final Long baseSalary;
    private final LeavePolicy leavePolicy;

    public Employee(Long id, String name, Long baseSalary, LeavePolicy leavePolicy) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
        this.leavePolicy = leavePolicy;
    }

    public abstract double calculateBonus();

    public final double calculateTotalCompensation() {
        return baseSalary + calculateBonus();
    }

    public int getRemainingLeaves() {
        return leavePolicy.getAnnualLeaves();
    }

    public boolean canCarryForwardLeaves() {
        return leavePolicy.canCarryForward();
    }

    public int getMaxCarryForwardLeaves() {
        return leavePolicy.getMaxCarryForward();
    }
}
