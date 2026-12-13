package skeledok.database;

import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;

import java.math.BigDecimal;

import skeledok.entities.BlockTypeM3;
import skeledok.entities.PersonType;

import skeledok.core.Logger;

@Component
public class BlockTypeSeeder implements CommandLineRunner {
    ///////////////////////////////////////////////////////////
    // Variables
    ///////////////////////////////////////////////////////////
    private final BlockTypeM3Repository mBlockTypeM3Repository;

    ///////////////////////////////////////////////////////////
    // Methods
    ///////////////////////////////////////////////////////////
    public BlockTypeSeeder(BlockTypeM3Repository blockTypeM3Repository) {
        mBlockTypeM3Repository = blockTypeM3Repository;
    }

    @Override
    public void run(String... args) {
        if (mBlockTypeM3Repository.count() > 0) {
            Logger.info("Table is not empty!");
            return;
        }
        Logger.info("Table is empty.");

        BlockTypeM3 blockTypeM3 = new BlockTypeM3();

        blockTypeM3.setName("Vrijstaand huis");
        blockTypeM3.setCostPrice(new BigDecimal("500"));
        blockTypeM3.setRevenue(new BigDecimal("0.12"));
        blockTypeM3.setPersonsPerUnit(0.005);
        blockTypeM3.setPersonType(PersonType.RESIDENT);
        blockTypeM3.setLivabilityScore(4);

        mBlockTypeM3Repository.save(blockTypeM3);

    }
}