package TD.Pressing.Repositories;

import TD.Pressing.Entities.Payement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PayementRepository extends JpaRepository<Payement,Long> {
}
