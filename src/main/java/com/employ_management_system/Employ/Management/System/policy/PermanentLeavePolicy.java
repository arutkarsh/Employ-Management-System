package com.employ_management_system.Employ.Management.System.policy;

public class PermanentLeavePolicy implements LeavePolicy {

    private static final int ANNUAL_LEAVES=24;
    private static final boolean CAN_CARRY_FORWARD=true;
    private static final int MAX_CARRY_FORWARD=10;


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
