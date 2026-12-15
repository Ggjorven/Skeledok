package skeledok.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import skeledok.entities.OtherModel;

public interface OtherModelRepository extends JpaRepository<OtherModel, Integer> {
}
