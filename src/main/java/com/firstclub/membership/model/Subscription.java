package com.firstclub.membership.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "subscriptions")
public class Subscription {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    private User user;

    @ManyToOne(optional=false)
    private MembershipPlan plan;

    @ManyToOne(optional=false)
    private Tier tier;

    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private SubscriptionStatus status = SubscriptionStatus.ACTIVE;

    private boolean autoRenew = true;

    @Version
    private Long version; // optimistic locking

    public Subscription() {}

    public Subscription(User user, MembershipPlan plan, Tier tier, LocalDate startDate, LocalDate endDate) {
        this.user = user; this.plan = plan; this.tier = tier; this.startDate = startDate; this.endDate = endDate;
        this.status = SubscriptionStatus.ACTIVE;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public MembershipPlan getPlan() { return plan; }
    public Tier getTier() { return tier; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public SubscriptionStatus getStatus() { return status; }
    public boolean isAutoRenew() { return autoRenew; }
    public Long getVersion() { return version; }

    public void setUser(User user) { this.user = user; }
    public void setPlan(MembershipPlan plan) { this.plan = plan; }
    public void setTier(Tier tier) { this.tier = tier; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public void setStatus(SubscriptionStatus status) { this.status = status; }
    public void setAutoRenew(boolean autoRenew) { this.autoRenew = autoRenew; }
}
