package in.kenz.travelagency.payment.repository;

import in.kenz.travelagency.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
