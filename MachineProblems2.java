class Employee { //parent class employee with name and salary
    String name;
    double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void displayInfo() { // display method for name and salary
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee { // child class manager inherits from employee and has an additional attribute department
    String department;

    public Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    @Override // display method for manager that includes department information
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
    }
}

class Developer extends Employee { // child class developer inherits from employee and has an additional attribute programmingLanguage
    String programmingLanguage;

    public Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override // display method for developer that includes programming language information
    
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Programming Language: " + programmingLanguage);
    }
}


public class MachineProblems2 {
    public static void main(String[] args) {
        Employee emp1 = new Manager("John", 50000, "Engineering");
        Employee emp2 = new Developer("Alice", 40000, "Java");

        Employee[] employees = {emp1, emp2, new Employee("Bob", 30000)}; // array of employees including a manager, developer, and a regular employee(parent class)
        for (Employee emp : employees) {
            emp.displayInfo();
        }
    }
}
