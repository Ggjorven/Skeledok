package skeledok.dtos;

import jakarta.validation.constraints.NotBlank;

public record UpdateRoadRequest(@NotBlank String name) {
}
