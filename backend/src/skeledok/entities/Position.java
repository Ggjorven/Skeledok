package skeledok.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

// NOTE: x = longitude, y = latitude (both in degrees), z = height in meters.
@Entity
@Table(name = "position")
public class Position {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "position_id")
	private Integer mId;

	@Column(name = "x", nullable = false)
	private Double mX;

	@Column(name = "y", nullable = false)
	private Double mY;

	@Column(name = "z", nullable = false)
	private Double mZ;

	@OneToMany(mappedBy = "mPosition")
	private List<Building> mBuildings = new ArrayList<>();

	@OneToMany(mappedBy = "mPosition")
	private List<Road> mRoads = new ArrayList<>();

	@OneToMany(mappedBy = "mPosition")
	private List<Plant> mPlants = new ArrayList<>();

	@OneToMany(mappedBy = "mPosition")
	private List<OtherModel> mOtherModels = new ArrayList<>();

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public Integer getId() {
		return mId;
	}

	public Double getX() {
		return mX;
	}

	public void setX(Double x) {
		mX = x;
	}

	public Double getY() {
		return mY;
	}

	public void setY(Double y) {
		mY = y;
	}

	public Double getZ() {
		return mZ;
	}

	public void setZ(Double z) {
		mZ = z;
	}

	public List<Building> getBuildings() {
		return mBuildings;
	}

	public List<Road> getRoads() {
		return mRoads;
	}

	public List<Plant> getPlants() {
		return mPlants;
	}

	public List<OtherModel> getOtherModels() {
		return mOtherModels;
	}
}