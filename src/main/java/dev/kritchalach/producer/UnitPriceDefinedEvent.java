package dev.kritchalach.producer;

public class UnitPriceDefinedEvent {

    private String unitId;
    private String projectCode;
    private String projectName;
    private double pricePerUnit;
    private double areaSqm;

    public UnitPriceDefinedEvent() {}

    public UnitPriceDefinedEvent(String unitId, String projectCode, String projectName,
                                 double pricePerUnit, double areaSqm) {
        this.unitId = unitId;
        this.projectCode = projectCode;
        this.projectName = projectName;
        this.pricePerUnit = pricePerUnit;
        this.areaSqm = areaSqm;
    }

    public String getUnitId() { return unitId; }
    public String getProjectCode() { return projectCode; }
    public String getProjectName() { return projectName; }
    public double getPricePerUnit() { return pricePerUnit; }
    public double getAreaSqm() { return areaSqm; }
}