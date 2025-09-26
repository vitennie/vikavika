package medical;

public class Patient implements MedicalEntity{
    private String name;
    private int age;
    private String contactInfo;

    private MedicalRecord medicalRecord;

    public Patient(String name, int age, String contactInfo){//kompozizciya
        this.name = name;
        this.age = age;
        this.contactInfo = contactInfo;
        this.medicalRecord=new MedicalRecord();
    }
    public void updateContactInfo(String newInfo) {
        this.contactInfo = newInfo;
        System.out.println("контактная информация обновлена для пациента: " + name);
    }

    public void addMedicalNote(String note) {
        medicalRecord.addNote(note);
    }

    @Override
    public String getInfo() {
        return "пациент: " + name + ", возраст: " + age + ", контакты: " + contactInfo;
    }

    public String getName() { return name; }
    public MedicalRecord getMedicalRecord() { return medicalRecord; }
}
