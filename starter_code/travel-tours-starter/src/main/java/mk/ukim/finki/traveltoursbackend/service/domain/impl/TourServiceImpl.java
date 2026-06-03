package mk.ukim.finki.traveltoursbackend.service.domain.impl;

import java.util.List;
import java.util.Optional;
import mk.ukim.finki.traveltoursbackend.model.domain.Tour;
import mk.ukim.finki.traveltoursbackend.repository.TourRepository;
import mk.ukim.finki.traveltoursbackend.service.domain.TourService;
import org.springframework.stereotype.Service;

@Service
public class TourServiceImpl implements TourService {
    private final TourRepository tourRepository;

    public TourServiceImpl(TourRepository tourRepository) {
        this.tourRepository = tourRepository;
    }

    @Override
    public List<Tour> findAll() {
        return tourRepository.findAll();
    }

    @Override
    public Optional<Tour> findById(Long id) {
        return tourRepository.findById(id);
    }

    @Override
    public Optional<Tour> findWithLockById(Long id) {
        // TODO: Implement this.
        return Optional.empty();
    }

    @Override
    public Tour create(Tour tour) {
        // TODO: Implement this.
        return null;
    }

    @Override
    public Optional<Tour> update(Long id, Tour tour) {
        // TODO: Implement this.
        return Optional.empty();
    }

    @Override
    public Optional<Tour> deleteById(Long id) {
        // TODO: Implement this.
        return Optional.empty();
    }
}
