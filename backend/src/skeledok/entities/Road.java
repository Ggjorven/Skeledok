package skeledok.entities;

import jakarta.persistence.*;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "road")
public class Road {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "road_id")
	private Integer mId;

	@Column(name = "road_name", nullable = false)
	private String mName;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "position_id", nullable = false, foreignKey = @ForeignKey(name = "fk_road_position"))
	private Position mPosition;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "dimension_id", nullable = false, foreignKey = @ForeignKey(name = "fk_road_dimension"))
	private Dimension mDimension;

	@Column(name = "texture_path")
	private String mTexturePath;

	@Enumerated(EnumType.STRING)
	@JdbcTypeCode(SqlTypes.NAMED_ENUM)
	@Column(name = "road_type", nullable = false, columnDefinition = "ROAD_TYPE_ENUM")
	private RoadType mRoadType;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public Integer getId() {
		return mId;
	}

	public String getName() {
		return mName;
	}

	public void setName(String name) {
		mName = name;
	}

	public Position getPosition() {
		return mPosition;
	}

	public void setPosition(Position position) {
		mPosition = position;
	}

	public Dimension getDimension() {
		return mDimension;
	}

	public void setDimension(Dimension dimension) {
		mDimension = dimension;
	}

	public String getTexturePath() {
		return mTexturePath;
	}

	public void setTexturePath(String texturePath) {
		mTexturePath = texturePath;
	}

	public RoadType getRoadType() {
		return mRoadType;
	}

	public void setRoadType(RoadType roadType) {
		mRoadType = roadType;
	}
}
