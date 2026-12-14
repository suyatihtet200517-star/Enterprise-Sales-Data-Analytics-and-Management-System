package org.example.report;

import org.example.model.SalesRecord;
import org.example.repository.SalesCSVHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RegionReport {
    public void generate() {
        try {
            ArrayList<SalesRecord> salesRecords = SalesCSVHandler.readCSV();
            Map<String, RegionStats> regionStatsMap = new HashMap<>();
            
            for (SalesRecord record : salesRecords) {
                String region = record.getRegion();
                regionStatsMap.putIfAbsent(region, new RegionStats());
                RegionStats stats = regionStatsMap.get(region);
                stats.totalRevenue += record.getTotalRevenue();
                stats.totalProfit += record.getTotalProfit();
                stats.totalUnitsSold += record.getUnitsSold();
            }
            
            List<Map.Entry<String, RegionStats>> sortedRegions = regionStatsMap.entrySet().stream()
                .sorted((e1, e2) -> Double.compare(e2.getValue().totalRevenue, e1.getValue().totalRevenue))
                .collect(Collectors.toList());
            
            System.out.println("\n=== Report 1: Total Revenue, Profit, and Units Sold by Region ===");
            System.out.printf("%-30s %-15s %-15s %-15s%n", "Region", "Total Revenue", "Total Profit", "Units Sold");
            System.out.println("----------------------------------------------------------------");
            for (Map.Entry<String, RegionStats> entry : sortedRegions) {
                System.out.printf("%-30s $%-14.2f $%-14.2f %-15.0f%n", 
                    entry.getKey(), entry.getValue().totalRevenue, 
                    entry.getValue().totalProfit, entry.getValue().totalUnitsSold);
            }
        } catch (Exception e) {
            System.out.println("Error generating region report: " + e.getMessage());
        }
    }

    private static class RegionStats {
        double totalRevenue = 0;
        double totalProfit = 0;
        double totalUnitsSold = 0;
    }
}
