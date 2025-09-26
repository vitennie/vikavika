package medical;

import java.util.Date;

public class MedicalPortalDemo {
    public static void main(String[] args) {
        MedicalPortal portal = new MedicalPortal();

        Patient patient1 = new Patient("иван иванов", 30, "ivan@mail.com");
        Patient patient2 = new Patient("мария петрова", 25, "maria@mail.com");

        Doctor doctor1 = new Doctor("доктор смирнов", "кардиолог");
        Doctor doctor2 = new Doctor("доктор козлова", "терапевт");

        // созд расписания (агрегация)
        Schedule schedule1 = new Schedule();
        Schedule schedule2 = new Schedule();

        Date today = new Date();
        Date tomorrow = new Date(today.getTime() + 24 * 60 * 60 * 1000);

        schedule1.addAvailableSlot(today);
        schedule1.addAvailableSlot(tomorrow);
        schedule2.addAvailableSlot(today);

        // связываем врачей с расписаниями агрегация
        doctor1.setSchedule(schedule1);
        doctor2.setSchedule(schedule2);
        schedule1.setDoctor(doctor1);
        schedule2.setDoctor(doctor2);

        // добавл сущности в портал
        portal.addPatient(patient1);
        portal.addPatient(patient2);
        portal.addDoctor(doctor1);
        portal.addDoctor(doctor2);

        // созд записи на прием (ассоциация)
        Appointment appointment1 = portal.createAppointment(patient1, doctor1, today);
        Appointment appointment2 = portal.createAppointment(patient2, doctor2, today);

        System.out.println("\n демонстрация работы портала");

        if (appointment1 != null) {
            doctor1.performConsultation(patient1, "пациент здоров");
            appointment1.completeAppointment("все хорошо");
        }

        System.out.println("\n мед карта пациента ");
        patient1.getMedicalRecord().displayRecord();

        portal.displayAllPatients();
        portal.displayAllDoctors();
        portal.displayAllAppointments();

        // слабые связи
        System.out.println("\n Демонстрация слабых связей ");

        // можно работать с объектами независимо
        patient1.updateContactInfo("new_ivan@mail.com");
        System.out.println("обновленная информация: " + patient1.getInfo());

        // расписание сущ независимо от врача
        Schedule independentSchedule = new Schedule();
        independentSchedule.addAvailableSlot(tomorrow);
        independentSchedule.displaySchedule();
    }
}
