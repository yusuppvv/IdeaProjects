package com.company.users;

import com.company.component.BaseMapper;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UsersEntity extends BaseMapper{
    @Column(name = "full_name", nullable = false)
    private String fullName;
    @Column(name = "email", unique = true)
    private String email;
}
