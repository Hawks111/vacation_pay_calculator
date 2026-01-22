package com.nikita.fedotov.vacationcalculator.service;

import com.nikita.fedotov.vacationcalculator.dto.VacationRequest;
import com.nikita.fedotov.vacationcalculator.dto.VacationResponse;
import com.nikita.fedotov.vacationcalculator.exception.InvalidRequestException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


class VacationServiceImplTest {

    private final VacationService vacationService = new VacationServiceImpl();

    @Test
    void testCalculateVacation_byDays() {
        VacationRequest request = new VacationRequest(14, 59000, null, null);
        VacationResponse response = vacationService.calculateVacation(request);

        assertEquals(28191.13, response.getVacationPay());
    }

    @Test
    void testCalculateVacation_byDates_excludesWeekendsAndHolidays() {
        VacationRequest request = new VacationRequest(null, 59000,
                LocalDate.of(2026, 6, 10),
                LocalDate.of(2026, 6, 16)
        );

        VacationResponse response = vacationService.calculateVacation(request);

        double expected = Math.round((59000 / 29.3) * 4 * 100.0) / 100.0;

        assertEquals(expected, response.getVacationPay());
    }

    @Test
    void testCalculateVacation_byDates_allNonWorking() {
        VacationRequest request = new VacationRequest(null, 59000,
                LocalDate.of(2026, 6, 12),
                LocalDate.of(2026, 6, 14)
        );

        VacationResponse response = vacationService.calculateVacation(request);

        assertEquals(0.0, response.getVacationPay());
    }

    @Test
    void testCalculateVacation_invalidSalary() {
        VacationRequest request = new VacationRequest(10, 0, null, null);
        assertThrows(InvalidRequestException.class, () -> vacationService.calculateVacation(request));
    }

    @Test
    void testCalculateVacation_invalidDays() {
        VacationRequest request = new VacationRequest(0, 50000, null, null);
        assertThrows(InvalidRequestException.class, () -> vacationService.calculateVacation(request));
    }

    @Test
    void testCalculateVacation_invalidDatesRange() {
        VacationRequest request = new VacationRequest(null, 59000,
                LocalDate.of(2026, 6, 20),
                LocalDate.of(2026, 6, 10)
        );

        assertThrows(IllegalArgumentException.class,
                () -> vacationService.calculateVacation(request));
    }

    @Test
    void testCalculateVacation_noInput() {
        VacationRequest request = new VacationRequest(null, 59000, null, null);

        InvalidRequestException ex = assertThrows(InvalidRequestException.class,
                () -> vacationService.calculateVacation(request));

        assertEquals("Не переданы данные для расчёта отпуска", ex.getMessage());
    }
}
