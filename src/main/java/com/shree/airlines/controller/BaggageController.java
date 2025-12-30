package com.shree.airlines.controller;

import com.shree.airlines.entity.Baggage;
import com.shree.airlines.service.BaggageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/baggage")
public class BaggageController {

    private final BaggageService baggageService;

    @Autowired
    public BaggageController(BaggageService baggageService) {
        this.baggageService = baggageService;
    }

    @PostMapping
    public ResponseEntity<Baggage> createBaggage(@RequestBody Baggage baggage) {
        Baggage savedBaggage = baggageService.saveBaggage(baggage);
        return new ResponseEntity<>(savedBaggage, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Baggage> getBaggageById(@PathVariable Long id) {
        Optional<Baggage> baggage = baggageService.getBaggageById(id);
        return baggage.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Baggage>> getAllBaggages() {
        return ResponseEntity.ok(baggageService.getAllBaggages());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBaggage(@PathVariable Long id) {
        baggageService.deleteBaggage(id);
        return ResponseEntity.noContent().build();
    }
}
