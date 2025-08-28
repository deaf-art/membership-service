package com.firstclub.membership.controller;

import com.firstclub.membership.dto.UserRequest;
import com.firstclub.membership.model.User;
import com.firstclub.membership.repo.UserRepo;
import com.firstclub.membership.service.TierEvaluationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepo userRepo;
    private final TierEvaluationService tierEval;
    public UserController(UserRepo userRepo, TierEvaluationService tierEval){ this.userRepo = userRepo; this.tierEval = tierEval; }

    @PostMapping
    public User create(@RequestBody @Valid UserRequest req){
        User u = new User(req.name, req.cohort);
        return userRepo.save(u);
    }

    @GetMapping
    public List<User> list(){ return userRepo.findAll(); }

    @PostMapping("{userId}/metrics")
    public User updateMetrics(@PathVariable Long userId,
                              @RequestParam int orderCountThisMonth,
                              @RequestParam double orderValueThisMonth){
        User u = userRepo.findById(userId).orElseThrow();
        u.setOrderCountThisMonth(orderCountThisMonth);
        u.setOrderValueThisMonth(orderValueThisMonth);
        return userRepo.save(u);
    }
}
