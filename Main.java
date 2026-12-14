package org.example;

import org.example.operation.SalesOperation;

public class Main {
    public static void main(String[] args) {
        SalesOperation operation = SalesOperation.getInstance();
        operation.menu();
    }
}
