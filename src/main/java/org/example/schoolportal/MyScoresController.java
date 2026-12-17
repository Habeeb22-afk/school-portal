package org.example.schoolportal;

import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyScoresController {

    private final AppUserRepository users;
    private final ScoreRepository scores;

    public MyScoresController(AppUserRepository users, ScoreRepository scores) {
        this.users = users;
        this.scores = scores;
    }

    @GetMapping("/my-scores")
    public List<Score> myScores(Authentication auth) {
        AppUser user = users.findByUsername(auth.getName()).orElseThrow();
        if (user.getStudentId() == null) {
            return List.of();
        }
        return scores.findByStudentId(user.getStudentId());
    }
}