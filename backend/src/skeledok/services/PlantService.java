package skeledok.services;

import java.util.List;
import skeledok.database.PlantRepository;
import skeledok.entities.Plant;


import org.springframework.stereotype.Service;

@Service
public class PlantService {
    private final PlantRepository repository;

    public PlantService(PlantRepository repository) {
        this.repository = repository;
    }

    public List<Plant> findAll() {
        return repository.findAll();
    }

    public List<Plant> findById(Long id) {
        return repository.findById(Math.toIntExact(id)).stream().toList();
    }

    //Code Here
}