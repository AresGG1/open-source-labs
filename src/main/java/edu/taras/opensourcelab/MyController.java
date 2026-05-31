package edu.taras.opensourcelab;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author taras
 * @version 1.0
 * @project open-source-lab
 * @class MyController
 * @since 31.05.2026
 */

@RestController
@RequestMapping("/api/v1/hello")
public class MyController {

    @PreAuthorize("hasRole('client_user')")
    @GetMapping("/user")
    public String helloUser() {
        return " <h1>hello user<h1>";
    }

    @PreAuthorize("hasRole('client_admin')")
    @GetMapping("/admin")
    public String helloAdmin() {
        return "hello admin";
    }

    @GetMapping("/unknown")
    public String helloUnknown() {
        return "hello unknown";
    }
}
