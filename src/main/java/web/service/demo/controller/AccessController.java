package web.service.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AccessController {

    @GetMapping("/")
    public String index() {
        return "index"; // maps to templates/index.html
    }
}