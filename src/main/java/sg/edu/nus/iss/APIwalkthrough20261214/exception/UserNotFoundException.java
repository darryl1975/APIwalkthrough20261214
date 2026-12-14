package sg.edu.nus.iss.APIwalkthrough20261214.exception;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(Long id) {
        super("User not found:" + id);
    }
    
}
