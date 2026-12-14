package sg.edu.nus.iss.APIwalkthrough20261214.exception;

public class PhotoNotFoundException extends RuntimeException {
    
    public PhotoNotFoundException(Long userId, Long photoId) {
        super("Photo " + photoId + " not found for user " + userId);
    }
}
