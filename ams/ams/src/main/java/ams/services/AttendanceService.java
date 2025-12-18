package ams.services;

import ams.entities.Attendance;

public class AttendanceService {

    public boolean markAttendance(Attendance a) {
        if (a == null) return false;
        // id generate
        a.setId(ams.utils.IdGenerator.generate("ATT"));
        ams.datastore.DataStore.attendances.add(a);
        ams.datastore.DataStore.saveAll();
        return true;
    }
}
