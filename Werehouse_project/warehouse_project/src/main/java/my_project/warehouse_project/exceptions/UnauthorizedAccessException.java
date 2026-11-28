package my_project.warehouse_project.exceptions;

// Хвърля се при опит за действие без нужната роля (права)
public class UnauthorizedAccessException extends RuntimeException {
    public UnauthorizedAccessException(String message) {
        super(message);
    }
}
