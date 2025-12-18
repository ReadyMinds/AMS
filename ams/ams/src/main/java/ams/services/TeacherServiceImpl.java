package ams.services;

import ams.datastore.DataStore;
import ams.entities.Teacher;
import ams.entities.Notes;
import ams.entities.Announcement;
import ams.utils.EmailValidator;
import ams.utils.IdGenerator;

public class TeacherServiceImpl implements TeacherService {

    @Override
    public boolean registerTeacher(Teacher t) {
        if (t == null) return false;
        if (!EmailValidator.isValidStaffEmail(t.getEmail())) {
            System.out.println("Invalid teacher email.");
            return false;
        }
        t.setId(IdGenerator.generate("TCH"));
        DataStore.teachers.add(t);
        DataStore.saveAll();
        return true;
    }

    @Override
    public boolean uploadNotes(Notes n) {
        if (n == null) return false;
        n.setId(IdGenerator.generate("NOT"));
        DataStore.notes.add(n);
        DataStore.saveAll();
        return true;
    }

    @Override
    public boolean postAnnouncement(Announcement a) {
        if (a == null) return false;
        a.setId(IdGenerator.generate("ANN"));
        DataStore.announcements.add(a);
        DataStore.saveAll();
        return true;
    }
}
