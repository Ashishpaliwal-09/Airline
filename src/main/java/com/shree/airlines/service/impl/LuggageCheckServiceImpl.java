package com.shree.airlines.service.impl;

import com.shree.airlines.entity.LuggageCheck;
import com.shree.airlines.repository.LuggageCheckRepository;
import com.shree.airlines.service.LuggageCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LuggageCheckServiceImpl implements LuggageCheckService {

    private final LuggageCheckRepository luggageCheckRepository;

    @Autowired
    public LuggageCheckServiceImpl(LuggageCheckRepository luggageCheckRepository) {
        this.luggageCheckRepository = luggageCheckRepository;
    }

    @Override
    public LuggageCheck saveLuggageCheck(LuggageCheck luggageCheck) {
        return luggageCheckRepository.save(luggageCheck);
    }

    @Override
    public Optional<LuggageCheck> getLuggageCheckById(Long luggageCheckId) {
        return luggageCheckRepository.findById(luggageCheckId);
    }

    @Override
    public List<LuggageCheck> getAllLuggageChecks() {
        return luggageCheckRepository.findAll();
    }

    @Override
    public void deleteLuggageCheck(Long luggageCheckId) {
        luggageCheckRepository.deleteById(luggageCheckId);
    }
}
