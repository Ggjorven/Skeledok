package skeledok.dtos;

import java.math.BigDecimal;

public record DimensionResponse(BigDecimal width, BigDecimal height, BigDecimal depth) {
}
