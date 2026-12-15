package skeledok.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import skeledok.mappers.EntityMapper;
import skeledok.dtos.RoadResponse;

import skeledok.repositories.RoadRepository;
import skeledok.entities.Road;

@Service
public class RoadService {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final RoadRepository mRoadRepository;
	private final EntityMapper mEntityMapper;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public RoadService(RoadRepository repository, EntityMapper entityMapper) {
		mRoadRepository = repository;
		mEntityMapper = entityMapper;
	}

	@Transactional(readOnly = true)
	public List<RoadResponse> findAll() {
		return mRoadRepository.findAll().stream().map(mEntityMapper::toResponse).toList();
	}

	@Transactional(readOnly = true)
	public RoadResponse findById(Integer id) {
		return mEntityMapper.toResponse(getEntity(id));
	}

	@Transactional
	public RoadResponse updateName(Integer id, String name) {
		Road entity = getEntity(id);
		entity.setName(name);
		return mEntityMapper.toResponse(entity);
	}

	@Transactional
	public void delete(Integer id) {
		mRoadRepository.delete(getEntity(id));
	}

	///////////////////////////////////////////////////////////
	// Private methods
	///////////////////////////////////////////////////////////
	private Road getEntity(Integer id) {
		return mRoadRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Road not found"));
	}
}
