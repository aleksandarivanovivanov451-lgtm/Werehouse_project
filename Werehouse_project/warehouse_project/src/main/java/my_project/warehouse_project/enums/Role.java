package my_project.warehouse_project.enums;

//Дефинира ролите и правата за достъп в системата
public enum Role {
    ADMIN("Администратор"),
    OPERATOR("Складов оператор"),
    MANAGER("Мениджър");

    private final String displayname;

    Role(String displayname){
        this.displayname=displayname;
    }

    @Override
    public String toString() {
        return displayname;
    }
}
