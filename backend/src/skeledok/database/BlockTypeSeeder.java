package skeledok.database;

import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;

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
    }
}