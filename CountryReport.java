package org.example.report;

import org.example.model.SalesRecord;
import org.example.repository.SalesCSVHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class CountryReport {
    private static Scanner scanner = new Scanner(System.in);

    public void generate() {
        try {
            ArrayList<SalesRecord> salesRecords = SalesCSVHandler.readCSV();
            
            System.out.print("Enter Country to generate report: ");
            String country = scanner.nextLine();
            
            List<SalesRecord> countryRecords = salesRecords.stream()
                .filter(record -> record.getCountry().equalsIgnoreCase(country))
                .sorted((r1, r2) -> Double.compare(r2.getTotalRevenue(), r1.getTotalRevenue()))
                .collect(Collectors.toList());
            
            if (countryRecords.isEmpty()) {
                System.out.println("No sales records found for country: " + country);
                return;
            }
            
            System.out.println("\n=== Report 5: Sales Records for " + country + " ===");
            System.out.printf("%-12s %-15s %-20s %-15s %-15s %-15s%n", 
                "Order ID", "Order Date", "Item Type", "Revenue", "Profit", "Units Sold");
            System.out.println("--------------------------------------------------------------------------------");
            for (SalesRecord record : countryRecords) {
                System.out.printf("%-12s %-15s %-20s $%-14.2f $%-14.2f %-15.0f%n", 
                    record.getOrderId(), record.getOrderDate(), record.getItemType(),
                    record.getTotalRevenue(), record.getTotalProfit(), record.getUnitsSold());
            }
        } catch (Exception e) {
            System.out.println("Error generating country report: " + e.getMessage());
        }
    }
}
