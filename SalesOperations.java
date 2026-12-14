package org.example.operation;

public class SalesOperations extends SalesOperationTemplate {
    private String operationType;

    public SalesOperations(String operationType) {
        this.operationType = operationType;
    }

    @Override
    protected void executeOperation() {
        switch (operationType) {
            case "INSERT":
                SalesOperation.getInstance().insertSalesRecord();
                break;
            case "UPDATE":
                SalesOperation.getInstance().updateSalesRecord();
                break;
            case "DELETE_BY_ID":
                SalesOperation.getInstance().deleteSalesRecordById();
                break;
            case "DELETE_BY_REGION":
                SalesOperation.getInstance().deleteSalesRecordByRegion();
                break;
            case "DELETE_BY_COUNTRY":
                SalesOperation.getInstance().deleteSalesRecordByCountry();
                break;
            default:
                System.out.println("Unknown operation type: " + operationType);
        }
    }

    public static class InsertSalesRecord extends SalesOperationTemplate {
        @Override
        protected void executeOperation() {
            SalesOperation.getInstance().insertSalesRecord();
        }
    }

    public static class UpdateSalesRecord extends SalesOperationTemplate {
        @Override
        protected void executeOperation() {
            SalesOperation.getInstance().updateSalesRecord();
        }
    }

    public static class DeleteSalesRecordById extends SalesOperationTemplate {
        @Override
        protected void executeOperation() {
            SalesOperation.getInstance().deleteSalesRecordById();
        }
    }

    public static class DeleteSalesRecordByRegion extends SalesOperationTemplate {
        @Override
        protected void executeOperation() {
            SalesOperation.getInstance().deleteSalesRecordByRegion();
        }
    }

    public static class DeleteSalesRecordByCountry extends SalesOperationTemplate {
        @Override
        protected void executeOperation() {
            SalesOperation.getInstance().deleteSalesRecordByCountry();
        }
    }
}
