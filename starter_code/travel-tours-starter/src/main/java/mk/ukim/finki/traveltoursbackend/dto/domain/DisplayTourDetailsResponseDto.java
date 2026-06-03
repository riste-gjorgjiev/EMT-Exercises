package mk.ukim.finki.traveltoursbackend.dto.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import mk.ukim.finki.traveltoursbackend.model.domain.Tour;

public record DisplayTourDetailsResponseDto(
    Long id,
    String title,
    String description,
    DisplayDestinationResponseDto destination,
    BigDecimal price,
    Integer capacity,
    LocalDate startDate,
    LocalDate endDate,
    Long durationInDays
) {
    public static DisplayTourDetailsResponseDto from(Tour tour) {
        // TODO: Implement this.
        return null;
    }
}
