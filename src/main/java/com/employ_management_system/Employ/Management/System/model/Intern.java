package com.employ_management_system.Employ.Management.System.model;

import com.employ_management_system.Employ.Management.System.policy.InternLeavePolicy;
import com.employ_management_system.Employ.Management.System.policy.LeavePolicy;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Intern extends Employee {

    public final String university;
    public final int internshipDurartionMonth;

    public Intern(String name,Long id,Long baseSalary,String university,int internshipDurartionMonth)
    {
        super(id,name,baseSalary,new InternLeavePolicy());
        this.university=university;
        this.internshipDurartionMonth=internshipDurartionMonth;
    }
    public Intern(String name,Long id,Long baseSalary,String university,int internshipDurartionMonth,LeavePolicy leavePolicy)
    {
        super(id,name,baseSalary,leavePolicy);
        this.internshipDurartionMonth=internshipDurartionMonth;
        this.university=university;
    }

    @Override
    public double calculateBonus() {
        return 0;
    }
}
