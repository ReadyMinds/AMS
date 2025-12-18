package ams.entities;

public class Subject {
    private String id;
    private String name;
    private String code;
    private String department;

    public Subject() {
    }

    public Subject(String id, String name, String code, String department) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.department = department;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
