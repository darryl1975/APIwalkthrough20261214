package sg.edu.nus.iss.APIwalkthrough20261214.exception.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Payload for updating user")
public record UserUpdateRequest (
    @NotBlank String fullName,
    @NotBlank String userName,
    @NotBlank String password,
    @NotNull Boolean active
) { }
