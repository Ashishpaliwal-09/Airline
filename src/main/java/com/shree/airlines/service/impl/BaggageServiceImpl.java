package com.shree.airlines.service.impl;

import com.shree.airlines.entity.Baggage;
import com.shree.airlines.repository.BaggageRepository;
import com.shree.airlines.service.BaggageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BaggageServiceImpl implements BaggageService {

    private final BaggageRepository baggageRepository;

    @Autowired
    public BaggageServiceImpl(BaggageRepository baggageRepository) {
        this.baggageRepository = baggageRepository;
    }

    @Override
    public Baggage saveBaggage(Baggage baggage) {
        return baggageRepository.save(baggage);
    }

    @Override
    public Optional<Baggage> getBaggageById(Long baggageId) {
        return baggageRepository.findById(baggageId);
    }

    @Override
    public List<Baggage> getAllBaggages() {
        return baggageRepository.findAll();
    }

    @Override
    public void deleteBaggage(Long baggageId) {
        baggageRepository.deleteById(baggageId);
    }
}
