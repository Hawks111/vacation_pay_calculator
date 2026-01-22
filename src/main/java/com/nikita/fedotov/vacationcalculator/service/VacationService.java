package com.nikita.fedotov.vacationcalculator.service;

import com.nikita.fedotov.vacationcalculator.dto.VacationRequest;
import com.nikita.fedotov.vacationcalculator.dto.VacationResponse;

public interface VacationService {
    VacationResponse calculateVacation(VacationRequest request);
}
