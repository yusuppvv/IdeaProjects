package com.company.photo;

import java.util.UUID;

import com.company.component.BaseMapper;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "photo")
public class PhotoEntity extends BaseMapper{
    private byte[] data;
    @Column(name = "name")
    private String name;

    @Column(name = "product_id")
    private UUID product_id;
}
