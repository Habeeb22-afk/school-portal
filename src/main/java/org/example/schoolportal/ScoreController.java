package org.example.schoolportal;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ScoreController {

    private final ScoreRepository repository;

    public ScoreController(ScoreRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/scores")
    public Score addScore(@RequestBody Score score) {
        if (score.getMark() < 0 || score.getMark() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Mark must be 0 to 100");
        }
        return repository.save(score);
    }

    @GetMapping("/scores")
    public List<Score> scores(@RequestParam Long studentId) {
        return repository.findByStudentId(studentId);
    }
}