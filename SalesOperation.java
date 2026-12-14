package org.example.operation;

import org.example.model.SalesRecord;
import org.example.repository.SalesCSVHandler;
import org.example.validator.SalesInputValidator;

import java.util.*;
import java.util.stream.Collectors;

public class SalesOperation {
    private static SalesOperation instance;
    private static Scanner scanner = new Scanner(System.in);

    private SalesOperation() {}

    public static SalesOperation getInstance() {
        if (instance == null) {
            instance = new SalesOperation();
        }
        return instance;
    }

    public void menu() {
        SalesOperationFacade facade = new SalesOperationFacade();
        System.out.println("Welcome to Enterprise Sales Data Analytics and Management System");
        System.out.println("1. Insert sales record");
        System.out.println("2. Update sales record");
        System.out.println("3. Delete sales record");
        System.out.println("4. Report Sales record");
        System.out.println("5. Exit");
        
        try {
            System.out.print("Enter your choice: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (option) {
                case 1:
                    facade.insertSalesRecord();
                    break;
                case 2:
                    facade.updateSalesRecord();
                    break;
                case 3:
                    deleteMenu();
                    break;
                case 4:
                    reportMenu();
                    break;
                case 5:
                    exit();
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
            repeat();
        } catch (InputMismatchException ex) {
            System.out.println("Must be integer value, please rechoose the option");
            scanner.nextLine();
            menu();
        }
    }

    public void reportMenu() {
        SalesOperationFacade facade = new SalesOperationFacade();
        System.out.println("\n=== Reports ===");
        System.out.println("1. Report 1: Total revenue, profit, and units sold by region");
        System.out.println("2. Report 2: Revenue, profit contribution, and orders by priority");
        System.out.println("3. Report 3: Total profit by sales channel");
        System.out.println("4. Report 4: Total units sold by item type");
        System.out.println("5. Report 5: Sales records for specific country");
        System.out.println("6. Report 6: Top 10 countries by total revenue");
        System.out.println("7. Back to main menu");
        
        try {
            System.out.print("Enter your choice: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (option) {
                case 1:
                    facade.generateRegionReport();
                    break;
                case 2:
                    facade.generatePriorityReport();
                    break;
                case 3:
                    facade.generateSalesChannelReport();
                    break;
                case 4:
                    facade.generateItemTypeReport();
                    break;
                case 5:
                    facade.generateCountryReport();
                    break;
                case 6:
                    facade.generateTopCountriesReport();
                    break;
                case 7:
                    menu();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
            repeat();
        } catch (InputMismatchException ex) {
            System.out.println("Must be integer value, please rechoose the option");
            scanner.nextLine();
            reportMenu();
        }
    }

    public void deleteMenu() {
        SalesOperationFacade facade = new SalesOperationFacade();
        System.out.println("\n=== Delete Sales Record ===");
        System.out.println("1. Delete sales record by Order ID");
        System.out.println("2. Delete sales records by Region");
        System.out.println("3. Delete sales records by Country");
        System.out.println("4. Back to main menu");
        
        try {
            System.out.print("Enter your choice: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (option) {
                case 1:
                    facade.deleteSalesRecordById();
                    break;
                case 2:
                    facade.deleteSalesRecordByRegion();
                    break;
                case 3:
                    facade.deleteSalesRecordByCountry();
                    break;
                case 4:
                    menu();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
            repeat();
        } catch (InputMismatchException ex) {
            System.out.println("Must be integer value, please rechoose the option");
            scanner.nextLine();
            deleteMenu();
        }
    }

    private void repeat() {
        System.out.println("Do you want to continue? Y/N");
        char status = scanner.next().charAt(0);
        if (status == 'Y' || status == 'y') {
            scanner.nextLine(); // consume newline
            menu();
        } else {
            exit();
        }
    }

    private void exit() {
        System.out.println("Thank you for using Enterprise Sales Data Analytics and Management System");
        System.exit(0);
    }

    public void insertSalesRecord() {
        try {
            ArrayList<SalesRecord> salesRecords = SalesCSVHandler.readCSV();
            
            String region;
            while (true) {
                System.out.println("Enter Region: ");
                region = scanner.nextLine();
                if (SalesInputValidator.isValidRegion(region)) {
                    break;
                }
                System.out.println("Invalid region. Valid regions are: Asia, Europe, Africa, Sub-Saharan Africa, Middle East and North Africa, North America, Central America and the Caribbean, South America, Australia and Oceania");
            }
            
            String country;
            while (true) {
                System.out.println("Enter Country: ");
                country = scanner.nextLine();
                if (country.matches("[A-Za-z ]{2,50}")) {
                    break;
                }
                System.out.println("Country name must be letters only, at least 2 characters.");
            }
            
            String itemType;
            String[] validItemTypes = {
                "Personal Care", "Clothes", "Household", "Vegetables", "Cereal",
                "Baby Food", "Snacks", "Office Supplies", "Cosmetics", "Fruits",
                "Meat", "Beverages"
            };
            while (true) {
                System.out.println("Enter Item Type: ");
                itemType = scanner.nextLine();
                if (Arrays.asList(validItemTypes).contains(itemType)) {
                    break;
                }
                System.out.println("Invalid item type. Valid types are:");
                for (String type : validItemTypes) {
                    System.out.print(type + " | ");
                }
                System.out.println();
            }
            
            String salesChannel;
            while (true) {
                System.out.println("Enter Sales Channel (Online/Offline): ");
                salesChannel = scanner.nextLine();
                if (salesChannel.equalsIgnoreCase("Online") || salesChannel.equalsIgnoreCase("Offline")) {
                    break;
                }
                System.out.println("Sales channel must be either 'Online' or 'Offline'.");
            }
            
            String orderPriority;
            while (true) {
                System.out.println("Enter Order Priority (C/H/M/L): ");
                orderPriority = scanner.nextLine();
                if (orderPriority.matches("[CHMLchml]")) {
                    orderPriority = orderPriority.toUpperCase();
                    break;
                }
                System.out.println("Order priority must be C (Critical), H (High), M (Medium), or L (Low).");
            }
            
            String orderDate;
            while (true) {
                System.out.println("Enter Order Date (MM/DD/YYYY): ");
                orderDate = scanner.nextLine();
                if (orderDate.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    break;
                }
                System.out.println("Date must be in MM/DD/YYYY format.");
            }
            
            String orderId;
            while (true) {
                System.out.println("Enter Order ID: ");
                orderId = scanner.nextLine();
                if (orderId.matches("[1-9][0-9]*")) {
                    break;
                }
                System.out.println("Order ID must be a positive integer.");
            }
            
            String shipDate;
            while (true) {
                System.out.println("Enter Ship Date (MM/DD/YYYY): ");
                shipDate = scanner.nextLine();
                if (shipDate.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    break;
                }
                System.out.println("Date must be in MM/DD/YYYY format.");
            }
            
            double unitsSold;
            while (true) {
                System.out.println("Enter Units Sold: ");
                String unitsSoldInput = scanner.nextLine();
                if (unitsSoldInput.matches("[1-9][0-9]*")) {
                    unitsSold = Double.parseDouble(unitsSoldInput);
                    break;
                }
                System.out.println("Units sold must be a positive integer.");
            }
            
            double unitPrice;
            while (true) {
                System.out.println("Enter Unit Price: ");
                String unitPriceInput = scanner.nextLine();
                if (unitPriceInput.matches("[0-9]+\\.?[0-9]*")) {
                    unitPrice = Double.parseDouble(unitPriceInput);
                    break;
                }
                System.out.println("Unit price must be a positive number.");
            }
            
            double unitCost;
            while (true) {
                System.out.println("Enter Unit Cost: ");
                String unitCostInput = scanner.nextLine();
                if (unitCostInput.matches("[0-9]+\\.?[0-9]*")) {
                    unitCost = Double.parseDouble(unitCostInput);
                    break;
                }
                System.out.println("Unit cost must be a positive number.");
            }
            
            double totalRevenue = unitsSold * unitPrice;
            double totalCost = unitsSold * unitCost;
            double totalProfit = totalRevenue - totalCost;
            
            SalesRecord newRecord = new SalesRecord(
                region, country, itemType, salesChannel, orderPriority,
                orderDate, orderId, shipDate, unitsSold, unitPrice, unitCost,
                totalRevenue, totalCost, totalProfit
            );
            
            salesRecords.add(newRecord);
            SalesCSVHandler.writeCSV(salesRecords);
            System.out.println("Sales record inserted successfully!");
        } catch (Exception e) {
            System.out.println("Error inserting sales record: " + e.getMessage());
        }
    }

    public void updateSalesRecord() {
        try {
            ArrayList<SalesRecord> salesRecords = SalesCSVHandler.readCSV();
            
            System.out.print("Enter Order ID to update: ");
            String orderId = scanner.nextLine();
            
            SalesRecord recordToUpdate = null;
            for (SalesRecord record : salesRecords) {
                if (record.getOrderId().equals(orderId)) {
                    recordToUpdate = record;
                    break;
                }
            }
            
            if (recordToUpdate == null) {
                System.out.println("Sales record with Order ID " + orderId + " not found.");
                return;
            }
            
            System.out.println("Enter new Region (current: " + recordToUpdate.getRegion() + "): ");
            String region = scanner.nextLine();
            if (!region.isEmpty()) {
                while (!SalesInputValidator.isValidRegion(region)) {
                    System.out.println("Invalid region. Valid regions are: Asia, Europe, Africa, Sub-Saharan Africa, Middle East and North Africa, North America, Central America and the Caribbean, South America, Australia and Oceania");
                    System.out.println("Enter new Region (current: " + recordToUpdate.getRegion() + "): ");
                    region = scanner.nextLine();
                    if (region.isEmpty()) break;
                }
                if (!region.isEmpty()) recordToUpdate.setRegion(region);
            }
            
            System.out.println("Enter new Country (current: " + recordToUpdate.getCountry() + "): ");
            String country = scanner.nextLine();
            if (!country.isEmpty()) {
                while (!country.matches("[A-Za-z ]{2,50}")) {
                    System.out.println("Country name must be letters only, at least 2 characters.");
                    System.out.println("Enter new Country (current: " + recordToUpdate.getCountry() + "): ");
                    country = scanner.nextLine();
                    if (country.isEmpty()) break;
                }
                if (!country.isEmpty()) recordToUpdate.setCountry(country);
            }
            
            System.out.println("Enter new Item Type (current: " + recordToUpdate.getItemType() + "): ");
            String itemType = scanner.nextLine();
            if (!itemType.isEmpty()) {
                String[] validItemTypes = {
                    "Personal Care", "Clothes", "Household", "Vegetables", "Cereal",
                    "Baby Food", "Snacks", "Office Supplies", "Cosmetics", "Fruits",
                    "Meat", "Beverages"
                };
                while (!Arrays.asList(validItemTypes).contains(itemType)) {
                    System.out.println("Invalid item type. Valid types are:");
                    for (String type : validItemTypes) {
                        System.out.print(type + " | ");
                    }
                    System.out.println();
                    System.out.println("Enter new Item Type (current: " + recordToUpdate.getItemType() + "): ");
                    itemType = scanner.nextLine();
                    if (itemType.isEmpty()) break;
                }
                if (!itemType.isEmpty()) recordToUpdate.setItemType(itemType);
            }
            
            System.out.println("Enter new Sales Channel (current: " + recordToUpdate.getSalesChannel() + "): ");
            String salesChannel = scanner.nextLine();
            if (!salesChannel.isEmpty()) {
                while (!salesChannel.equalsIgnoreCase("Online") && !salesChannel.equalsIgnoreCase("Offline")) {
                    System.out.println("Sales channel must be either 'Online' or 'Offline'.");
                    System.out.println("Enter new Sales Channel (current: " + recordToUpdate.getSalesChannel() + "): ");
                    salesChannel = scanner.nextLine();
                    if (salesChannel.isEmpty()) break;
                }
                if (!salesChannel.isEmpty()) recordToUpdate.setSalesChannel(salesChannel);
            }
            
            System.out.println("Enter new Order Priority (current: " + recordToUpdate.getOrderPriority() + "): ");
            String orderPriority = scanner.nextLine();
            if (!orderPriority.isEmpty()) {
                while (!orderPriority.matches("[CHMLchml]")) {
                    System.out.println("Order priority must be C (Critical), H (High), M (Medium), or L (Low).");
                    System.out.println("Enter new Order Priority (current: " + recordToUpdate.getOrderPriority() + "): ");
                    orderPriority = scanner.nextLine();
                    if (orderPriority.isEmpty()) break;
                }
                if (!orderPriority.isEmpty()) recordToUpdate.setOrderPriority(orderPriority.toUpperCase());
            }
            
            System.out.println("Enter new Order Date (current: " + recordToUpdate.getOrderDate() + "): ");
            String orderDate = scanner.nextLine();
            if (!orderDate.isEmpty()) {
                while (!orderDate.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    System.out.println("Date must be in MM/DD/YYYY format.");
                    System.out.println("Enter new Order Date (current: " + recordToUpdate.getOrderDate() + "): ");
                    orderDate = scanner.nextLine();
                    if (orderDate.isEmpty()) break;
                }
                if (!orderDate.isEmpty()) recordToUpdate.setOrderDate(orderDate);
            }
            
            System.out.println("Enter new Ship Date (current: " + recordToUpdate.getShipDate() + "): ");
            String shipDate = scanner.nextLine();
            if (!shipDate.isEmpty()) {
                while (!shipDate.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    System.out.println("Date must be in MM/DD/YYYY format.");
                    System.out.println("Enter new Ship Date (current: " + recordToUpdate.getShipDate() + "): ");
                    shipDate = scanner.nextLine();
                    if (shipDate.isEmpty()) break;
                }
                if (!shipDate.isEmpty()) recordToUpdate.setShipDate(shipDate);
            }
            
            System.out.println("Enter new Units Sold (current: " + recordToUpdate.getUnitsSold() + "): ");
            String unitsSoldInput = scanner.nextLine();
            if (!unitsSoldInput.isEmpty()) {
                while (!unitsSoldInput.matches("[1-9][0-9]*")) {
                    System.out.println("Units sold must be a positive integer.");
                    System.out.println("Enter new Units Sold (current: " + recordToUpdate.getUnitsSold() + "): ");
                    unitsSoldInput = scanner.nextLine();
                    if (unitsSoldInput.isEmpty()) break;
                }
                if (!unitsSoldInput.isEmpty()) recordToUpdate.setUnitsSold(Double.parseDouble(unitsSoldInput));
            }
            
            System.out.println("Enter new Unit Price (current: " + recordToUpdate.getUnitPrice() + "): ");
            String unitPriceInput = scanner.nextLine();
            if (!unitPriceInput.isEmpty()) {
                while (!unitPriceInput.matches("[0-9]+\\.?[0-9]*")) {
                    System.out.println("Unit price must be a positive number.");
                    System.out.println("Enter new Unit Price (current: " + recordToUpdate.getUnitPrice() + "): ");
                    unitPriceInput = scanner.nextLine();
                    if (unitPriceInput.isEmpty()) break;
                }
                if (!unitPriceInput.isEmpty()) recordToUpdate.setUnitPrice(Double.parseDouble(unitPriceInput));
            }
            
            System.out.println("Enter new Unit Cost (current: " + recordToUpdate.getUnitCost() + "): ");
            String unitCostInput = scanner.nextLine();
            if (!unitCostInput.isEmpty()) {
                while (!unitCostInput.matches("[0-9]+\\.?[0-9]*")) {
                    System.out.println("Unit cost must be a positive number.");
                    System.out.println("Enter new Unit Cost (current: " + recordToUpdate.getUnitCost() + "): ");
                    unitCostInput = scanner.nextLine();
                    if (unitCostInput.isEmpty()) break;
                }
                if (!unitCostInput.isEmpty()) recordToUpdate.setUnitCost(Double.parseDouble(unitCostInput));
            }
            
            // Recalculate totals
            double unitsSold = recordToUpdate.getUnitsSold();
            double unitPrice = recordToUpdate.getUnitPrice();
            double unitCost = recordToUpdate.getUnitCost();
            double totalRevenue = unitsSold * unitPrice;
            double totalCost = unitsSold * unitCost;
            double totalProfit = totalRevenue - totalCost;
            
            recordToUpdate.setTotalRevenue(totalRevenue);
            recordToUpdate.setTotalCost(totalCost);
            recordToUpdate.setTotalProfit(totalProfit);
            
            SalesCSVHandler.writeCSV(salesRecords);
            System.out.println("Sales record updated successfully!");
        } catch (Exception e) {
            System.out.println("Error updating sales record: " + e.getMessage());
        }
    }

    public void deleteSalesRecordById() {
        try {
            ArrayList<SalesRecord> salesRecords = SalesCSVHandler.readCSV();
            
            System.out.print("Enter Order ID to delete: ");
            String orderId = scanner.nextLine();
            
            boolean removed = salesRecords.removeIf(record -> record.getOrderId().equals(orderId));
            
            if (removed) {
                SalesCSVHandler.writeCSV(salesRecords);
                System.out.println("Sales record deleted successfully!");
            } else {
                System.out.println("Sales record with Order ID " + orderId + " not found.");
            }
        } catch (Exception e) {
            System.out.println("Error deleting sales record: " + e.getMessage());
        }
    }

    public void deleteSalesRecordByRegion() {
        try {
            ArrayList<SalesRecord> salesRecords = SalesCSVHandler.readCSV();
            
            System.out.print("Enter Region to delete all records: ");
            String region = scanner.nextLine();
            
            int initialSize = salesRecords.size();
            salesRecords.removeIf(record -> record.getRegion().equalsIgnoreCase(region));
            
            if (salesRecords.size() < initialSize) {
                SalesCSVHandler.writeCSV(salesRecords);
                System.out.println((initialSize - salesRecords.size()) + " sales records deleted successfully!");
            } else {
                System.out.println("No sales records found for region: " + region);
            }
        } catch (Exception e) {
            System.out.println("Error deleting sales records: " + e.getMessage());
        }
    }

    public void deleteSalesRecordByCountry() {
        try {
            ArrayList<SalesRecord> salesRecords = SalesCSVHandler.readCSV();
            
            System.out.print("Enter Country to delete all records: ");
            String country = scanner.nextLine();
            
            int initialSize = salesRecords.size();
            salesRecords.removeIf(record -> record.getCountry().equalsIgnoreCase(country));
            
            if (salesRecords.size() < initialSize) {
                SalesCSVHandler.writeCSV(salesRecords);
                System.out.println((initialSize - salesRecords.size()) + " sales records deleted successfully!");
            } else {
                System.out.println("No sales records found for country: " + country);
            }
        } catch (Exception e) {
            System.out.println("Error deleting sales records: " + e.getMessage());
        }
    }

    public void generateRegionReport() {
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

    public void generatePriorityReport() {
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

    public void generateSalesChannelReport() {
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

    public void generateItemTypeReport() {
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

    public void generateCountryReport() {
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

    public void generateTopCountriesReport() {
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

    private static class RegionStats {
        double totalRevenue = 0;
        double totalProfit = 0;
        double totalUnitsSold = 0;
    }

    private static class PriorityStats {
        double totalRevenue = 0;
        double totalProfit = 0;
        int orderCount = 0;
    }
}
