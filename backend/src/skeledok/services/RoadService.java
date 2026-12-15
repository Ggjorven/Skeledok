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
	private final RoadRepository mRoadRepository;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public RoadService(RoadRepository repository) {
		mRoadRepository = repository;
	}

	public List<Road> findAll() {
		return mRoadRepository.findAll();
	}

	public List<Road> findById(Long id) {
		return mRoadRepository.findById(Math.toIntExact(id)).stream().toList();
	}

	// TODO: Add remaining service operations.
}
