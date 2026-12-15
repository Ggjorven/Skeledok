package skeledok.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import skeledok.entities.Dimension;

public interface DimensionRepository extends JpaRepository<Dimension, Integer> {

}