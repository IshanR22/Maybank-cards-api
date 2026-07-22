package com.maybank.cards.card;

import com.maybank.cards.card.dto.CardRequest;
import com.maybank.cards.card.dto.CardResponse;
import com.maybank.cards.exception.NotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;


@Service
public class CardService {

    
    public static final int PAGE_SIZE = 10;

    private final CardRepository repository;

    public CardService(CardRepository repository) {
        this.repository = repository;
    }

    
    @Transactional
    public CardResponse create(CardRequest request) {
        if (repository.existsByCardNumber(request.cardNumber())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Card number already exists");
        }
        Card card = new Card();
        apply(card, request);
        return CardResponse.from(repository.save(card));
    }

   
    @Transactional
    public CardResponse update(Long id, CardRequest request) {
        Card card = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Card " + id + " not found"));
        apply(card, request);
        return CardResponse.from(repository.save(card));
    }

    
    @Transactional(readOnly = true)
    public CardResponse findById(Long id) {
        return repository.findById(id)
                .map(CardResponse::from)
                .orElseThrow(() -> new NotFoundException("Card " + id + " not found"));
    }

    
    @Transactional(readOnly = true)
    public Page<CardResponse> findAll(int page) {
        return repository
                .findAll(PageRequest.of(page, PAGE_SIZE, Sort.by("id").ascending()))
                .map(CardResponse::from);
    }

    private void apply(Card card, CardRequest request) {
        card.setCardNumber(request.cardNumber());
        card.setCardholderName(request.cardholderName());
        card.setCardType(request.cardType());
        card.setCreditLimit(request.creditLimit());
        if (request.status() != null) {
            card.setStatus(request.status());
        }
    }
}
