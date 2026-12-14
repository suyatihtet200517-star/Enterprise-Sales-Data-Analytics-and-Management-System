package org.example.report;

import org.example.model.SalesRecord;
import org.example.repository.SalesCSVHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class SalesChannelReport {
    public void generate() {
        try {
            ArrayList<SalesRecord> salesRecords = SalesCSVHandler.readCSV();
            Map<String, Double> channelProfitMap = new HashMap<>();
            
            for (SalesRecord record : salesRecords) {
                String channel = record.getSalesChannel();
                channelProfitMap.put(channel, channelProfitMap.getOrDefault(channel, 0.0) + record.getTotalProfit());
            }
            
            System.out.println("\n=== Report 3: Total Profit by Sales Channel ===");
            System.out.printf("%-20s %-15s%n", "Sales Channel", "Total Profit");
            System.out.println("-----------------------------------");
            for (Map.Entry<String, Double> entry : channelProfitMap.entrySet()) {
                System.out.printf("%-20s $%-14.2f%n", entry.getKey(), entry.getValue());
            }
        } catch (Exception e) {
            System.out.println("Error generating sales channel report: " + e.getMessage());
        }
    }
}
