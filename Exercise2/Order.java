package Exercise2;

// Record used to store order information
public record Order(

    // Unique order identifier
    Long orderId,

    // Name or description of the order
    String description,

    // Order amount
    int amount

) {}
