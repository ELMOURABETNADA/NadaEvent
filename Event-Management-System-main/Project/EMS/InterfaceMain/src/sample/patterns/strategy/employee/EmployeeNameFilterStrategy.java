package sample.patterns.strategy.employee;

import sample.models.Employee;
import sample.patterns.strategy.FilterStrategy;

public class EmployeeNameFilterStrategy implements FilterStrategy<Employee> {
    @Override
    public boolean filter(Employee employee, String searchText) {
        if (searchText == null || searchText.isEmpty()) {
            return true;
        }
        String fullName = employee.getFname() + " " + employee.getLname();
        return fullName.toLowerCase().contains(searchText.toLowerCase());
    }
} 