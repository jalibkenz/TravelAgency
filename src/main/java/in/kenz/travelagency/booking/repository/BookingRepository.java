package in.kenz.travelagency.booking.repository;

import in.kenz.travelagency.booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
