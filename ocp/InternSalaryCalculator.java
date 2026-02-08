package ocp;

public class InternSalaryCalculator implements SalaryCalculator {
    public double calculate(Employee employee) {
        return employee.getBaseSalary() * 0.8;
    }
}
