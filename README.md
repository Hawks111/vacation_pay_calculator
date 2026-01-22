# Vacation Pay Calculator

Микросервис для расчёта отпускных.

## Стек
- Java 11
- Spring Boot 2.7.15
- Maven
- JUnit 5

## API

### GET /calculate

#### Параметры:
- `averageSalary` — средняя зарплата за 12 месяцев
- `vacationDays` — количество дней отпуска  
  **или**
- `dateFrom`, `dateTo` — период отпуска (учитываются выходные и праздники)

#### Примеры:

/calculate?averageSalary=59000&vacationDays=14

/calculate?averageSalary=59000&dateFrom=2026-06-15&dateTo=2026-06-19

/calculate?averageSalary=59000&dateFrom=2026-06-12&dateTo=2026-06-14

/calculate?averageSalary=0&vacationDays=10

/calculate?averageSalary=50000&dateFrom=2026-06-20&dateTo=2026-06-10

/calculate?averageSalary=50000

## Обработка ошибок
Используется глобальный `@RestControllerAdvice`.