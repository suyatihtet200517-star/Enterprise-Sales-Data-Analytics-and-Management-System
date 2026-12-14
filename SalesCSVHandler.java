package org.example.repository;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import org.example.model.SalesRecord;

import java.io.*;
import java.util.ArrayList;

public class SalesCSVHandler {
    private static final String CSV_FILE_PATH = "D:\\Unit-20 APDP by Hsu Yati Htet\\Enterprise Sales Data Analytics and Management System\\Sales_Records Dataset.csv";

    public static ArrayList<SalesRecord> readCSV() throws IOException, CsvValidationException {
        return readCSV(CSV_FILE_PATH);
    }

    public static ArrayList<SalesRecord> readCSV(String filePath) throws IOException, CsvValidationException {
        ArrayList<SalesRecord> salesRecords = new ArrayList<>();
        FileReader fr = new FileReader(filePath);
        CSVReader csvReader = new CSVReader(fr);
        String[] str;

        // Skip header
        csvReader.readNext();

        while ((str = csvReader.readNext()) != null) {
            salesRecords.add(new SalesRecord(
                    str[0],                // Region
                    str[1],                // Country
                    str[2],                // Item Type
                    str[3],                // Sales Channel
                    str[4],                // Order Priority
                    str[5],                // Order Date
                    str[6],                // Order ID
                    str[7],                // Ship Date
                    parseDouble(str[8]),   // Units Sold
                    parseDouble(str[9]),   // Unit Price
                    parseDouble(str[10]),  // Unit Cost
                    parseDouble(str[11]),  // Total Revenue
                    parseDouble(str[12]),  // Total Cost
                    parseDouble(str[13])   // Total Profit
            ));
        }

        fr.close();
        csvReader.close();
        return salesRecords;
    }

    public static void writeCSV(ArrayList<SalesRecord> salesRecords) throws IOException {
        writeCSV(salesRecords, CSV_FILE_PATH);
    }

    public static void writeCSV(ArrayList<SalesRecord> salesRecords, String filePath) throws IOException {
        FileWriter fw = new FileWriter(filePath);
        PrintWriter pw = new PrintWriter(fw);

        // Write header
        pw.println("Region,Country,Item Type,Sales Channel,Order Priority,Order Date,Order ID,Ship Date,Units Sold,Unit Price,Unit Cost,Total Revenue,Total Cost,Total Profit");

        for (SalesRecord record : salesRecords) {
            pw.println(
                    record.getRegion() + "," +
                    record.getCountry() + "," +
                    record.getItemType() + "," +
                    record.getSalesChannel() + "," +
                    record.getOrderPriority() + "," +
                    record.getOrderDate() + "," +
                    record.getOrderId() + "," +
                    record.getShipDate() + "," +
                    record.getUnitsSold() + "," +
                    record.getUnitPrice() + "," +
                    record.getUnitCost() + "," +
                    record.getTotalRevenue() + "," +
                    record.getTotalCost() + "," +
                    record.getTotalProfit()
            );
        }

        pw.close();
        fw.close();
    }

    private static double parseDouble(String s) {
        if (s == null || s.trim().isEmpty()) {
            return 0.0;
        }
        return Double.parseDouble(s.trim());
    }
}
