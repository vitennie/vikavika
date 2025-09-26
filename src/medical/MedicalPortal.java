package medical;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MedicalPortal {
    // агрегация: MedicalPortal содержит коллекции объектов, но не управляет их жизненным циклом
    private List<Patient> patients;
    private List<Doctor> doctors;
    private List<Appointment> appointments;

    public MedicalPortal() {
        this.patients = new ArrayList<>();
        this.doctors = new ArrayList<>();
        this.appointments = new ArrayList<>();
    }

    public void addPatient(Patient patient) {
        patients.add(patient);
        System.out.println("пациент добавлен: " + patient.getInfo());
    }

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
        System.out.println("доктор добавлен: " + doctor.getInfo());
    }

    public Appointment createAppointment(Patient patient, Doctor doctor, Date date) {
        if (!doctor.isAvailable(date)) {
            System.out.println("доктор не доступен в указанное время");
            return null;
        }

        Appointment appointment = new Appointment(patient, doctor, date);
        appointments.add(appointment);
        doctor.getSchedule().blockSlot(date);

        System.out.println("создана запись: " + appointment.getInfo());
        return appointment;
    }
    public void displayAllPatients() {
        System.out.println("\n все пациенты ");
        for (Patient patient : patients) {
            System.out.println(patient.getInfo());
        }
    }

    public void displayAllDoctors() {
        System.out.println("\n все доктора ");
        for (Doctor doctor : doctors) {
            System.out.println(doctor.getInfo());
        }
    }

    public void displayAllAppointments() {
        System.out.println("\n все записи");
        for (Appointment appointment : appointments) {
            System.out.println(appointment.getInfo());
        }
    }
}
