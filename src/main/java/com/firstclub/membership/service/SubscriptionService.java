package com.firstclub.membership.service;
import com.firstclub.membership.dto.SubscriptionResponse;
import com.firstclub.membership.model.*;
import com.firstclub.membership.repo.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class SubscriptionService {
    private final UserRepo userRepo;
    private final PlanRepo planRepo;
    private final TierRepo tierRepo;
    private final SubscriptionRepo subscriptionRepo;

    public SubscriptionService(UserRepo userRepo, PlanRepo planRepo, TierRepo tierRepo, SubscriptionRepo subscriptionRepo){
        this.userRepo = userRepo; this.planRepo = planRepo; this.tierRepo = tierRepo; this.subscriptionRepo = subscriptionRepo;
    }

    private LocalDate addPeriod(LocalDate start, BillingPeriod period){
        return switch (period){
            case MONTHLY -> start.plusMonths(1);
            case QUARTERLY -> start.plusMonths(3);
            case YEARLY -> start.plusYears(1);
        };
    }

    @Transactional
    public SubscriptionResponse subscribe(Long userId, Long planId, Long tierId, boolean autoRenew){
        User user = userRepo.findById(userId).orElseThrow(() -> new EntityNotFoundException("User not found"));
        MembershipPlan plan = planRepo.findById(planId).orElseThrow(() -> new EntityNotFoundException("Plan not found"));
        Tier tier = tierRepo.findById(tierId).orElseThrow(() -> new EntityNotFoundException("Tier not found"));

        LocalDate start = LocalDate.now();
        LocalDate end = addPeriod(start, plan.getPeriod());

        // expire existing active subscription
        subscriptionRepo.findFirstByUserAndStatusOrderByEndDateDesc(user, SubscriptionStatus.ACTIVE).ifPresent(s -> {
            s.setStatus(SubscriptionStatus.EXPIRED);
            subscriptionRepo.save(s);
        });

        Subscription sub = new Subscription(user, plan, tier, start, end);
        sub.setAutoRenew(autoRenew);
        subscriptionRepo.save(sub);
        return map(sub);
    }

    @Transactional
    public SubscriptionResponse upgrade(Long subscriptionId, Long targetTierId){
        Subscription sub = subscriptionRepo.findById(subscriptionId).orElseThrow(() -> new EntityNotFoundException("Subscription not found"));
        if(sub.getStatus() != SubscriptionStatus.ACTIVE) throw new IllegalStateException("Only active subscriptions can be changed");
        Tier target = tierRepo.findById(targetTierId).orElseThrow(() -> new EntityNotFoundException("Target tier not found"));
        if(target.getPriority() <= sub.getTier().getPriority()){
            throw new IllegalArgumentException("Use downgrade for moving to same or lower tier");
        }
        sub.setTier(target);
        subscriptionRepo.save(sub);
        return map(sub);
    }

    @Transactional
    public SubscriptionResponse downgrade(Long subscriptionId, Long targetTierId){
        Subscription sub = subscriptionRepo.findById(subscriptionId).orElseThrow(() -> new EntityNotFoundException("Subscription not found"));
        if(sub.getStatus() != SubscriptionStatus.ACTIVE) throw new IllegalStateException("Only active subscriptions can be changed");
        Tier target = tierRepo.findById(targetTierId).orElseThrow(() -> new EntityNotFoundException("Target tier not found"));
        if(target.getPriority() >= sub.getTier().getPriority()){
            throw new IllegalArgumentException("Use upgrade for moving to same or higher tier");
        }
        sub.setTier(target);
        subscriptionRepo.save(sub);
        return map(sub);
    }

    @Transactional
    public SubscriptionResponse cancel(Long subscriptionId){
        Subscription sub = subscriptionRepo.findById(subscriptionId).orElseThrow(() -> new EntityNotFoundException("Subscription not found"));
        if(sub.getStatus() != SubscriptionStatus.ACTIVE) throw new IllegalStateException("Subscription not active");
        sub.setStatus(SubscriptionStatus.CANCELLED);
        sub.setAutoRenew(false);
        subscriptionRepo.save(sub);
        return map(sub);
    }

    public SubscriptionResponse currentForUser(Long userId){
        User user = userRepo.findById(userId).orElseThrow(() -> new EntityNotFoundException("User not found"));
        return subscriptionRepo.findFirstByUserAndStatusOrderByEndDateDesc(user, SubscriptionStatus.ACTIVE)
                .map(this::map)
                .orElse(null);
    }

    private SubscriptionResponse map(Subscription s){
        SubscriptionResponse r = new SubscriptionResponse();
        r.subscriptionId = s.getId();
        r.userId = s.getUser().getId();
        r.planId = s.getPlan().getId();
        r.tierId = s.getTier().getId();
        r.tierName = s.getTier().getName();
        r.status = s.getStatus().name();
        r.startDate = s.getStartDate();
        r.endDate = s.getEndDate();
        r.autoRenew = s.isAutoRenew();
        return r;
    }
}
