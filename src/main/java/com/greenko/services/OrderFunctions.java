package com.greenko.services;
import com.greenko.model.Order;
import com.greenko.model.OrderStatus;

import java.util.*;
import java.util.stream.*;


public class OrderFunctions {

    public  double totalDeliveredRevData(List<Order> orders) {
        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .mapToDouble(order -> order.getAmount())
                .sum();
    }


    public static Map<String, Double> revenueForEachCity(List<Order> orders) {
        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .collect(Collectors.groupingBy(
                        order -> order.getCity(),
                        Collectors.summingDouble(order -> order.getAmount())
                ));
    }

    public static Map<String, Double> top3CatByRevenue(List<Order> orders) {

        Map<String, Double> revenueByCategory = new HashMap<>();
        for (Order order : orders) {
//           if (order.getStatus() == OrderStatus.DELIVERED) {
                String category = order.getCategory();
                double amount = order.getAmount();

                double current = revenueByCategory.getOrDefault(category, 0.0);
                revenueByCategory.put(category, current + amount);
         }
//        }
        List<Map.Entry<String, Double>> list = new ArrayList<>(revenueByCategory.entrySet());
        list.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        Map<String, Double> result = new LinkedHashMap<>();
        for (int i = 0; i < Math.min(3, list.size()); i++) {
            Map.Entry<String, Double> entry = list.get(i);
            result.put(entry.getKey(), entry.getValue());
        }

        return result;
    }


}































