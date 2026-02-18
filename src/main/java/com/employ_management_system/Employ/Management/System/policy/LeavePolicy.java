package com.employ_management_system.Employ.Management.System.policy;

public interface LeavePolicy {
    int getAnnualLeaves();
    boolean canCarryForward();
    int getMaxCarryForward();
}
