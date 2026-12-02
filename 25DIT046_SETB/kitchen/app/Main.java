package kitchen.app;

import kitchen.Model.*;

public class Main {

    public static void main(String[] args) {

        DaySales sales = new DaySales();   

        Counter[] counters = {
            new DineInCounter(
                new String[]{"Pizza", "Soup", "Sushi", "Pasta"}, sales
            ),

            new OnlineCounter(
                new String[]{"Soup", "Pasta", "Burger", "Pizza"}, sales 
            )
        };

        Thread[] threads = new Thread[2];

        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (int i = 0; i < threads.length; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("\n----- Day Summary -----");

        int totalRejected = 0;

        for (Counter c : counters) {

            System.out.println(
                c.getName() + ": Bills = " + c.getBills()
                + ", Rejected = " + c.getRejected()
                + ", Amount = Rs. " + c.getAmount()
            );

            totalRejected += c.getRejected();
        }

        System.out.println("Total Bills: " + sales.getBillCount());
        System.out.println("Total Rejected: " + totalRejected);
        System.out.println("Day Total: Rs. " + sales.getTotal());
    }
}