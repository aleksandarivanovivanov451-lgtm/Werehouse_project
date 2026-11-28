package my_project.warehouse_project.exceptions;

//Базов клас за всички грешки в системата:
public class WarehouseException extends RuntimeException {
    public WarehouseException(String message)
    {
        super(message);
    }
}
