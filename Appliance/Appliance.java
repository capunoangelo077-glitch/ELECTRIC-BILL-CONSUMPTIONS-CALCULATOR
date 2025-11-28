package com.utility.model;

public class Appliance {
    private String name;
    private double wattage;
    private double hours;

    public Appliance(String name, double wattage, double hours) {
        this.name = name;
        this.wattage = wattage;
        this.hours = hours;
    }

    public double getMonthlyKWh() {
        return (wattage * hours) / 1000.0;
    }

    public String getName() {
        return name;
    }

    public double getWattage() {
        return wattage;
    }

    public double getHours() {
        return hours;
    }
}
