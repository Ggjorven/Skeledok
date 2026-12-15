package skeledok.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import skeledok.entities.Position;

public interface PositionRepository extends JpaRepository<Position, Integer> {

}