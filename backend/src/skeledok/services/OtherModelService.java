package skeledok.services;

import java.util.List;

import org.springframework.stereotype.Service;

import skeledok.repositories.OtherModelRepository;
import skeledok.entities.OtherModel;

@Service
public class OtherModelService {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final OtherModelRepository repository;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public OtherModelService(OtherModelRepository repository) {
		this.repository = repository;
	}

	public List<OtherModel> findAll() {
		return repository.findAll();
	}

	public List<OtherModel> findById(Long id) {
		return repository.findById(Math.toIntExact(id)).stream().toList();
	}

	// TODO: Add remaining service operations.
}
