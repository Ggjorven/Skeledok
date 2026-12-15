package skeledok.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import skeledok.entities.Road;

public interface RoadRepository extends JpaRepository<Road, Integer> {
}
