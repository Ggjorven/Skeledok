package skeledok.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import skeledok.entities.Plant;

public interface PlantRepository extends JpaRepository<Plant, Integer> {
}
