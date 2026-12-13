package skeledok.database;

import org.springframework.data.jpa.repository.JpaRepository;
import skeledok.entities.Building;

public interface BuildingRepository extends JpaRepository<Building, Integer> {

}