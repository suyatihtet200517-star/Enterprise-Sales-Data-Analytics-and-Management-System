package org.example.report;

import org.example.model.SalesRecord;
import org.example.repository.SalesCSVHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class PriorityReport {
    public void generate() {
        try {
            ArrayList<SalesRecord> salesRecords = SalesCSVHandler.readCSV();
            Map<String, PriorityStats> priorityStatsMap = new HashMap<>();
            double totalProfit = 0;
            
            for (SalesRecord record : salesRecords) {
                String priority = record.getOrderPriority();
                priorityStatsMap.putIfAbsent(priority, new PriorityStats());
                PriorityStats stats = priorityStatsMap.get(priority);
                stats.totalRevenue += record.getTotalRevenue();
                stats.totalProfit += record.getTotalProfit();
                stats.orderCount++;
                
                totalProfit += record.getTotalProfit();
            }
            
            System.out.println("\n=== Report 2: Revenue, Profit Contribution, and Orders by Priority ===");
            System.out.printf("%-15s %-15s %-18s %-15s%n", "Priority", "Total Revenue", "Profit %", "Order Count");
            System.out.println("--------------------------------------------------------");
            for (Map.Entry<String, PriorityStats> entry : priorityStatsMap.entrySet()) {
                double profitPercent = totalProfit > 0 ? (entry.getValue().totalProfit / totalProfit) * 100 : 0;
                System.out.printf("%-15s $%-14.2f %-17.2f%% %-15d%n", 
                    entry.getKey(), entry.getValue().totalRevenue, profitPercent, entry.getValue().orderCount);
            }
        } catch (Exception e) {
            System.out.println("Error generating priority report: " + e.getMessage());
        }
    }

    private static class PriorityStats {
        double totalRevenue = 0;
        double totalProfit = 0;
        int orderCount = 0;
    }
}
