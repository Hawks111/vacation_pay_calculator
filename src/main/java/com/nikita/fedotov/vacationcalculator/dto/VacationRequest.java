package com.nikita.fedotov.vacationcalculator.dto;

import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
public class VacationRequest {

    private double averageSalary;
    private Integer vacationDays;

    private LocalDate dateFrom;
    private LocalDate dateTo;

    public VacationRequest(Integer vacationDays, double averageSalary, LocalDate dateFrom, LocalDate dateTo) {
        this.vacationDays = vacationDays;
        this.averageSalary = averageSalary;
        this.dateFrom = dateFrom;
        this.dateTo = dateTo;
    }

    public double getAverageSalary() {
        return averageSalary;
    }

    public Integer getVacationDays() {
        return vacationDays;
    }

    public LocalDate getDateFrom() {
        return dateFrom;
    }

    public LocalDate getDateTo() {
        return dateTo;
    }

    public void setAverageSalary(double averageSalary) {
        this.averageSalary = averageSalary;
    }

    public void setVacationDays(Integer vacationDays) {
        this.vacationDays = vacationDays;
    }

    public void setDateFrom(LocalDate dateFrom) {
        this.dateFrom = dateFrom;
    }

    public void setDateTo(LocalDate dateTo) {
        this.dateTo = dateTo;
    }
}
