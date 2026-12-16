package skeledok.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import skeledok.mappers.EntityMapper;
import skeledok.dtos.OtherModelResponse;

import skeledok.repositories.OtherModelRepository;
import skeledok.entities.OtherModel;

@Service
public class OtherModelService {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final OtherModelRepository mOtherModelRepository;
	private final EntityMapper mEntityMapper;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public OtherModelService(OtherModelRepository repository, EntityMapper entityMapper) {
		mOtherModelRepository = repository;
		mEntityMapper = entityMapper;
	}

	@Transactional(readOnly = true)
	public List<OtherModelResponse> findAll() {
		return mOtherModelRepository.findAll().stream().map(mEntityMapper::toResponse).toList();
	}

	@Transactional(readOnly = true)
	public OtherModelResponse findById(Integer id) {
		return mEntityMapper.toResponse(getEntity(id));
	}

	@Transactional
	public OtherModelResponse updateName(Integer id, String name) {
		OtherModel entity = getEntity(id);
		entity.setName(name);
		return mEntityMapper.toResponse(entity);
	}

	@Transactional
	public void delete(Integer id) {
		mOtherModelRepository.delete(getEntity(id));
	}

	///////////////////////////////////////////////////////////
	// Private methods
	///////////////////////////////////////////////////////////
	private OtherModel getEntity(Integer id) {
		return mOtherModelRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "OtherModel not found"));
	}
}
