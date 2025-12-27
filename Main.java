import model.Employee;
import model.Project;
import service.SchedulerService;
import service.CostAnalysisService;
import util.TimeSlot;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Create Employees
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Producer"));
        employees.add(new Employee(2, "Editor"));
        employees.add(new Employee(3, "Graphics"));
        employees.add(new Employee(4, "Colorist"));
        employees.add(new Employee(5, "Audio"));

        employees.add(new Employee(6, "Producer"));
        employees.add(new Employee(7, "Editor"));
        employees.add(new Employee(8, "Graphics"));
        employees.add(new Employee(9, "Colorist"));
        employees.add(new Employee(10, "Audio"));

        // Create Projects
        List<Project> projects = new ArrayList<>();

        projects.add(new Project(
                101,
                new TimeSlot(10, 14),
                List.of("Producer", "Editor", "Graphics", "Colorist", "Audio")
        ));

        projects.add(new Project(
                102,
                new TimeSlot(15, 19),
                List.of("Producer", "Editor", "Graphics", "Colorist", "Audio")
        ));

        // Schedule Projects
        SchedulerService scheduler = new SchedulerService();
        scheduler.scheduleProjects(employees, projects);

        // Analyze Cost & Utilization
        CostAnalysisService analysis = new CostAnalysisService();
        analysis.analyze(employees);
    }
}
