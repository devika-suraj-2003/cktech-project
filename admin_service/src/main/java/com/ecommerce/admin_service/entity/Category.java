package com.ecommerce.admin_service.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "category_t")
@Data
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Integer categoryId;

    @Column(name = "category_name")
    private String categoryName;
}