package homeworks.employee;

import java.util.Objects;
import homeworks.employee.exception.InvalidSalaryException;

public class Employee{

    private String name;
    private String surname;
    private String employeeID;
    private int salary;
    private Company company;
    private String position;
    private EmployeeStatus status;
    private Department department;

    public Employee() {
        this.status = EmployeeStatus.ACTIVE;
    }

    public Employee(String name, String surname,
                    String employeeID, int salary,
                    Company company, String position, Department department) {

        this.name = name;
        this.surname = surname;
        this.employeeID = employeeID;
        this.salary = salary;
        this.company = company;
        this.position = position;
        this.status = EmployeeStatus.ACTIVE;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }
    public void setSurname(String surname){
        this.surname = surname;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(String employeeID){
        this.employeeID = employeeID;

    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary){

        if (salary <= 0){
            throw new InvalidSalaryException("Salary must be greater than 0.");
        }
        this.salary = salary;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company){
        this.company = company;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position){
        this.position = position;
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    public void setStatus(EmployeeStatus status) {
        this.status = status;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Department getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", employeeID='" + employeeID + '\'' +
                ", salary=" + salary +
                ", company=" + company +
                ", position='" + position + '\'' +
                ", status=" + status +
                ", department=" + department +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj){
            return true;
        }
        if (obj == null || getClass() != obj.getClass()){
            return false;
        }
        Employee employee = (Employee) obj;

        return  Objects.equals(employeeID, employee.employeeID);

    }
        @Override
        public int hashCode() {
            return Objects.hash(employeeID);
        }
}