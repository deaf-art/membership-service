package com.firstclub.membership.service;
import com.firstclub.membership.model.*;
import com.firstclub.membership.repo.PlanTierPriceRepo;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class PricingService {
    private final PlanTierPriceRepo priceRepo;
    public PricingService(PlanTierPriceRepo priceRepo){ this.priceRepo = priceRepo; }

    public double priceFor(MembershipPlan plan, Tier tier){
        return priceRepo.findByPlanAndTier(plan, tier)
                .map(PlanTierPrice::getPrice)
                .orElseThrow(() -> new IllegalArgumentException("No price configured for plan " + plan.getName() + " & tier " + tier.getName()));
    }
}
