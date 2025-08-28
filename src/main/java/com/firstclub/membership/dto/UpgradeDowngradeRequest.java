package com.firstclub.membership.dto;
import jakarta.validation.constraints.NotNull;
public class UpgradeDowngradeRequest {
    @NotNull public Long targetTierId;
}
