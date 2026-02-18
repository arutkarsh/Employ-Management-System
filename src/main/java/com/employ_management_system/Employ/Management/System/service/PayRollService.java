package com.employ_management_system.Employ.Management.System.service;

import com.employ_management_system.Employ.Management.System.model.Employee;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class PayRollService {

    public void printPaySlip(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        System.out.println("========== PAYSLIP ==========");
        System.out.println("ID: " + employee.getId());
        System.out.println("Name: " + employee.getName());
        System.out.printf("Base Salary: Rs-%.2f%n", employee.getBaseSalary().doubleValue());
        System.out.printf("Bonus: Rs-%.2f%n", employee.calculateBonus());
        System.out.printf("Total: Rs-%.2f%n", employee.calculateTotalCompensation());
        System.out.println("Remaining Leaves: " + employee.getRemainingLeaves());
        System.out.println("Can Carry Forward: " + employee.canCarryForwardLeaves());
        System.out.println("Max Carry Forward: " + employee.getMaxCarryForwardLeaves());
        System.out.println("==============================");
    }

    public double calculateTotalPayroll(List<Employee> employees) {
          if(employees==null || employees.isEmpty())
          {
              return 0.0;
          }
          return employees.stream()
                  .mapToDouble(Employee::calculateTotalCompensation)
                  .sum();

    }
    public void printPayRoll(List<Employee> employees)
    {

        if(employees==null || employees.isEmpty()){
            System.out.println("No Employees found in the system");
            return;
        }
        //Sorting the employees using comparator in one line
        employees.sort(Comparator.comparingDouble(Employee::calculateBonus));
        System.out.println("=======PAYROLL REPORT========");
        System.out.println("Total Employees"+employees.size());
        System.out.printf("Total PayRoll Amount %.2f%n",calculateTotalPayroll(employees));
        System.out.println("=============================/n");

    }
}
