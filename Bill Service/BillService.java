package com.utility.service;

import com.utility.model.Appliance;
import java.util.List;

public class BillService {

    public double calculateTotalKWh(List<Appliance> appliances) {
        double total = 0.0;
        for (Appliance a : appliances) {
            total += a.getMonthlyKWh();
        }
        return total;
    }

    public double calculateBill(double totalKWh, double rate) {
        return totalKWh * rate;
    }
}
