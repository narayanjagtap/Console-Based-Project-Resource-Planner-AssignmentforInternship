package model;

import util.TimeSlot;
import java.util.ArrayList;
import java.util.List;

public class Employee {

    private int id;
    private String skill;
    private int regularHours;
    private int overtimeHours;
    private List<TimeSlot> bookedSlots;

    public Employee(int id, String skill) {
        this.id = id;
        this.skill = skill;
        this.bookedSlots = new ArrayList<>();
    }

    public boolean isAvailable(TimeSlot slot) {
        for (TimeSlot ts : bookedSlots) {
            if (ts.overlaps(slot)) {
                return false;
            }
        }
        return true;
    }

    public void assign(TimeSlot slot) {
        int hours = slot.getDuration();
        bookedSlots.add(slot);

        if (regularHours + hours <= 8) {
            regularHours += hours;
        } else {
            int extra = (regularHours + hours) - 8;
            overtimeHours += extra;
            regularHours = 8;
        }
    }

    public int getId() {
        return id;
    }

    public String getSkill() {
        return skill;
    }

    public int getRegularHours() {
        return regularHours;
    }

    public int getOvertimeHours() {
        return overtimeHours;
    }

    public int getTotalHours() {
        return regularHours + overtimeHours;
    }
}
