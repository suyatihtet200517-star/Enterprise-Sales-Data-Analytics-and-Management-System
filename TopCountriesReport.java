package org.example.report;

import org.example.model.SalesRecord;
import org.example.repository.SalesCSVHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TopCountriesReport {
    public void generate() {
        try {
            ArrayList<SalesRecord> salesRecords = SalesCSVHandler.readCSV();
            Map<String, Double> countryRevenueMap = new HashMap<>();
            
            for (SalesRecord record : salesRecords) {
                String country = record.getCountry();
                countryRevenueMap.put(country, countryRevenueMap.getOrDefault(country, 0.0) + record.getTotalRevenue());
            }
            
            List<Map.Entry<String, Double>> sortedCountries = countryRevenueMap.entrySet().stream()
                .sorted((e1, e2) -> Double.compare(e2.getValue(), e1.getValue()))
                .limit(10)
                .collect(Collectors.toList());
            
            System.out.println("\n=== Report 6: Top 10 Countries by Total Revenue ===");
            System.out.printf("%-5s %-30s %-15s%n", "Rank", "Country", "Total Revenue");
            System.out.println("-----------------------------------------------");
            int rank = 1;
            for (Map.Entry<String, Double> entry : sortedCountries) {
                System.out.printf("%-5d %-30s $%-14.2f%n", rank++, entry.getKey(), entry.getValue());
            }
        } catch (Exception e) {
            System.out.println("Error generating top countries report: " + e.getMessage());
        }
    }
}
