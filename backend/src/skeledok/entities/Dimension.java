package skeledok.entities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "dimension")
public class Dimension {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "dimension_id")
	private Integer mId;

	@Column(name = "width", nullable = false, precision = 10, scale = 3)
	private BigDecimal mWidth;

	@Column(name = "height", nullable = false, precision = 10, scale = 3)
	private BigDecimal mHeight;

	@Column(name = "depth", nullable = false, precision = 10, scale = 3)
	private BigDecimal mDepth;

	@OneToMany(mappedBy = "mDimension")
	private List<Building> mBuildings = new ArrayList<>();

	@OneToMany(mappedBy = "mDimension")
	private List<Road> mRoads = new ArrayList<>();

	@OneToMany(mappedBy = "mDimension")
	private List<Plant> mPlants = new ArrayList<>();

	@OneToMany(mappedBy = "mDimension")
	private List<OtherModel> mOtherModels = new ArrayList<>();

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public Integer getId() {
		return mId;
	}

	public BigDecimal getWidth() {
		return mWidth;
	}

	public void setWidth(BigDecimal width) {
		mWidth = width;
	}

	public BigDecimal getHeight() {
		return mHeight;
	}

	public void setHeight(BigDecimal height) {
		mHeight = height;
	}

	public BigDecimal getDepth() {
		return mDepth;
	}

	public void setDepth(BigDecimal depth) {
		mDepth = depth;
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
