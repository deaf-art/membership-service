package com.firstclub.membership.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String cohort;

    private int orderCountThisMonth;
    private double orderValueThisMonth;

    public User() {}
    public User(String name, String cohort) {
        this.name = name; this.cohort = cohort;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCohort() { return cohort; }
    public void setCohort(String cohort) { this.cohort = cohort; }
    public int getOrderCountThisMonth() { return orderCountThisMonth; }
    public void setOrderCountThisMonth(int orderCountThisMonth) { this.orderCountThisMonth = orderCountThisMonth; }
    public double getOrderValueThisMonth() { return orderValueThisMonth; }
    public void setOrderValueThisMonth(double orderValueThisMonth) { this.orderValueThisMonth = orderValueThisMonth; }
}
