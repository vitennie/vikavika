package medical;

import java.util.Date;

class Appointment implements MedicalEntity {
    private static int nextId = 1;
    private int id;
    private Patient patient;
    private Doctor doctor;
    private Date date;
    private String status; // запланирован завершен отменен

    // сл связь Appointment знает о Patient и Doctor но не управляет их жизненным циклом
    public Appointment(Patient patient, Doctor doctor, Date date) {
        this.id = nextId++;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.status = "запланирован";
    }

    // Методы характеризующие запись
    public void completeAppointment(String results) {
        this.status = "завершен";
        patient.addMedicalNote("прием " + date + ": " + results);
        System.out.println("прием #" + id + " завершен");
    }

    public void cancelAppointment() {
        this.status = "отменен";
        System.out.println("прием #" + id + " отменен");
    }

    @Override
    public String getInfo() {
        return "прием #" + id + ": " + patient.getName() + " -> " + doctor.getName() +
                ", дата: " + date + ", Статус: " + status;
    }

    public int getId() { return id; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
}


