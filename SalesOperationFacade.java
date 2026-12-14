package org.example.operation;

public class SalesOperationFacade {
    public void insertSalesRecord() {
        new SalesOperations.InsertSalesRecord().performOperation();
    }

    public void updateSalesRecord() {
        new SalesOperations.UpdateSalesRecord().performOperation();
    }

    public void deleteSalesRecordById() {
        new SalesOperations.DeleteSalesRecordById().performOperation();
    }

    public void deleteSalesRecordByRegion() {
        new SalesOperations.DeleteSalesRecordByRegion().performOperation();
    }

    public void deleteSalesRecordByCountry() {
        new SalesOperations.DeleteSalesRecordByCountry().performOperation();
    }

    public void generateRegionReport() {
        SalesOperation.getInstance().generateRegionReport();
    }

    public void generatePriorityReport() {
        SalesOperation.getInstance().generatePriorityReport();
    }

    public void generateSalesChannelReport() {
        SalesOperation.getInstance().generateSalesChannelReport();
    }

    public void generateItemTypeReport() {
        SalesOperation.getInstance().generateItemTypeReport();
    }

    public void generateCountryReport() {
        SalesOperation.getInstance().generateCountryReport();
    }

    public void generateTopCountriesReport() {
        SalesOperation.getInstance().generateTopCountriesReport();
    }
}
