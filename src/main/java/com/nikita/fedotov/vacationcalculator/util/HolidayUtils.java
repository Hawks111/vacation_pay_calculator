package com.nikita.fedotov.vacationcalculator.util;

import com.nikita.fedotov.vacationcalculator.exception.InvalidRequestException;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Set;

public class HolidayUtils {

    private static final Set<LocalDate> HOLIDAYS = Set.of(
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 1, 2),
            LocalDate.of(2026, 1, 3),
            LocalDate.of(2026, 1, 4),
            LocalDate.of(2026, 1, 5),
            LocalDate.of(2026, 1, 6),
            LocalDate.of(2026, 1, 7),
            LocalDate.of(2026, 1, 8),
            LocalDate.of(2026, 2, 23),
            LocalDate.of(2026, 3, 8),
            LocalDate.of(2026, 5, 1),
            LocalDate.of(2026, 5, 9),
            LocalDate.of(2026, 6, 12),
            LocalDate.of(2026, 11, 4)
    );

    public static boolean isWeekendOrHoliday(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.SATURDAY
                || date.getDayOfWeek() == DayOfWeek.SUNDAY
                || HOLIDAYS.contains(date);
    }

    public static long countWorkingDays(LocalDate from, LocalDate to) {

        if (from.isAfter(to)) {
            throw new InvalidRequestException("Дата начала позже даты окончания");
        }

        return from.datesUntil(to.plusDays(1))
                .filter(date -> !isWeekendOrHoliday(date))
                .count();
    }
}
