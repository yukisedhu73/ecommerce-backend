package com.ecommerce.backend.product.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record ProductResponse(

    Long id,
    String name,
    String description,
    BigDecimal price,
    Integer quantity,
    String imageUrl,
    Boolean active,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt

) {}





/*Old Getter Setter Methods */
// package main.java.com.ecommerce.backend.product.dto;

// import java.math.BigDecimal;
// import java.time.OffsetDateTime;

// public class ProductResponse {

//     private Long id;
//     private String name;
//     private String description;
//     private BigDecimal price;
//     private Integer quantity;
//     private String imageUrl;
//     private Boolean active;
//     private OffsetDateTime createdAt;
//     private OffsetDateTime updatedAt;

//     public Long getId() { return id; }
//     public void setId(Long id) { this.id = id; }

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

//     public OffsetDateTime getCreatedAt() { return createdAt; }
//     public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

//     public OffsetDateTime getUpdatedAt() { return updatedAt; }
//     public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
// }
