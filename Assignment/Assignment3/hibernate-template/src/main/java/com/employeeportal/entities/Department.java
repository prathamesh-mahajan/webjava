package com.employeeportal.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;
@Entity
@Table(name = "departments")
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
public class Department extends BaseEntity {
    @NonNull
    @Column(length = 50, nullable = false)
    private String name;
    @NonNull
    @Column(length = 100)
    private String location;
}