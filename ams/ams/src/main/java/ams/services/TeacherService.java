package ams.services;

import ams.entities.Teacher;
import ams.entities.Notes;
import ams.entities.Announcement;

public interface TeacherService {
    boolean registerTeacher(Teacher t);
    boolean uploadNotes(Notes n);
    boolean postAnnouncement(Announcement a);
}
