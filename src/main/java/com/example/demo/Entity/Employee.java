package com.example.demo.Entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Objects;
@Getter
@Setter
@EqualsAndHashCode
@ToString
@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int employeeId;

    @Column(length = 100)
    private String firstName;

    @Column(length = 100)
    private String lastName;

    private String phoneNumber;
    private String company;
}
