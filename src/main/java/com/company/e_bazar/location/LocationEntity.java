package com.company.e_bazar.location;

import com.company.component.BaseMapper;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "location")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LocationEntity extends BaseMapper{
    @Column(name = "address_line")
    private String addressLine;
    
    @Column(name = "address_line_1")
    private String addressLine1;

    @Column(name = "city")
    private String city;
}
