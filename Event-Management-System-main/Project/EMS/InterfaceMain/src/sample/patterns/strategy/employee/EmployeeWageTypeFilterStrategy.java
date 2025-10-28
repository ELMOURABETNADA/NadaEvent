package sample.patterns.strategy.employee;

import sample.models.Employee;
import sample.patterns.strategy.FilterStrategy;

public class EmployeeWageTypeFilterStrategy implements FilterStrategy<Employee> {
    @Override
    public boolean filter(Employee employee, String searchText) {
        if (searchText == null || searchText.isEmpty()) {
            return true;
        }
        return employee.getWage_type().toLowerCase().contains(searchText.toLowerCase());
    }
} 