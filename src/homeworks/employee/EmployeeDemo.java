package homeworks.employee;

import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeNotFoundException;
import homeworks.employee.exception.InvalidSalaryException;

import java.util.Locale;
import java.util.Scanner;

public class EmployeeDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        EmployeeStorage employeeStorage = new EmployeeStorage();
        CompanyStorage companyStorage = new CompanyStorage();

        while (true){
            System.out.println("Please input 0 for EXIT");
            System.out.println("Please input 1 for ADD EMPLOYEE");
            System.out.println("Please input 2 for PRINT ALL EMPLOYEES");
            System.out.println("Please input 3 for SEARCH EMPLOYEE BY ID");
            System.out.println("Please input 4 for SEARCH EMPLOYEES BY COMPANY NAME");
            System.out.println("Please input 5 for ADD COMPANY");
            System.out.println("Please input 6 for PRINT ALL COMPANIES");
            System.out.println("Please input 7 for SEARCH COMPANY BY ID");
            System.out.println("Please input 8 for PRINT EMPLOYEES BY COMPANY ID");
            System.out.println("Please input 9 for  CHANGE EMPLOYEE COMPANY");
            System.out.println("Please input 10 for PRINT EMPLOYEE COMPANY");
            System.out.println("Please input 11 for CHANGE EMPLOYEE STATUS");
            System.out.println("Please input 12 for SEARCH EMPLOYEE BY STATUS");
            System.out.println("Please input 13 for SEARCH EMPLOYEE BY DEPARTMENT");
            System.out.println("Please input 14 for CHANGE EMPLOYEE SALARY");
            System.out.println("Please input 15 for PRINT AVAILABLE STATUSES");
            System.out.println("Please input 16 for PRINT AVAILABLE DEPARTMENTS");

            System.out.println("input:" );

            if (!scanner.hasNextInt()){
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
                continue;
            }
            int command = scanner.nextInt();
            scanner.nextLine();

            switch (command) {
                case 0:
                    System.out.println("Program finished: ");
                    return;
                case 1:
                    System.out.println("Please input employee name:");
                    String name = scanner.nextLine();

                    System.out.println("Please input employee surname");
                    String surname = scanner.nextLine();

                    System.out.println("Please input employee ID:");
                    String employeeID = scanner.nextLine();

                    System.out.println("Please input employee salary:");
                    int salary = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Please input employee position:");
                    String position = scanner.nextLine();

                    System.out.println("Please input company ID:");
                    String companyId = scanner.nextLine();

                    System.out.println("Please input departments:");
                    System.out.println("ENGINEERING, HR, SALES, MARKETING, FINANCE, SUPPORT");

                    String departmentInput = scanner.nextLine();

                    Department department = Department.valueOf(departmentInput.trim().toUpperCase(Locale.ROOT));

                    Company company = companyStorage.getById(companyId);

                    if (company == null) {
                        System.out.println("Company with ID " + companyId + " not found.");
                        System.out.println("Please add the company first.");
                        break;
                    }

                    Employee employee = new Employee(name, surname, employeeID, salary, company, position, department);

                    try {
                        employeeStorage.addEmployee(employee);
                    } catch (DuplicateEmployeeException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;


                case 2:
                    employeeStorage.printAll();
                    break;

                case 3:
                    System.out.println("Please input ID:");
                    String searchID = scanner.nextLine();
                    try {
                        Employee result = employeeStorage.searchById(searchID);

                        System.out.println("Employee found:");
                        System.out.println(result);
                    } catch (EmployeeNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Please input company name:");
                    String companyName = scanner.nextLine();
                    employeeStorage.searchByCompany(companyName);

                    break;

                case 5:
                    System.out.println("Please input company ID:");
                    String newCompanyId = scanner.nextLine();

                    System.out.println("Please input company name:");
                    String newCompanyName = scanner.nextLine();

                    System.out.println("Please input company industry:");
                    String industry = scanner.nextLine();

                    System.out.println("Please input company country:");
                    String country = scanner.nextLine();

                    Company company1 = new Company(newCompanyId, newCompanyName, industry, country);

                    companyStorage.add(company1);
                    break;

                case 6:
                    companyStorage.printAll();
                    break;

                case 7: {
                    System.out.println("Please input company ID:");
                    String searchCompanyId = scanner.nextLine();

                    Company foundCompany = companyStorage.getById(searchCompanyId);

                    if (foundCompany != null) {
                        System.out.println("Company found:");
                        System.out.println(foundCompany);
                    } else {
                        System.out.println("Company noot found.");
                    }
                    break;
                }

                case 8: {
                    System.out.println("Please input company ID:");
                    String companyIdForEmployees = scanner.nextLine();

                    Company company2 = companyStorage.getById(companyIdForEmployees);

                    if (company2 == null) {
                        System.out.println("Company not found.");
                    } else {
                        System.out.println("Company: " + company2.getName());
                        System.out.println("Employees:");
                        employeeStorage.printByCompanyId(companyIdForEmployees);
                    }

                    break;

                }
                case 9: {
                    System.out.println("Please input employee ID:");
                    String id = scanner.nextLine();

                    try {
                        Employee emp = employeeStorage.searchById(id);

                        System.out.println("Current company: " + emp.getCompany().getName());

                        System.out.println("Please input new company ID:");
                        String CompanyId = scanner.nextLine();

                        Company newCompany = companyStorage.getById(CompanyId);
                        if (newCompany == null) {
                            System.out.println("Company not found!");
                            break;
                        }
                        emp.setCompany(newCompany);
                        System.out.println("Employee company successfully changed!");
                    } catch (EmployeeNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }

                case 10: {
                    System.out.println("Please input employee ID:");
                    String Id = scanner.nextLine();

                    try {
                        Employee emp = employeeStorage.searchById(Id);

                        System.out.println("Employee company:");;
                        System.out.println(emp.getCompany());
                    }catch (EmployeeNotFoundException e){
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }

                case 11: {
                    System.out.println("Please input employee ID:");
                    String id = scanner.nextLine();

                    try {
                        Employee emp = employeeStorage.searchById(id);

                        System.out.println("Current new status: " + emp.getStatus());

                        System.out.println("Available statuses:");
                        for (EmployeeStatus status : EmployeeStatus.values()) {
                            System.out.println(status);
                        }
                        System.out.println("Enter new status:");
                        String newStatus = scanner.nextLine();

                        try {
                            EmployeeStatus status = EmployeeStatus.valueOf(newStatus.toUpperCase(Locale.ROOT));
                            emp.setStatus(status);

                            System.out.println("Employe status successfully updeted!");
                        }catch (IllegalArgumentException e){
                            System.out.println("Invalid employee status!");
                        }
                    }catch (EmployeeNotFoundException e){
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }
                case 12:{
                    System.out.println("Please input employee status:");
                    System.out.println("ACTIVE, ON_LEAVE, INACTIVE, FIRED");

                    String statusInput = scanner.nextLine();

                    try {
                        EmployeeStatus status = EmployeeStatus.valueOf(statusInput.toUpperCase(Locale.ROOT));

                        employeeStorage.searchByStatus(status);
                    }catch (IllegalArgumentException e) {
                        System.out.println("Invalid employee status!");
                    }
                    break;
            }

                case 13: {
                    System.out.println("Please input company Id:");
                    String countCompanyId = scanner.nextLine();

                    Company countCompany = companyStorage.getById(countCompanyId);

                    if (countCompany == null) {
                        System.out.println("Company not found!");
                    } else {
                        int count = employeeStorage.countEmployeesByCompany(countCompanyId);
                        System.out.println("Number of employees in " + countCompany.getName() + ": " + count);
                    }
                    break;
                }

                default:
                    System.out.println("Invalid comand! Please try again");
                    break;

                case 14: {
                    System.out.println("Please input employee ID:");
                    String id = scanner.nextLine();

                    try {
                        Employee emp = employeeStorage.searchById(id);

                        System.out.println("Current salary: " + emp.getSalary());

                        System.out.println("Enter new salary:");
                        int newSalary = scanner.nextInt();
                        scanner.nextLine();

                        emp.setSalary(newSalary);

                        System.out.println("Salary successfully updated!");
                    } catch (EmployeeNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (InvalidSalaryException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }

                    case 15: {
                        System.out.println("Available Employee Statuses:");

                        for (EmployeeStatus status : EmployeeStatus.values()) {
                            System.out.println(status);

                        }
                        break;
                    }
                case 16:{
                    System.out.println("Available Departments:");

                    for (Department department1 : Department.values()) {
                        System.out.println(department1);
                    }
                    break;
                }
            }

        }
    }
}
