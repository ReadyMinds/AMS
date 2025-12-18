package ams.entities;

public class LabWork {
    private String id;
    private String subjectId;
    private String title;
    private String submittedByStudentId;
    private String filePath;

    public LabWork() {
    }

    public LabWork(String id, String subjectId, String title, String submittedByStudentId, String filePath) {
        this.id = id;
        this.subjectId = subjectId;
        this.title = title;
        this.submittedByStudentId = submittedByStudentId;
        this.filePath = filePath;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(String subjectId) {
        this.subjectId = subjectId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubmittedByStudentId() {
        return submittedByStudentId;
    }

    public void setSubmittedByStudentId(String submittedByStudentId) {
        this.submittedByStudentId = submittedByStudentId;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}
