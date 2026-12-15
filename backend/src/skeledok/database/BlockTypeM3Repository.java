package skeledok.database;

import org.springframework.data.jpa.repository.JpaRepository;
import skeledok.entities.BlockTypeM3;

import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BlockTypeM3Repository extends JpaRepository<BlockTypeM3, Integer> {
    @Query("SELECT b FROM BlockTypeM3 b WHERE b.mName = :name")
    Optional<BlockTypeM3> findByName(@Param("name") String name);
}