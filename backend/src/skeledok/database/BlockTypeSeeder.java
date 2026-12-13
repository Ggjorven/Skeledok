package skeledok.database;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import skeledok.core.Logger;
import skeledok.entities.BlockTypeM2;
import skeledok.entities.BlockTypeM3;
import skeledok.entities.PersonType;

@Component
public class BlockTypeSeeder implements CommandLineRunner {
    ///////////////////////////////////////////////////////////
    // Variables
    ///////////////////////////////////////////////////////////
    private final BlockTypeM3Repository mBlockTypeM3Repository;
    private final BlockTypeM2Repository mBlockTypeM2Repository;

    ///////////////////////////////////////////////////////////
    // Methods
    ///////////////////////////////////////////////////////////
    public BlockTypeSeeder(BlockTypeM3Repository blockTypeM3Repository, BlockTypeM2Repository blockTypeM2Repository) {
        mBlockTypeM3Repository = blockTypeM3Repository;
        mBlockTypeM2Repository = blockTypeM2Repository;
    }

    @Override
    public void run(String... args) {
        seedBlockTypesM3();
        seedBlockTypesM2();
    }

    ///////////////////////////////////////////////////////////
    // Private methods
    ///////////////////////////////////////////////////////////
    private void seedBlockTypesM3() {
        if (mBlockTypeM3Repository.count() > 0) {
            Logger.info("Table block_type_m3 is not empty, skipping seed.");
            return;
        }
        Logger.info("Seeding block_type_m3.");

        saveBlockTypeM3("Vrijstaand huis", "500", "0.12", 0.005, PersonType.RESIDENT, 4);
        saveBlockTypeM3("Rijtjeswoning", "400", "0.08", 0.01, PersonType.RESIDENT, 6);
        saveBlockTypeM3("Appartement", "300", "0.12", 0.006, PersonType.RESIDENT, 5);
        saveBlockTypeM3("Bedrijfsgebouw", "200", "0.15", 0.018, PersonType.EMPLOYEE, 2);
    }

    private void seedBlockTypesM2() {
        if (mBlockTypeM2Repository.count() > 0) {
            Logger.info("Table block_type_m2 is not empty, skipping seed.");
            return;
        }
        Logger.info("Seeding block_type_m2.");

        saveBlockTypeM2("Park/groen", "150", "0", 10);
        saveBlockTypeM2("Wegen", "100", "0.05", 8);
        saveBlockTypeM2("Parkeerplaatsen", "100", "0.1", 6);
        saveBlockTypeM2("Parkeerplaatsen overdekt", "1500", "0.15", 10);
    }

    private void saveBlockTypeM3(String name, String costPrice, String revenue, Double personsPerUnit, PersonType personType, Integer livabilityScore) {
        BlockTypeM3 blockType = new BlockTypeM3();

        blockType.setName(name);
        blockType.setCostPrice(new BigDecimal(costPrice));
        blockType.setRevenue(new BigDecimal(revenue));
        blockType.setPersonsPerUnit(personsPerUnit);
        blockType.setPersonType(personType);
        blockType.setLivabilityScore(livabilityScore);

        mBlockTypeM3Repository.save(blockType);
    }

    private void saveBlockTypeM2(String name, String costPrice, String revenue, Integer livabilityScore) {
        BlockTypeM2 blockType = new BlockTypeM2();

        blockType.setName(name);
        blockType.setCostPrice(new BigDecimal(costPrice));
        blockType.setRevenue(new BigDecimal(revenue));
        blockType.setLivabilityScore(livabilityScore);

        mBlockTypeM2Repository.save(blockType);
    }
}