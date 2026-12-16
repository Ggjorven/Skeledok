package skeledok.entities;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "building")
public class Building {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "building_id")
	private Integer mId;

	@Column(name = "building_name", nullable = false)
	private String mName;

	@OneToOne(optional = false, cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "position_id", nullable = false, foreignKey = @ForeignKey(name = "fk_building_position"))
	private Position mPosition;

	@OneToOne(fetch = FetchType.LAZY, optional = false, cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "dimension_id", nullable = false, foreignKey = @ForeignKey(name = "fk_building_dimension"))
	private Dimension mDimension;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "block_type_m3_id", nullable = false, foreignKey = @ForeignKey(name = "fk_building_block_type"))
	private BlockTypeM3 mBlockType;

	@Column(name = "model_path")
	private String mModelPath;

	@Column(name = "texture_path")
	private String mTexturePath;

	// NOTE: The corner points of a drawn building, always in the order they were clicked.
	@OneToMany(mappedBy = "mBuilding", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("mSequenceNumber ASC")
	private List<Vertex> mVertices = new ArrayList<>();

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

	public BlockTypeM3 getBlockType() {
		return mBlockType;
	}

	public void setBlockType(BlockTypeM3 blockType) {
		mBlockType = blockType;
	}

	public List<Vertex> getVertices() {
		return mVertices;
	}

	// NOTE: Use this instead of getVertices().add(...) so both sides of the relation stay in sync.
	public void addVertex(Vertex vertex) {
		vertex.setBuilding(this);
		mVertices.add(vertex);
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
