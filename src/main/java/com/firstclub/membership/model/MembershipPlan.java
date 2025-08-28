package com.firstclub.membership.model;

import jakarta.persistence.*;

@Entity
@Table(name = "membership_plans")
public class MembershipPlan {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name; // "Monthly", "Quarterly", "Yearly"

    @Enumerated(EnumType.STRING)
    private BillingPeriod period;

    public MembershipPlan() {}
    public MembershipPlan(String name, BillingPeriod period) {
        this.name = name; this.period = period;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BillingPeriod getPeriod() { return period; }
    public void setPeriod(BillingPeriod period) { this.period = period; }
}
