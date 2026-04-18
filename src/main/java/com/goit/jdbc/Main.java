package com.goit.jdbc;

public class Main {
    public static void main(String[] args) {
        DatabaseQueryService queryService = new DatabaseQueryService();
        System.out.println("Max Project Count Clients:");
        System.out.println(queryService.findMaxProjectsClient());

        System.out.println("Longest Projects:");
        System.out.println(queryService.findLongestProject());

        System.out.println("Max Salary Workers:");
        System.out.println(queryService.findMaxSalaryWorker());

        System.out.println("Youngest and Eldest Workers:");
        System.out.println(queryService.findYoungestEldestWorkers());

        System.out.println("Project Prices:");
        System.out.println(queryService.printProjectPrices());
    }
}
