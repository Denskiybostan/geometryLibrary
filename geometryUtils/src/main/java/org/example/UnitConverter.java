package org.example;

public class UnitConverter {
    private double value;
    private Unit unit;

    public UnitConverter(double value, Unit unit) {
        this.value = value;
        this.unit = unit;
    }
    public double convertTo(double value, Unit targetUnit) {
    double valueInMeters = value * unit.getToMeterFactor();
    return valueInMeters / targetUnit.getToMeterFactor();
    }
    public double getValue() {
        return value;
    }
    public Unit getUnit() {
        return unit;
    }
}
