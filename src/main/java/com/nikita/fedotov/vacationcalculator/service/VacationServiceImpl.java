package com.nikita.fedotov.vacationcalculator.service;

import com.nikita.fedotov.vacationcalculator.dto.VacationRequest;
import com.nikita.fedotov.vacationcalculator.dto.VacationResponse;
import com.nikita.fedotov.vacationcalculator.exception.InvalidRequestException;
import com.nikita.fedotov.vacationcalculator.util.HolidayUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class VacationServiceImpl implements VacationService {

    private static final double WORK_DAYS_IN_MONTH = 29.3;

    @Override
    public VacationResponse calculateVacation(VacationRequest request) {

        if (request.getAverageSalary() <= 0) {
            throw new InvalidRequestException("Средняя зарплата должна быть больше 0");
        }

        int workingDays;

        if (request.getVacationDays() != null && request.getVacationDays() > 0) {
            workingDays = request.getVacationDays();
        } else if (request.getDateFrom() != null && request.getDateTo() != null) {
            workingDays = (int) HolidayUtils.countWorkingDays(request.getDateFrom(), request.getDateTo());
        } else {
            throw new InvalidRequestException("Не переданы данные для расчёта отпуска");
        }

        double rawVacationPay = (request.getAverageSalary() / WORK_DAYS_IN_MONTH) * workingDays;

        BigDecimal vacationPay = BigDecimal.valueOf(rawVacationPay)
                .setScale(2, RoundingMode.HALF_UP);

        return new VacationResponse(vacationPay.doubleValue());
    }
}
