package skeledok.services;

import java.util.List;

import org.springframework.stereotype.Service;

import skeledok.repositories.PlantRepository;
import skeledok.entities.Plant;

@Service
public class PlantService {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final PlantRepository repository;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public PlantService(PlantRepository repository) {
		this.repository = repository;
	}

	public List<Plant> findAll() {
		return repository.findAll();
	}

	public List<Plant> findById(Long id) {
		return repository.findById(Math.toIntExact(id)).stream().toList();
	}

	// TODO: Add remaining service operations.
}
