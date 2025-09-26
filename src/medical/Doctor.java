package medical;

import java.util.Date;

class Doctor implements MedicalEntity {
    private String name;
    private String specialization;

    // агрегация Schedule может существовать независимо от Doctor
    private Schedule schedule;

    public Doctor(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    // установка расписания (агрегация)
    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }

    public boolean isAvailable(Date date) {
        return schedule != null && schedule.isAvailable(date);
    }

    public void performConsultation(Patient patient, String notes) {
        System.out.println("доктор " + name + " проводит консультацию с " + patient.getName());
        patient.addMedicalNote("консультация у " + specialization + ": " + notes);
    }

    @Override
    public String getInfo() {
        return "жоктор: " + name + ", специализация: " + specialization ;
    }
    public String getName() { return name; }
    public Schedule getSchedule() { return schedule; }
}