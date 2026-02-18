package com.employ_management_system.Employ.Management.System.model;

import lombok.Data;

@Data
public class ContractWorker implements Contract {

    private final double dailyWages;

    @Override
    public double getDailyWages() {
        return dailyWages;
    }
}
