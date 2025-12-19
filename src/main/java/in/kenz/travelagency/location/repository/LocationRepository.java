package in.kenz.travelagency.location.repository;

import in.kenz.travelagency.location.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRepository extends JpaRepository<Location, Long> {
}
