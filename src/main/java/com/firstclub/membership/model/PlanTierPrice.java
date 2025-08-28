package com.firstclub.membership.model;

import jakarta.persistence.*;

@Entity
@Table(name = "plan_tier_prices", uniqueConstraints = @UniqueConstraint(columnNames = {"plan_id", "tier_id"}))
public class PlanTierPrice {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "plan_id")
    private MembershipPlan plan;

    @ManyToOne(optional = false)
    @JoinColumn(name = "tier_id")
    private Tier tier;

    private double price; // price for this plan+tier

    public PlanTierPrice() {}
    public PlanTierPrice(MembershipPlan plan, Tier tier, double price) {
        this.plan = plan; this.tier = tier; this.price = price;
    }

    public Long getId() { return id; }
    public MembershipPlan getPlan() { return plan; }
    public void setPlan(MembershipPlan plan) { this.plan = plan; }
    public Tier getTier() { return tier; }
    public void setTier(Tier tier) { this.tier = tier; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
