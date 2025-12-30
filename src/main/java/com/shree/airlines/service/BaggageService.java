package com.shree.airlines.service;

import com.shree.airlines.entity.Baggage;

import java.util.List;
import java.util.Optional;

public interface BaggageService {
    Baggage saveBaggage(Baggage baggage);
    Optional<Baggage> getBaggageById(Long baggageId);
    List<Baggage> getAllBaggages();
    void deleteBaggage(Long baggageId);
}
