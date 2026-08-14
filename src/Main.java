void main() {
    List<Order> orders = List.of(
            new Order("Laptop", 1200.0),
            new Order("Smartphone", 800.0),
            new Order("Laptop", 1500.0),
            new Order("Tablet", 500.0),
            new Order("Smartphone", 900.0)
    );

    Map<String, Double> totalCostByProduct = orders.stream()
            .collect(Collectors.groupingBy(
                    Order::getProduct,
                    Collectors.summingDouble(Order::getCost)
            ));

    totalCostByProduct.entrySet()
            .stream()
            .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
            .limit(3)
            .forEach(entry ->
                    System.out.println(entry.getKey() + " -> " + entry.getValue())
            );
}
