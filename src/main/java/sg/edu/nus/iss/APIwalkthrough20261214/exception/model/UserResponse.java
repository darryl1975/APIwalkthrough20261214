package sg.edu.nus.iss.APIwalkthrough20261214.exception.model;

import io.swagger.v3.oas.annotations.media.Schema;
import sg.edu.nus.iss.APIwalkthrough20261214.domain.User;

@Schema(description = "user with no password returned")
public record UserResponse (
        Long id,
        String fullName, 
        String userName,
        boolean active
) { 

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getFullName(), user.getUserName(), user.isActive());
    }
}
