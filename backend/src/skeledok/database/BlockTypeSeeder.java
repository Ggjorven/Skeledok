package skeledok.database;

import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;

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
        System.out.println("Seeder draait!");
    }
}