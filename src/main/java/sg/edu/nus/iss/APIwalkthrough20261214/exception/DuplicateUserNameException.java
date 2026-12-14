package sg.edu.nus.iss.APIwalkthrough20261214.exception;

public class DuplicateUserNameException extends RuntimeException{
    
    public DuplicateUserNameException(String userName) {
        super("Username already exists:" + userName);
    }
}
