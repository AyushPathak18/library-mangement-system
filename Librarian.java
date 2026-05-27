public class Librarian extends Person {

    private String employeeCode;

    public Librarian(int id, String name, String employeeCode) {
        super(id, name);
        this.employeeCode = employeeCode;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String code) {
        this.employeeCode = code;
    }

    @Override
    public void displayDetails() {
        System.out.println("Librarian Details");
        System.out.println("----------------------------------------");
        System.out.printf("ID            : %d%n", getId());
        System.out.printf("Name          : %s%n", getName());
        System.out.printf("Employee Code : %s%n", employeeCode);
        System.out.println("----------------------------------------");
    }
}
