package in.kenz.travelagency.tourpackage.repository;

import in.kenz.travelagency.paymentpolicy.entity.PaymentPolicy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourPackageRepository extends JpaRepository<PaymentPolicy, Long> {
}
