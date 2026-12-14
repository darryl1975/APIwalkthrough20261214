package sg.edu.nus.iss.APIwalkthrough20261214.exception;

public class InvalidPhotoException extends RuntimeException{
    
    public InvalidPhotoException(String message) {
        super(message);
    }
}
