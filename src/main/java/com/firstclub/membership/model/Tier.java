package com.firstclub.membership.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "tiers")
public class Tier {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name; // e.g., Silver, Gold, Platinum

    private int priority; // higher = better

    // Simple rule fields (configurable)
    private Integer minMonthlyOrders;
    private Double minMonthlyOrderValue;
    private String requiredCohort; // optional

    @OneToMany(mappedBy = "tier", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<TierBenefit> benefits = new ArrayList<>();

    public Tier() {}
    public Tier(String name, int priority) { this.name = name; this.priority = priority; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
    public Integer getMinMonthlyOrders() { return minMonthlyOrders; }
    public void setMinMonthlyOrders(Integer minMonthlyOrders) { this.minMonthlyOrders = minMonthlyOrders; }
    public Double getMinMonthlyOrderValue() { return minMonthlyOrderValue; }
    public void setMinMonthlyOrderValue(Double minMonthlyOrderValue) { this.minMonthlyOrderValue = minMonthlyOrderValue; }
    public String getRequiredCohort() { return requiredCohort; }
    public void setRequiredCohort(String requiredCohort) { this.requiredCohort = requiredCohort; }
    public List<TierBenefit> getBenefits() { return benefits; }
    public void setBenefits(List<TierBenefit> benefits) { this.benefits = benefits; }
}
