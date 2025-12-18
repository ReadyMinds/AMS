package ams.entities;

public class Announcement {
    private String id;
    private String title;
    private String description;
    private String createdByTeacherId;

    public Announcement() {
    }

    public Announcement(String id, String title, String description, String createdByTeacherId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.createdByTeacherId = createdByTeacherId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCreatedByTeacherId() {
        return createdByTeacherId;
    }

    public void setCreatedByTeacherId(String createdByTeacherId) {
        this.createdByTeacherId = createdByTeacherId;
    }
}
