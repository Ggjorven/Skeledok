package skeledok.entities;

import java.math.BigDecimal;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

// NOTE: Building block types that are calculated per m2 (E-H in the key figures Excel).
@Entity
@Table(name = "block_type_m2")
public class BlockTypeM2 {
    ///////////////////////////////////////////////////////////
    // Variables
    ///////////////////////////////////////////////////////////
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "block_type_m2_id")
    private Integer mId;

    // NOTE: Letter from the key figures Excel (A-H). Stable key, unlike the display name.
    @Column(name = "code", nullable = false, unique = true, length = 1)
    private String mCode;

    @Column(name = "name", nullable = false, unique = true)
    private String mName;

    // TODO: Unit not confirmed yet, probably euro per m2. See the Excel.
    @Column(name = "cost_price", nullable = false, precision = 10, scale = 3)
    private BigDecimal mCostPrice;

    // NOTE: Revenue as a fraction of the costs, 0.12 = 12%.
    @Column(name = "revenue", nullable = false, precision = 6, scale = 4)
    private BigDecimal mRevenue;

    @Min(1)
    @Max(10)
    @Column(name = "livability_score", nullable = false)
    private Integer mLivabilityScore;

    ///////////////////////////////////////////////////////////
    // Methods
    ///////////////////////////////////////////////////////////
    public Integer getId() {
        return mId;
    }

    public String getCode() {
        return mCode;
    }

    public void setCode(String code) {
        mCode = code;
    }

    public String getName() {
        return mName;
    }

    public void setName(String name) {
        mName = name;
    }

    public BigDecimal getCostPrice() {
        return mCostPrice;
    }

    public void setCostPrice(BigDecimal costPrice) {
        mCostPrice = costPrice;
    }

    public BigDecimal getRevenue() {
        return mRevenue;
    }

    public void setRevenue(BigDecimal revenue) {
        mRevenue = revenue;
    }

    public Integer getLivabilityScore() {
        return mLivabilityScore;
    }

    public void setLivabilityScore(Integer livabilityScore) {
        mLivabilityScore = livabilityScore;
    }
}