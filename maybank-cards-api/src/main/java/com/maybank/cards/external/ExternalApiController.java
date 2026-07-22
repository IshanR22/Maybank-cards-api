package com.maybank.cards.external;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/external")
public class ExternalApiController {

    private final ExternalApiService service;

    public ExternalApiController(ExternalApiService service) {
        this.service = service;
    }

    
    @GetMapping("/posts/{id}")
    public Map<String, Object> getPost(@PathVariable Long id) {
        return service.getPost(id);
    }
}
