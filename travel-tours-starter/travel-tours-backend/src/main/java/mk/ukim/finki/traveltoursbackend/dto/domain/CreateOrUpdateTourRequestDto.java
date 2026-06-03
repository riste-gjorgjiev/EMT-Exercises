package mk.ukim.finki.traveltoursbackend.dto.domain;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;
import mk.ukim.finki.traveltoursbackend.model.domain.Tour;
import mk.ukim.finki.traveltoursbackend.model.domain.TourSchedule;
import mk.ukim.finki.traveltoursbackend.model.domain.Destination;

public record CreateOrUpdateTourRequestDto(
    String title,
    String description,
    Long destinationId,
    BigDecimal price,
    Integer capacity,
    LocalDate startDate,
    LocalDate endDate
) {
    public Tour toTour(Destination destination) {
        // TODO: Implement this.
        return null;
    }
}
