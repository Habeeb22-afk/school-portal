package org.example.schoolportal;

import java.util.Map;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MeController {

    @GetMapping("/me")
    public Map<String, String> me(Authentication auth) {
        String role = auth.getAuthorities().iterator().next()
                .getAuthority().replace("ROLE_", "");
        return Map.of("username", auth.getName(), "role", role);
    }
}