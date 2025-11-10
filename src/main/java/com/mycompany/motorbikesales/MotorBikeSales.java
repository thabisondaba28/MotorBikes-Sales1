/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.motorbikesales;

/**
 *
 * @author lab_services_student
 */
public class MotorBikeSales {
    public static void main(String[] args) {
        // Q2.1: Single array for manufacturer names
        String[] manufacturers = {"Triumph", "Honda", "Suzuki", "Yamaha", "Ducati"};

        // Q2.1: 2D array for quarterly sales (3 quarters × 5 manufacturers)
        int[][] sales = {
            {500, 100, 500},   // Triumph
            {70, 80, 200},     // Honda
            {100, 100, 200},   // Suzuki
            {100, 70, 50},     // Yamaha
            {300, 100, 500}    // Ducati
        };

        System.out.println("MOTORBIKE MANUFACTURER SALES REPORT");
        System.out.println("--------------------------------------------------------------");
        System.out.printf("%-10s %-10s %-10s %-10s %-10s %-10s%n",
                "Brand", "Q1", "Q2", "Q3", "Total", "Status");
        System.out.println("--------------------------------------------------------------");

        // Q2.2, Q2.3, Q2.4: Calculate totals and determine status
        for (int i = 0; i < manufacturers.length; i++) {
            int total = 0;

            // Calculate total for each manufacturer
            for (int j = 0; j < sales[i].length; j++) {
                total += sales[i][j];
            }

            // Determine manufacturer status
            String status = (total >= 300) ? "Gold" : "Silver";

            // Display each manufacturer’s data
            System.out.printf("%-10s %-10d %-10d %-10d %-10d %-10s%n",
                    manufacturers[i], sales[i][0], sales[i][1], sales[i][2], total, status);
        }

        System.out.println("--------------------------------------------------------------");
    }
}

