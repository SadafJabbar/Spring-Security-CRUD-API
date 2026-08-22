package spring_security.exception;

public class UserNotFound extends RuntimeException {
    public UserNotFound(Long id) {
        super("Record with id: " +id+ " id not found.");
    }
}
