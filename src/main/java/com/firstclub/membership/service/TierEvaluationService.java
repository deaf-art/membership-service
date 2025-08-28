package com.firstclub.membership.service;
import com.firstclub.membership.model.Tier;
import com.firstclub.membership.model.User;
import com.firstclub.membership.repo.TierRepo;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;

@Service
public class TierEvaluationService {
    private final TierRepo tierRepo;
    public TierEvaluationService(TierRepo tierRepo){ this.tierRepo = tierRepo; }

    // Picks the highest priority tier whose rules the user satisfies
    public Tier evaluate(User user){
        List<Tier> tiers = tierRepo.findAll();
        return tiers.stream()
                .filter(t -> (t.getMinMonthlyOrders()==null || user.getOrderCountThisMonth() >= t.getMinMonthlyOrders())
                          && (t.getMinMonthlyOrderValue()==null || user.getOrderValueThisMonth() >= t.getMinMonthlyOrderValue())
                          && (t.getRequiredCohort()==null || t.getRequiredCohort().equalsIgnoreCase(user.getCohort())))
                .max(Comparator.comparingInt(Tier::getPriority))
                .orElseGet(() -> tiers.stream().min(Comparator.comparingInt(Tier::getPriority)).orElse(null));
    }
}
