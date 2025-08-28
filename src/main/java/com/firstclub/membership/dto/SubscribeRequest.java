package com.firstclub.membership.dto;
import jakarta.validation.constraints.NotNull;
public class SubscribeRequest {
    @NotNull public Long userId;
    @NotNull public Long planId;
    @NotNull public Long tierId;
    public Boolean autoRenew = Boolean.TRUE;
}
