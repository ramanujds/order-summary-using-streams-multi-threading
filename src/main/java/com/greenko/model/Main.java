package com.greenko.model;

import com.greenko.model.Order;
import com.greenko.util.OrderLoader;
import com.greenko.analytics.OrderAnalytics;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        List<Order> orders = OrderLoader.loadOrders("orders.csv");

        OrderAnalytics analytics = new OrderAnalytics(orders);

        double totalRevenue = analytics.getTotalDeliveredRevenue();
        Map<String, Double> revenuePerCity = analytics.getRevenuePerCity();
        Map<String, Double> topCategories = analytics.getTop3CategoriesByRevenue();

        System.out.println("Total Delivered Revenue: " + totalRevenue);
        System.out.println("Revenue per City: " + revenuePerCity);
        System.out.println("Top 3 Categories by Revenue: " + topCategories);




}}

