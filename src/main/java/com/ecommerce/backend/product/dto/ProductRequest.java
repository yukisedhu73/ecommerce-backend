package com.ecommerce.backend.product.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(

    @NotBlank(message = "Product name is required")
    @Size(max = 200)
    String name,

    String description,

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0")
    @Digits(integer = 10, fraction = 2)
    BigDecimal price,

    @NotNull(message = "Quantity is required")
    @Min(0)
    Integer quantity,

    @Size(max = 1000)
    String imageUrl,

    Boolean active

) {}




/*Old Getter Setter Methods */
// package main.java.com.ecommerce.backend.product.dto;

// import jakarta.validation.constraints.*;
// import java.math.BigDecimal;

// public class ProductRequest {

//     @NotBlank(message = "Product name is required")
//     @Size(max = 200)
//     private String name;

//     private String description;

//     @NotNull(message = "Price is required")
//     @DecimalMin(value = "0.0", inclusive = true)
//     @Digits(integer = 10, fraction = 2)
//     private BigDecimal price;

//     @NotNull(message = "Quantity is required")
//     @Min(value = 0)
//     private Integer quantity;

//     @Size(max = 1000)
//     private String imageUrl;

//     private Boolean active = true;

//     public String getName() { return name; }
//     public void setName(String name) { this.name = name; }

//     public String getDescription() { return description; }
//     public void setDescription(String description) { this.description = description; }

//     public BigDecimal getPrice() { return price; }
//     public void setPrice(BigDecimal price) { this.price = price; }

//     public Integer getQuantity() { return quantity; }
//     public void setQuantity(Integer quantity) { this.quantity = quantity; }

//     public String getImageUrl() { return imageUrl; }
//     public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

//     public Boolean getActive() { return active; }
//     public void setActive(Boolean active) { this.active = active; }
// }
