package com.nikita.fedotov.vacationcalculator.controller;

import com.nikita.fedotov.vacationcalculator.dto.VacationRequest;
import com.nikita.fedotov.vacationcalculator.dto.VacationResponse;
import com.nikita.fedotov.vacationcalculator.exception.InvalidRequestException;
import com.nikita.fedotov.vacationcalculator.service.VacationService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;


@RestController
@RequestMapping("/calculate")
public class VacationController {

    private final VacationService vacationService;

    public VacationController(VacationService vacationService) {
        this.vacationService = vacationService;
    }

    @GetMapping
    public VacationResponse calculateVacation(
            @RequestParam double averageSalary,
            @RequestParam(required = false) Integer vacationDays,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo
    ) {

        if ((vacationDays == null || vacationDays <= 0) &&
                (dateFrom == null || dateTo == null)) {
            throw new InvalidRequestException("Необходимо указать либо vacationDays, либо dateFrom и dateTo");
        }

        VacationRequest request = new VacationRequest(vacationDays, averageSalary, dateFrom, dateTo);

        return vacationService.calculateVacation(request);
    }
}
