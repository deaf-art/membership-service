package com.firstclub.membership.repo;
import com.firstclub.membership.model.PlanTierPrice;
import com.firstclub.membership.model.MembershipPlan;
import com.firstclub.membership.model.Tier;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;
public interface PlanTierPriceRepo extends JpaRepository<PlanTierPrice, Long> {
    Optional<PlanTierPrice> findByPlanAndTier(MembershipPlan plan, Tier tier);
    List<PlanTierPrice> findByPlan(MembershipPlan plan);
}
