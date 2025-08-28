package com.firstclub.membership.dto;
import java.util.List;
public class PlanResponse {
    public Long planId;
    public String planName;
    public String period;
    public List<TierPrice> tiers;
    public static class TierPrice {
        public Long tierId;
        public String tierName;
        public int priority;
        public double price;
        public java.util.List<Benefit> benefits;
    }
    public static class Benefit {
        public String code;
        public String value;
    }
}
