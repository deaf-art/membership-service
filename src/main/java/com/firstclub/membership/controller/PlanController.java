package com.firstclub.membership.controller;

import com.firstclub.membership.dto.PlanResponse;
import com.firstclub.membership.model.*;
import com.firstclub.membership.repo.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/plans")
public class PlanController {
    private final PlanRepo planRepo;
    private final PlanTierPriceRepo priceRepo;
    public PlanController(PlanRepo planRepo, PlanTierPriceRepo priceRepo){
        this.planRepo = planRepo; this.priceRepo = priceRepo;
    }

    @GetMapping
    public List<PlanResponse> list(){
        List<MembershipPlan> plans = planRepo.findAll();
        return plans.stream().map(p -> {
            PlanResponse pr = new PlanResponse();
            pr.planId = p.getId();
            pr.planName = p.getName();
            pr.period = p.getPeriod().name();
            pr.tiers = priceRepo.findByPlan(p).stream().map(ptp -> {
                PlanResponse.TierPrice tp = new PlanResponse.TierPrice();
                tp.tierId = ptp.getTier().getId();
                tp.tierName = ptp.getTier().getName();
                tp.priority = ptp.getTier().getPriority();
                tp.price = ptp.getPrice();
                tp.benefits = ptp.getTier().getBenefits().stream().map(b -> {
                    PlanResponse.Benefit bf = new PlanResponse.Benefit();
                    bf.code = b.getCode().name();
                    bf.value = b.getValueText();
                    return bf;
                }).collect(Collectors.toList());
                return tp;
            }).sorted(Comparator.comparingInt(t -> t.priority)).collect(Collectors.toList());
            return pr;
        }).collect(Collectors.toList());
    }
}
