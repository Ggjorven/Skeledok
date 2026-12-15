package skeledok.entities;

import jakarta.persistence.*;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

// NOTE: One corner point of a drawn building. The sequence number keeps the points in the order they were clicked.
@Entity
@Table(
        name = "vertex",
        uniqueConstraints = @UniqueConstraint(name = "uq_vertex_building_sequence", columnNames = { "building_id", "sequence_number" })
)
public class Vertex {
    ///////////////////////////////////////////////////////////
    // Variables
    ///////////////////////////////////////////////////////////
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vertex_id")
    private Integer mId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "building_id", nullable = false, foreignKey = @ForeignKey(name = "fk_vertex_building"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Building mBuilding;

    @Column(name = "sequence_number", nullable = false)
    private Integer mSequenceNumber;

    // NOTE: Longitude and latitude in degrees.
    @Column(name = "longitude", nullable = false)
    private Double mLongitude;

    @Column(name = "latitude", nullable = false)
    private Double mLatitude;

    ///////////////////////////////////////////////////////////
    // Methods
    ///////////////////////////////////////////////////////////
    public Integer getId() {
        return mId;
    }

    public Building getBuilding() {
        return mBuilding;
    }

    public void setBuilding(Building building) {
        mBuilding = building;
    }

    public Integer getSequenceNumber() {
        return mSequenceNumber;
    }

    public void setSequenceNumber(Integer sequenceNumber) {
        mSequenceNumber = sequenceNumber;
    }

    public Double getLongitude() {
        return mLongitude;
    }

    public void setLongitude(Double longitude) {
        mLongitude = longitude;
    }

    public Double getLatitude() {
        return mLatitude;
    }

    public void setLatitude(Double latitude) {
        mLatitude = latitude;
    }
}