package Exercise2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Exercise2 {

    // Generates random orders
    public static List<Order> orderGenerator(int numberOfOrders) {

        // Validate input
        if (numberOfOrders < 100) {
            throw new RuntimeException("Invalid value");
        }

        // List that will store generated orders
        var orderList = new ArrayList<Order>();

        // Generate random order data
        for (int i = 0; i <= numberOfOrders; i++) {

            long orderId = (int) (Math.random() * 10);

            orderList.add(
                new Order(
                    orderId,
                    "Order " + orderId,
                    (int) (Math.random() * 200)
                )
            );
        }

        return orderList;
    }

    public static void main(String[] args) {

        // Task 1: Generate and display sample orders
        List<Order> orders = orderGenerator(100);

        orders.stream()
                .limit(10)
                .forEach(order -> {
                    System.out.println("ID: " + order.orderId());
                    System.out.println("Description: " + order.description());
                    System.out.println("Amount: " + order.amount());
                    System.out.println("-------------------");
                });

        // Task 2: Add a new order
        orders.add(
            new Order(
                888L,
                "Order 888",
                220
            )
        );

        // Sort orders by amount in descending order
        orders.sort(
            Comparator.comparingInt(Order::amount)
                    .reversed()
        );

        System.out.println("\nSorted Order List");

        orders.forEach(order ->
            System.out.println(
                order.orderId()
                + " | "
                + order.description()
                + " | "
                + order.amount()
            )
        );

        // Task 3: Filter orders with amount greater than 150
        List<String> orderDescriptions =
                orders.stream()
                        .filter(order -> order.amount() > 150)
                        .map(Order::description)
                        .toList();

        System.out.println("\nFiltered Orders");

        orderDescriptions.forEach(System.out::println);

        // Task 4: Calculate average amount
        double averageAmount =
                orders.stream()
                        .mapToInt(Order::amount)
                        .average()
                        .orElse(0);

        System.out.println(
                "\nAverage Order Amount: "
                        + averageAmount
        );

        // Task 5: Group orders by description
        Map<String, Integer> groupedOrders =
                orders.stream()
                        .collect(
                                Collectors.groupingBy(
                                        Order::description,
                                        Collectors.summingInt(
                                                Order::amount
                                        )
                                )
                        );

        System.out.println("\nGrouped Orders");

        groupedOrders.forEach(
                (description, totalAmount) ->
                        System.out.println(
                                description
                                        + " : "
                                        + totalAmount
                        )
        );
    }
}