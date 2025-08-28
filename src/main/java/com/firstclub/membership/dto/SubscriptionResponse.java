package com.firstclub.membership.dto;
import java.time.LocalDate;
public class SubscriptionResponse {
    public Long subscriptionId;
    public Long userId;
    public Long planId;
    public Long tierId;
    public String tierName;
    public String status;
    public LocalDate startDate;
    public LocalDate endDate;
    public boolean autoRenew;
}
