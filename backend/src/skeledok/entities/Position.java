package skeledok.entities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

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

	@Column(name = "x", nullable = false, precision = 10, scale = 3)
	private BigDecimal mX;

	@Column(name = "y", nullable = false, precision = 10, scale = 3)
	private BigDecimal mY;

	@Column(name = "z", nullable = false, precision = 10, scale = 3)
	private BigDecimal mZ;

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

	public BigDecimal getX() {
		return mX;
	}

	public void setX(BigDecimal x) {
		mX = x;
	}

	public BigDecimal getY() {
		return mY;
	}

	public void setY(BigDecimal y) {
		mY = y;
	}

	public BigDecimal getZ() {
		return mZ;
	}

	public void setZ(BigDecimal z) {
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
