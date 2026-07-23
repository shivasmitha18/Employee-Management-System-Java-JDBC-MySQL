class Employee {

    private int id;
    private String name;
    private double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Getter for ID
    public int getId() {
        return id;
    }

    // Getter for Name
    public String getName() {
        return name;
    }

    // Getter for Salary
    public double getSalary() {
        return salary;
    }

    // Setter for Name
    public void setName(String name) {
        this.name = name;
    }

    // Setter for Salary
    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Display Method
    public void display() {
        System.out.println("----------------------------");
        System.out.println("ID     : " + id);
        System.out.println("Name   : " + name);
        System.out.println("Salary : " + salary);
    }
}