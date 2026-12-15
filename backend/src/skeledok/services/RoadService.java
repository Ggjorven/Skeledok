package skeledok.services;

import java.util.List;
import skeledok.database.RoadRepository;
import skeledok.entities.Road;


import org.springframework.stereotype.Service;

@Service
public class RoadService {
    private final RoadRepository repository;

    public RoadService(RoadRepository repository) {
        this.repository = repository;
    }

    public List<Road> findAll() {
        return repository.findAll();
    }

    public List<Road> findById(Long id) {
        return repository.findById(Math.toIntExact(id)).stream().toList();
    }

    //Code Here
}