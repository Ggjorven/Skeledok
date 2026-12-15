package skeledok.database;

import org.springframework.data.jpa.repository.JpaRepository;
import skeledok.entities.Road;

public interface RoadRepository extends JpaRepository<Road, Integer> {
}
