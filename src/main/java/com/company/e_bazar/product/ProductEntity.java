package com.company.e_bazar.product;

import java.util.UUID;

import org.hibernate.annotations.Collate;

import com.company.component.BaseMapper;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductEntity extends BaseMapper{
    @Column(name = "name" , nullable = false)
    private String name;

    @Column(name = "price" , nullable = false)
    private double price;

    @Column(name = "description" , nullable = false)
    private String description;

    @Column(name = "contact" , nullable = false)
    private String contact;

    @Column(name = "category_id", nullable = false)
    private UUID category_id;
    
    @Column(name = "location_id", nullable = false)
    private UUID location_id;

    @Column(name = "user_id", nullable = false)
    private UUID user_id;
    
}
