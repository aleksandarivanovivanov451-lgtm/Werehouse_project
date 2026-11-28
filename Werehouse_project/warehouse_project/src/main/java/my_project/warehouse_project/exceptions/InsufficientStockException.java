package my_project.warehouse_project.exceptions;

//Конкретни бизнес изключения:
public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String message) {
        super(message);
    }
}
