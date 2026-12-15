package skeledok.services;

import java.util.List;

import org.springframework.stereotype.Service;

import skeledok.repositories.RoadRepository;
import skeledok.entities.Road;

@Service
public class RoadService {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final RoadRepository repository;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public RoadService(RoadRepository repository) {
		this.repository = repository;
	}

	public List<Road> findAll() {
		return repository.findAll();
	}

	public List<Road> findById(Long id) {
		return repository.findById(Math.toIntExact(id)).stream().toList();
	}

	// TODO: Add remaining service operations.
}
