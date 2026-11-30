package homeworks.employee;

import homeworks.employee.exception.CompanyNotFoundException;
import homeworks.employee.exception.EmployeeNotFoundException;

public class CompanyStorage {

    private Company[] companies = new Company[10];
    private int size = 0;

    public void add(Company company) {
        for (int i = 0; i < size; i++) {
            if (companies[i].getCompanyId().equals(company.getCompanyId())) {
                System.out.println("Company with ID " + company.getCompanyId() + " already axists! ");
                return;
            }
        }
        if (size == companies.length) {
            grow();
        }
        companies[size++] = company;
        System.out.println("Company successfully added!");
    }

    private void grow() {
        Company[] newCompanies = new Company[companies.length * 2];
        for (int i = 0; i < size; i++) {
            newCompanies[i] = companies[i];
        }
        companies = newCompanies;
    }

    public void printAll() {
        if (size == 0){
            System.out.println("No companies found.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println(companies[i]);
        }
    }

    public Company getById(String id)  {
        for (int i = 0; i < size; i++) {
            if (companies[i].getCompanyId().equals(id)) {
                return companies[i];
            }
        }
        return null;
    }
}

