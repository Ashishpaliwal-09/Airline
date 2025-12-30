package com.shree.airlines.service;

import com.shree.airlines.entity.LuggageCheck;

import java.util.List;
import java.util.Optional;

public interface LuggageCheckService {
    LuggageCheck saveLuggageCheck(LuggageCheck luggageCheck);
    Optional<LuggageCheck> getLuggageCheckById(Long luggageCheckId);
    List<LuggageCheck> getAllLuggageChecks();
    void deleteLuggageCheck(Long luggageCheckId);
}
