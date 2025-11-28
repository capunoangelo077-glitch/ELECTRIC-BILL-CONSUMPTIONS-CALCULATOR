package com.utility.main;

import com.utility.model.Appliance;
import com.utility.service.BillService;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ElectricityBillCalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Appliance> appliances = new ArrayList<>();
        BillService billService = new BillService();

        System.out.println("----- Electricity Bill Calculator -----");

        while (true) {
            System.out.print("Enter appliance name (or 'done' to finish): ");
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("done")) {
                break;
            }

            System.out.print("Enter wattage (W) of " + name + ": ");
            double wattage = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter monthly usage hours for " + name + ": ");
            double hours = Double.parseDouble(scanner.nextLine());

            appliances.add(new Appliance(name, wattage, hours));
            System.out.println("Appliance added!\n");
        }

        double totalKWh = billService.calculateTotalKWh(appliances);
        System.out.printf("Total monthly consumption: %.2f kWh\n", totalKWh);

        System.out.print("Enter cost per kWh in your area: ");
        double rate = Double.parseDouble(scanner.nextLine());

        double totalBill = billService.calculateBill(totalKWh, rate);
        System.out.printf("Your estimated monthly electricity bill: %.2f\n", totalBill);

        scanner.close();
    }
}
