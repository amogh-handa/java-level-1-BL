class Employee {
    String name;
    int id;
    int salary;

    Employee(String name, int id, int  salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    void displaydetails() {
        System.out.println("Name : " + name);
        System.out.println("Id : " + id);
        System.out.println("Salary : " + salary);
    }
}
public class EmployeeDetails {
        
    public static void main(String[] args) {
        Employee emp1 = new Employee("John Doe",100,100000);
        emp1.displaydetails(); 
    }
        
}

