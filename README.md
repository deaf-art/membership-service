# FirstClub Membership Service

A demo-able Spring Boot service implementing membership plans, tiers, subscriptions, and basic tier rules.

## Run

```bash
cd firstclub-membership
./mvnw spring-boot:run   # if wrapper exists
# or use installed Maven:
mvn spring-boot:run
```

App runs on http://localhost:8080

Swagger UI: http://localhost:8080/swagger-ui/index.html

H2 Console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:membershipdb, user: sa, no password)

## Sample Flow (after startup)

1) List plans + tier pricing
```
GET /api/plans
```

2) Create a user
```
POST /api/users
{
  "name": "Charlie",
  "cohort": "general"
}
```

3) Subscribe user to a plan + tier
```
POST /api/subscriptions
{
  "userId": 1,
  "planId": 1,
  "tierId": 1,
  "autoRenew": true
}
```

4) Upgrade
```
POST /api/subscriptions/{subscriptionId}/upgrade
{
  "targetTierId": 2
}
```

5) Downgrade
```
POST /api/subscriptions/{subscriptionId}/downgrade
{
  "targetTierId": 1
}
```

6) Cancel
```
POST /api/subscriptions/{subscriptionId}/cancel
```

7) Get current subscription for a user
```
GET /api/subscriptions/user/{userId}/current
```

8) Update user monthly order metrics (to evaluate tiers externally)
```
POST /api/users/{userId}/metrics?orderCountThisMonth=6&orderValueThisMonth=5500
```

## Notes

- Optimistic locking is enabled on `Subscription` via `@Version`.
- Tiers hold rule fields:
  - `minMonthlyOrders`
  - `minMonthlyOrderValue`
  - `requiredCohort`
- Tier benefits are attached to tiers and returned with plans.
- Prices are configured per (plan, tier).

## Extensibility Ideas

- Add a `RuleEngine` table and dynamic expression evaluation.
- Add proration logic on upgrade/downgrade.
- Add Stripe/Razorpay payment intents before activation.
- Add scheduled job to auto-renew, expire, and evaluate tier transitions.
- Cache pricing with Caffeine or Redis.
