package skeledok.services;

import java.util.List;
import skeledok.database.OtherModelRepository;
import skeledok.entities.OtherModel;


import org.springframework.stereotype.Service;

@Service
public class OtherModelService {
    private final OtherModelRepository repository;

    public OtherModelService(OtherModelRepository repository) {
        this.repository = repository;
    }

    public List<OtherModel> findAll() {
        return repository.findAll();
    }

    public List<OtherModel> findById(Long id) {
        return repository.findById(Math.toIntExact(id)).stream().toList();
    }

    //Code Here
}