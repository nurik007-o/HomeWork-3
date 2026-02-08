package ocp;

public class ContractSalaryCalculator implements SalaryCalculator {
    public double calculate(Employee employee) {
        return employee.getBaseSalary() * 1.1;
    }
}
