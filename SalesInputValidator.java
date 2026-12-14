package org.example.validator;

import java.util.HashSet;
import java.util.Set;

public class SalesInputValidator {
    private static final Set<String> VALID_REGIONS = new HashSet<>();
    private static final Set<String> VALID_SALES_CHANNELS = new HashSet<>();
    private static final Set<String> VALID_ORDER_PRIORITIES = new HashSet<>();
    
    static {
        VALID_REGIONS.add("Asia");
        VALID_REGIONS.add("Europe");
        VALID_REGIONS.add("Africa");
        VALID_REGIONS.add("Sub-Saharan Africa");
        VALID_REGIONS.add("Middle East and North Africa");
        VALID_REGIONS.add("North America");
        VALID_REGIONS.add("Central America and the Caribbean");
        VALID_REGIONS.add("South America");
        VALID_REGIONS.add("Australia and Oceania");
        
        VALID_SALES_CHANNELS.add("Online");
        VALID_SALES_CHANNELS.add("Offline");

        VALID_ORDER_PRIORITIES.add("C");
        VALID_ORDER_PRIORITIES.add("H");
        VALID_ORDER_PRIORITIES.add("M");
        VALID_ORDER_PRIORITIES.add("L");
    }
    
    public static boolean isValidRegion(String region) {
        return region != null && !region.trim().isEmpty() && VALID_REGIONS.contains(region.trim());
    }
    
    public static boolean isValidSalesChannel(String salesChannel) {
        return salesChannel != null && !salesChannel.trim().isEmpty() && VALID_SALES_CHANNELS.contains(salesChannel.trim());
    }
    
    public static boolean isValidOrderPriority(String orderPriority) {
        return orderPriority != null && !orderPriority.trim().isEmpty() && VALID_ORDER_PRIORITIES.contains(orderPriority.trim());
    }
    
    public static boolean isValidDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            return false;
        }
        // Simple MM/DD/YYYY format validation
        String[] parts = date.split("/");
        if (parts.length != 3) {
            return false;
        }
        try {
            int month = Integer.parseInt(parts[0]);
            int day = Integer.parseInt(parts[1]);
            int year = Integer.parseInt(parts[2]);
            
            if (month < 1 || month > 12) {
                return false;
            }
            if (day < 1 || day > 31) {
                return false;
            }
            if (year < 1900 || year > 2100) {
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    public static boolean isValidOrderId(String orderId) {
        return orderId != null && !orderId.trim().isEmpty() && orderId.trim().matches("\\d+");
    }
    
    public static boolean isValidPositiveNumber(double value) {
        return value > 0;
    }
    
    public static boolean isValidNonNegativeNumber(double value) {
        return value >= 0;
    }
    
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
