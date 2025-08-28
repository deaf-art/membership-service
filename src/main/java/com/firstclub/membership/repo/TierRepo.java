package com.firstclub.membership.repo;
import com.firstclub.membership.model.Tier;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface TierRepo extends JpaRepository<Tier, Long> {
    Optional<Tier> findByName(String name);
}
