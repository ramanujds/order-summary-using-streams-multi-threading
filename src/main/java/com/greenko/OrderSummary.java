package com.greenko;

import com.greenko.model.Order;
import com.greenko.model.OrderStatus;
import com.greenko.services.OrderFunctions;
import com.greenko.util.OrderLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;



public class OrderSummary {

    public static void main(String[] args) throws IOException, ExecutionException, InterruptedException {
        String path = "orders.csv";
        List<Order> orders = OrderLoader.loadOrders(path);

        ExecutorService executor = Executors.newFixedThreadPool(3);

        OrderFunctions orderFunctions = new OrderFunctions();

        Future<Double> totalDeliveredFuture =
                executor.submit(() -> orderFunctions.totalDeliveredRevData(orders));

        Future<Map<String, Double>> cityRevenueFuture =
                executor.submit(() -> OrderFunctions.revenueForEachCity(orders));

        Future<Map<String, Double>> top3CatFuture =
                executor.submit(() -> OrderFunctions.top3CatByRevenue(orders));


        double totalDelivered = totalDeliveredFuture.get();
        Map<String, Double> revenueByCity = cityRevenueFuture.get();
        Map<String, Double> top3Categories = top3CatFuture.get();

        executor.shutdown();

        System.out.println("Total delivered revenue: " + totalDelivered);
        System.out.println("Revenue by city: " + revenueByCity);
        System.out.println("Top 3 categories: " + top3Categories);

//        OrderFunctions o1=new OrderFunctions();
//        double total  = o1.totalDeliveredRevData(orders);
//        System.out.println("Total delivered revenue = " + total);
//
//        Map<String, Double> total2 = o1.revenueForEachCity(orders);
//        System.out.println("Total delivered revenue = " + total2);
//
//        Map<String, Double> total3 = o1.top3CatByRevenue(orders);
//        System.out.println("Total delivered revenue = " + total3);

    }

}