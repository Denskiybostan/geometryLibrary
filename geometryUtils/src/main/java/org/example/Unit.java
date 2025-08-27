package org.example;

public enum Unit {
    MILLIMETER(0.001),
    CENTIMETER(0.01),
    METER(1);
    private final double toMeterFactor;

    Unit(double toMeterFactor) {
        this.toMeterFactor = toMeterFactor;
    }

    public double getToMeterFactor() {
        return toMeterFactor;
    }}
