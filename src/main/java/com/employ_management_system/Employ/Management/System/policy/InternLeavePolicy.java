package com.employ_management_system.Employ.Management.System.policy;

public class InternLeavePolicy implements LeavePolicy {

    private static final int ANNUAL_LEAVES = 12;
    private static final boolean CAN_CARRY_FORWARD = false;
    private static final int MAX_CARRY_FORWARD = 0;

    @Override
    public int getAnnualLeaves() {
        return ANNUAL_LEAVES;
    }

    @Override
    public boolean canCarryForward() {
        return CAN_CARRY_FORWARD;
    }

    @Override
    public int getMaxCarryForward() {
        return MAX_CARRY_FORWARD;
    }
}
