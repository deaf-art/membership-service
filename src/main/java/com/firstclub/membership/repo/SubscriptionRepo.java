package com.firstclub.membership.repo;
import com.firstclub.membership.model.Subscription;
import com.firstclub.membership.model.SubscriptionStatus;
import com.firstclub.membership.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;
public interface SubscriptionRepo extends JpaRepository<Subscription, Long> {
    Optional<Subscription> findFirstByUserAndStatusOrderByEndDateDesc(User user, SubscriptionStatus status);
    List<Subscription> findByUser(User user);
}
