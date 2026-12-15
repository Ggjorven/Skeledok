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
	private final PlantRepository mPlantRepository;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public PlantService(PlantRepository repository) {
		mPlantRepository = repository;
	}

	public List<Plant> findAll() {
		return mPlantRepository.findAll();
	}

	public List<Plant> findById(Long id) {
		return mPlantRepository.findById(Math.toIntExact(id)).stream().toList();
	}

	// TODO: Add remaining service operations.
}
