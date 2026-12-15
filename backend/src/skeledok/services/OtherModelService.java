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
	private final OtherModelRepository mOtherModelRepository;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public OtherModelService(OtherModelRepository repository) {
		mOtherModelRepository = repository;
	}

	public List<OtherModel> findAll() {
		return mOtherModelRepository.findAll();
	}

	public List<OtherModel> findById(Long id) {
		return mOtherModelRepository.findById(Math.toIntExact(id)).stream().toList();
	}

	// TODO: Add remaining service operations.
}
