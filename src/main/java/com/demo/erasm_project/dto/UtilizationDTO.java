package com.demo.erasm_project.dto;

public class UtilizationDTO {

    private int employeeId;
    private String employeeCode;
    private double allocatedPercentage;
    private double billablePercentage;
    private double benchPercentage;

    public UtilizationDTO() {
    }

    public UtilizationDTO(
            int employeeId,
            String employeeCode,
            double allocatedPercentage,
            double billablePercentage,
            double benchPercentage) {

        this.employeeId = employeeId;
        this.employeeCode = employeeCode;
        this.allocatedPercentage = allocatedPercentage;
        this.billablePercentage = billablePercentage;
        this.benchPercentage = benchPercentage;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public double getAllocatedPercentage() {
        return allocatedPercentage;
    }

    public void setAllocatedPercentage(double allocatedPercentage) {
        this.allocatedPercentage = allocatedPercentage;
    }

    public double getBillablePercentage() {
        return billablePercentage;
    }

    public void setBillablePercentage(double billablePercentage) {
        this.billablePercentage = billablePercentage;
    }

    public double getBenchPercentage() {
        return benchPercentage;
    }

    public void setBenchPercentage(double benchPercentage) {
        this.benchPercentage = benchPercentage;
    }
}