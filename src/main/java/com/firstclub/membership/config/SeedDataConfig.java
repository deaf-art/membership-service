package com.firstclub.membership.config;

import com.firstclub.membership.model.*;
import com.firstclub.membership.repo.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SeedDataConfig {

    @Bean
    CommandLineRunner seed(UserRepo userRepo, TierRepo tierRepo, PlanRepo planRepo, PlanTierPriceRepo priceRepo){
        return args -> {
            if(tierRepo.count()==0){
                Tier silver = new Tier("Silver", 1);
                silver.setMinMonthlyOrders(0);
                silver.getBenefits().add(new TierBenefit(BenefitCode.FREE_DELIVERY, "Yes", silver));
                tierRepo.save(silver);

                Tier gold = new Tier("Gold", 2);
                gold.setMinMonthlyOrders(3);
                gold.setMinMonthlyOrderValue(2000.0);
                gold.getBenefits().add(new TierBenefit(BenefitCode.FREE_DELIVERY, "Yes", gold));
                gold.getBenefits().add(new TierBenefit(BenefitCode.EXTRA_DISCOUNT_PERCENT, "5%", gold));
                gold.getBenefits().add(new TierBenefit(BenefitCode.EARLY_ACCESS, "Yes", gold));
                tierRepo.save(gold);

                Tier platinum = new Tier("Platinum", 3);
                platinum.setMinMonthlyOrders(5);
                platinum.setMinMonthlyOrderValue(5000.0);
                platinum.getBenefits().add(new TierBenefit(BenefitCode.FREE_DELIVERY, "Yes", platinum));
                platinum.getBenefits().add(new TierBenefit(BenefitCode.EXTRA_DISCOUNT_PERCENT, "10%", platinum));
                platinum.getBenefits().add(new TierBenefit(BenefitCode.PRIORITY_SUPPORT, "Yes", platinum));
                platinum.getBenefits().add(new TierBenefit(BenefitCode.EXCLUSIVE_COUPONS, "Yes", platinum));
                tierRepo.save(platinum);
            }

            if(planRepo.count()==0){
                MembershipPlan monthly = new MembershipPlan("Monthly", BillingPeriod.MONTHLY);
                MembershipPlan quarterly = new MembershipPlan("Quarterly", BillingPeriod.QUARTERLY);
                MembershipPlan yearly = new MembershipPlan("Yearly", BillingPeriod.YEARLY);
                planRepo.save(monthly); planRepo.save(quarterly); planRepo.save(yearly);

                // price mapping
                Tier silver = tierRepo.findByName("Silver").orElseThrow();
                Tier gold = tierRepo.findByName("Gold").orElseThrow();
                Tier platinum = tierRepo.findByName("Platinum").orElseThrow();

                priceRepo.save(new PlanTierPrice(monthly, silver, 99.0));
                priceRepo.save(new PlanTierPrice(monthly, gold, 149.0));
                priceRepo.save(new PlanTierPrice(monthly, platinum, 199.0));

                priceRepo.save(new PlanTierPrice(quarterly, silver, 249.0));
                priceRepo.save(new PlanTierPrice(quarterly, gold, 349.0));
                priceRepo.save(new PlanTierPrice(quarterly, platinum, 449.0));

                priceRepo.save(new PlanTierPrice(yearly, silver, 899.0));
                priceRepo.save(new PlanTierPrice(yearly, gold, 1199.0));
                priceRepo.save(new PlanTierPrice(yearly, platinum, 1499.0));
            }

            if(userRepo.count()==0){
                userRepo.save(new User("Alice", "general"));
                userRepo.save(new User("Bob", "vip"));
            }
        };
    }
}
