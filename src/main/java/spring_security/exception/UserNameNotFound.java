package spring_security.exception;

public class UserNameNotFound extends RuntimeException {
    public UserNameNotFound(String username) {
        super("User with UserName: " +username+ " is not found");
    }
}
