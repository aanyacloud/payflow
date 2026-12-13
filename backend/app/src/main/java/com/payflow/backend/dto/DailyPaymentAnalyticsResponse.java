
package com.payflow.backend.dto;

import java.io.Serializable;
import java.time.LocalDate;

public record DailyPaymentAnalyticsResponse(
        LocalDate day,
        long pending,
        long processing,
        long success,
        long failed,
        long total
) implements Serializable {

    private static final long serialVersionUID = 1L;
}
