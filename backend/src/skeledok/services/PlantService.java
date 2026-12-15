package skeledok.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import skeledok.mappers.EntityMapper;
import skeledok.dtos.PlantResponse;

import skeledok.repositories.PlantRepository;
import skeledok.entities.Plant;

@Service
public class PlantService {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final PlantRepository mPlantRepository;
	private final EntityMapper mEntityMapper;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public PlantService(PlantRepository repository, EntityMapper entityMapper) {
		mPlantRepository = repository;
		mEntityMapper = entityMapper;
	}

	@Transactional(readOnly = true)
	public List<PlantResponse> findAll() {
		return mPlantRepository.findAll().stream().map(mEntityMapper::toResponse).toList();
	}

	@Transactional(readOnly = true)
	public PlantResponse findById(Integer id) {
		return mEntityMapper.toResponse(getEntity(id));
	}

	@Transactional
	public PlantResponse updateName(Integer id, String name) {
		Plant entity = getEntity(id);
		entity.setName(name);
		return mEntityMapper.toResponse(entity);
	}

	@Transactional
	public void delete(Integer id) {
		mPlantRepository.delete(getEntity(id));
	}

	///////////////////////////////////////////////////////////
	// Private methods
	///////////////////////////////////////////////////////////
	private Plant getEntity(Integer id) {
		return mPlantRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Plant not found"));
	}
}
