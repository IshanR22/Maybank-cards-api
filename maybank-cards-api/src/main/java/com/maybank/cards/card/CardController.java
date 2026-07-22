package com.maybank.cards.card;

import com.maybank.cards.card.dto.CardRequest;
import com.maybank.cards.card.dto.CardResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cards")
public class CardController {

    private final CardService service;

    public CardController(CardService service) {
        this.service = service;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CardResponse create(@Valid @RequestBody CardRequest request) {
        return service.create(request);
    }

    
    @PutMapping("/{id}")
    public CardResponse update(@PathVariable Long id,
                               @Valid @RequestBody CardRequest request) {
        return service.update(id, request);
    }

    
    @GetMapping("/{id}")
    public CardResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    
     
    @GetMapping
    public Page<CardResponse> findAll(@RequestParam(defaultValue = "0") int page) {
        return service.findAll(page);
    }
}
