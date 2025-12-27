package service;

import model.Employee;
import model.Project;

import java.util.List;

public class SchedulerService {

    public void scheduleProjects(List<Employee> employees, List<Project> projects) {

        for (Project project : projects) {
            System.out.println("\nScheduling Project ID: " + project.getProjectId());

            for (String skill : project.getRequiredSkills()) {

                boolean assigned = false;

                for (Employee emp : employees) {
                    if (emp.getSkill().equals(skill)
                            && emp.isAvailable(project.getTimeSlot())) {

                        emp.assign(project.getTimeSlot());
                        System.out.println("Assigned " + skill +
                                " → Employee " + emp.getId());
                        assigned = true;
                        break;
                    }
                }

                if (!assigned) {
                    System.out.println("⚠ No available employee for skill: " + skill);
                }
            }
        }
    }
}
