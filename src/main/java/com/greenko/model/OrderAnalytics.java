package com.greenko.analytics;
import com.greenko.model.Order;
import com.greenko.model.OrderStatus;
import java.util.*;
import java.util.stream.Collectors;
public class OrderAnalytics {

    private final List<Order> orders;


    public OrderAnalytics(List<Order> orders) {
        this.orders = orders;
    }


    public double getTotalDeliveredRevenue() {
        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .mapToDouble(Order::getAmount)
                .sum();
    }


    public Map<String, Double> getRevenuePerCity() {
        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .collect(Collectors.groupingBy(
                        Order::getCity,
                        Collectors.summingDouble(Order::getAmount)
                ));
    }


    public Map<String, Double> getTop3CategoriesByRevenue() {
        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .collect(Collectors.groupingBy(
                        Order::getCategory,
                        Collectors.summingDouble(Order::getAmount)
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }
}
