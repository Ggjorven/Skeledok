package skeledok.dtos;

import jakarta.validation.constraints.NotBlank;

public record UpdatePlantRequest(@NotBlank String name) {
}
