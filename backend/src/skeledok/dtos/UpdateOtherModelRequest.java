package skeledok.dtos;

import jakarta.validation.constraints.NotBlank;

public record UpdateOtherModelRequest(@NotBlank String name) {
}
