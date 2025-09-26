package medical;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

class Schedule {
    private Doctor doctor;
    private Map<Date, Boolean> availability;

    // агрегация Schedule может сущ без Doctor
    public Schedule() {
        this.availability = new HashMap<>();
    }

    public void addAvailableSlot(Date date) {
        availability.put(date, true);
    }

    public void blockSlot(Date date) {
        availability.put(date, false);
    }

    public boolean isAvailable(Date date) {
        return availability.getOrDefault(date, false);
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor; // двусторонняя связь
    }

    public void displaySchedule() {
        System.out.println("Расписание ");
        for (Map.Entry<Date, Boolean> entry : availability.entrySet()) {
            System.out.println(entry.getKey() + ": " + (entry.getValue() ? "доступен" : "занят"));
        }
    }
}
