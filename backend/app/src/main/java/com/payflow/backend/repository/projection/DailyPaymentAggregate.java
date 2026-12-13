package com.payflow.backend.repository.projection;

import java.time.LocalDate;

public interface DailyPaymentAggregate {

    LocalDate getDay();

    String getStatus();

    Long getCount();
}