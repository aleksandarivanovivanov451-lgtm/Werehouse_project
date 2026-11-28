package my_project.warehouse_project.enums;

//Разграничава входящите от изходящите движения (както на стоки, така и на пари)
public enum OperationType {
    INCOMING("Доставка/Приход"),
    OUTCOMING("Изписване/ Разход");

    private  final String description;

    OperationType(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return  description;

    }
}
