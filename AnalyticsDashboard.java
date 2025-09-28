import java.util.HashSet;
import java.util.List;
import java.util.Set;


class AnalyticsDashboard {

    public Set<Employee> findInactiveUsers(List<Employee> allUsers, List<Employee> activeUsers) {

        Set<Employee> allUser = new HashSet<>(allUsers);
        Set<Employee> activeUser = new HashSet<>(activeUsers);

        allUser.removeAll(activeUsers);
        System.out.println("Difference:" + allUser);

        return new HashSet<>(allUser);
    }
}