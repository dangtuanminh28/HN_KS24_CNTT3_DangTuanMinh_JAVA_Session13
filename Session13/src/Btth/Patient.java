package Btth;

public class Patient {
    private String id;
    private String name;
    private int age;
    private String sex;
    private String pathology;
    public Patient(String id, String name, int age, String sex, String pathology) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.pathology = pathology;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) { this.id = id; }
}
