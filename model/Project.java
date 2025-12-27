package model;

import util.TimeSlot;
import java.util.List;

public class Project {

    private int projectId;
    private TimeSlot timeSlot;
    private List<String> requiredSkills;

    public Project(int projectId, TimeSlot timeSlot, List<String> requiredSkills) {
        this.projectId = projectId;
        this.timeSlot = timeSlot;
        this.requiredSkills = requiredSkills;
    }

    public int getProjectId() {
        return projectId;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public List<String> getRequiredSkills() {
        return requiredSkills;
    }
}
