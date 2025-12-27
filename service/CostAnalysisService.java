package service;

import model.Employee;
import java.util.List;

public class CostAnalysisService {

    public void analyze(List<Employee> employees) {

        double totalRegularCost = 0;
        double totalOvertimeCost = 0;

        System.out.println("\n--- Employee Utilization Report ---");

        for (Employee emp : employees) {

            totalRegularCost += emp.getRegularHours();
            totalOvertimeCost += emp.getOvertimeHours() * 1.3;

            double utilization = (emp.getTotalHours() / 8.0) * 100;

            System.out.println("Employee " + emp.getId() +
                    " | Skill: " + emp.getSkill() +
                    " | Utilization: " + utilization + "%");
        }

        System.out.println("\n--- Cost Summary ---");
        System.out.println("Total Regular Cost: " + totalRegularCost);
        System.out.println("Total Overtime Cost: " + totalOvertimeCost);
        System.out.println("Overall Cost: " + (totalRegularCost + totalOvertimeCost));
    }
}
