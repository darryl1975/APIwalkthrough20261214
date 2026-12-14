package sg.edu.nus.iss.APIwalkthrough20261214.exception.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Payload for creating new user")
public record UserCreateRequest (
    @NotBlank @Schema(example = "Darryl Ng") String fullName,
    @NotBlank @Schema(example = "darrylng") String userName,
    @NotBlank @Schema(example = "S3cr3t!pw") String password,
    @NotNull @Schema(example = "true") Boolean active
) { }
