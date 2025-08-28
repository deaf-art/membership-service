package com.firstclub.membership.repo;
import com.firstclub.membership.model.MembershipPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface PlanRepo extends JpaRepository<MembershipPlan, Long> {
    Optional<MembershipPlan> findByName(String name);
}
