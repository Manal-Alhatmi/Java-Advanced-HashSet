import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Objects;

class Employee {
    private int employeeId;
    private String name;

    public Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    @Override
    public String toString() {
        return "ID: " + employeeId + ", Name: " + name;
    }
    // An employee is equal to another if their employeeId is the same.
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Employee employee)){
            return false;
        }
        return Objects.equals(employeeId, employee.employeeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }
}

class HRSystem {

    public Set<Employee> deduplicateEmployees(List<Employee> allEmployees) {
        return new HashSet<>(allEmployees);
    }
}