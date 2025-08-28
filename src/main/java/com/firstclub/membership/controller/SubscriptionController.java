package com.firstclub.membership.controller;

import com.firstclub.membership.dto.*;
import com.firstclub.membership.model.*;
import com.firstclub.membership.service.SubscriptionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {
    private final SubscriptionService subscriptionService;
    public SubscriptionController(SubscriptionService subscriptionService){ this.subscriptionService = subscriptionService; }

    @PostMapping
    public SubscriptionResponse subscribe(@RequestBody @Valid SubscribeRequest req){
        return subscriptionService.subscribe(req.userId, req.planId, req.tierId, req.autoRenew != null ? req.autoRenew : true);
    }

    @PostMapping("{subscriptionId}/upgrade")
    public SubscriptionResponse upgrade(@PathVariable Long subscriptionId, @RequestBody @Valid UpgradeDowngradeRequest req){
        return subscriptionService.upgrade(subscriptionId, req.targetTierId);
    }

    @PostMapping("{subscriptionId}/downgrade")
    public SubscriptionResponse downgrade(@PathVariable Long subscriptionId, @RequestBody @Valid UpgradeDowngradeRequest req){
        return subscriptionService.downgrade(subscriptionId, req.targetTierId);
    }

    @PostMapping("{subscriptionId}/cancel")
    public SubscriptionResponse cancel(@PathVariable Long subscriptionId){
        return subscriptionService.cancel(subscriptionId);
    }

    @GetMapping("/user/{userId}/current")
    public SubscriptionResponse current(@PathVariable Long userId){
        return subscriptionService.currentForUser(userId);
    }
}
