package ams.entities;

public class Notes {
    private String id;
    private String title;
    private String subjectId;
    private String uploadedByTeacherId;
    private String filePath;

    public Notes() {
    }

    public Notes(String id, String title, String subjectId, String uploadedByTeacherId, String filePath) {
        this.id = id;
        this.title = title;
        this.subjectId = subjectId;
        this.uploadedByTeacherId = uploadedByTeacherId;
        this.filePath = filePath;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(String subjectId) {
        this.subjectId = subjectId;
    }

    public String getUploadedByTeacherId() {
        return uploadedByTeacherId;
    }

    public void setUploadedByTeacherId(String uploadedByTeacherId) {
        this.uploadedByTeacherId = uploadedByTeacherId;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}
