package org.example.report;

import org.example.model.SalesRecord;
import org.example.repository.SalesCSVHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ItemTypeReport {
    public void generate() {
        try {
            ArrayList<SalesRecord> salesRecords = SalesCSVHandler.readCSV();
            Map<String, Double> itemTypeUnitsMap = new HashMap<>();
            
            for (SalesRecord record : salesRecords) {
                String itemType = record.getItemType();
                itemTypeUnitsMap.put(itemType, itemTypeUnitsMap.getOrDefault(itemType, 0.0) + record.getUnitsSold());
            }
            
            List<Map.Entry<String, Double>> sortedItemTypes = itemTypeUnitsMap.entrySet().stream()
                .sorted((e1, e2) -> Double.compare(e2.getValue(), e1.getValue()))
                .collect(Collectors.toList());
            
            System.out.println("\n=== Report 4: Total Units Sold by Item Type ===");
            System.out.printf("%-30s %-15s%n", "Item Type", "Units Sold");
            System.out.println("-----------------------------------------");
            for (Map.Entry<String, Double> entry : sortedItemTypes) {
                System.out.printf("%-30s %-15.0f%n", entry.getKey(), entry.getValue());
            }
        } catch (Exception e) {
            System.out.println("Error generating item type report: " + e.getMessage());
        }
    }
}
