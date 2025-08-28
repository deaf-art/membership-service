package com.firstclub.membership.controller;

import com.firstclub.membership.model.*;
import com.firstclub.membership.repo.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final TierRepo tierRepo;
    private final PlanRepo planRepo;
    private final PlanTierPriceRepo priceRepo;

    public AdminController(TierRepo tierRepo, PlanRepo planRepo, PlanTierPriceRepo priceRepo){
        this.tierRepo = tierRepo; this.planRepo = planRepo; this.priceRepo = priceRepo;
    }

    @PostMapping("/tiers")
    public Tier createTier(@RequestBody Tier tier){ return tierRepo.save(tier); }

    @GetMapping("/tiers")
    public List<Tier> listTiers(){ return tierRepo.findAll(); }

    @PostMapping("/plans")
    public MembershipPlan createPlan(@RequestBody MembershipPlan plan){ return planRepo.save(plan); }

    @GetMapping("/plans")
    public List<MembershipPlan> listPlans(){ return planRepo.findAll(); }

    @PostMapping("/prices")
    public PlanTierPrice createPrice(@RequestParam Long planId, @RequestParam Long tierId, @RequestParam double price){
        MembershipPlan plan = planRepo.findById(planId).orElseThrow();
        Tier tier = tierRepo.findById(tierId).orElseThrow();
        return priceRepo.save(new PlanTierPrice(plan, tier, price));
    }

    @GetMapping("/prices")
    public List<PlanTierPrice> listPrices(){ return priceRepo.findAll(); }
}
