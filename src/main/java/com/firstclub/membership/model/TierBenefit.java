package com.firstclub.membership.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tier_benefits")
public class TierBenefit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private BenefitCode code;

    private String valueText; // e.g., "10%" for EXTRA_DISCOUNT_PERCENT

    @ManyToOne
    @JoinColumn(name = "tier_id")
    private Tier tier;

    public TierBenefit() {}
    public TierBenefit(BenefitCode code, String valueText, Tier tier) {
        this.code = code; this.valueText = valueText; this.tier = tier;
    }

    public Long getId() { return id; }
    public BenefitCode getCode() { return code; }
    public void setCode(BenefitCode code) { this.code = code; }
    public String getValueText() { return valueText; }
    public void setValueText(String valueText) { this.valueText = valueText; }
    public Tier getTier() { return tier; }
    public void setTier(Tier tier) { this.tier = tier; }
}
