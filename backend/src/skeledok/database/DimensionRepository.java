package skeledok.database;

import org.springframework.data.jpa.repository.JpaRepository;
import skeledok.entities.Dimension;

public interface DimensionRepository extends JpaRepository<Dimension, Integer> {

}