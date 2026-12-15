package skeledok.dtos;

import jakarta.validation.constraints.NotBlank;

public record UpdateBuildingRequest(@NotBlank String name) {
}
