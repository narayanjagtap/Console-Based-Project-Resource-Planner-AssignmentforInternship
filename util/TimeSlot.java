package util;

public class TimeSlot {

    private int startHour;
    private int endHour;

    public TimeSlot(int startHour, int endHour) {
        this.startHour = startHour;
        this.endHour = endHour;
    }

    public boolean overlaps(TimeSlot other) {
        return this.startHour < other.endHour &&
               other.startHour < this.endHour;
    }

    public int getDuration() {
        return endHour - startHour;
    }
}
