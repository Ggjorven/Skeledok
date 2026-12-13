package skeledok.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "plants")
public class Plant {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "plant_id")
	private Integer mId;

	@Column(name = "plant_name", nullable = false)
	private String mName;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "position_id", nullable = false, foreignKey = @ForeignKey(name = "fk_plant_position"))
	private Position mPosition;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "dimension_id", nullable = false, foreignKey = @ForeignKey(name = "fk_plant_dimension"))
	private Dimension mDimension;

	@Column(name = "model_path", nullable = false)
	private String mModelPath;

	@Column(name = "texture_path")
	private String mTexturePath;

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

	public String getModelPath() {
		return mModelPath;
	}

	public void setModelPath(String modelPath) {
		mModelPath = modelPath;
	}

	public String getTexturePath() {
		return mTexturePath;
	}

	public void setTexturePath(String texturePath) {
		mTexturePath = texturePath;
	}
}
