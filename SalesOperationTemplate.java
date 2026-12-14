package org.example.operation;

public abstract class SalesOperationTemplate {

    public final void performOperation() {
        beforeOperation();
        executeOperation();
        afterOperation();
    }

    protected abstract void executeOperation();

    protected void beforeOperation() {
        System.out.println("Starting operation...");
    }

    protected void afterOperation() {
        System.out.println("Operation completed.\n");
    }
}
