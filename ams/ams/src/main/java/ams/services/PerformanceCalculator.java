package ams.services;

import ams.datastore.DataStore;
import ams.entities.Attendance;

import java.util.List;

public class PerformanceCalculator {

    public static double calculateAttendancePercent(String studentId) {
        List<Attendance> list = DataStore.attendances;
        if (list == null || list.isEmpty()) return 0.0;
        int total = 0;
        int present = 0;
        for (Attendance a : list) {
            if (a.getStudentId() != null && a.getStudentId().equals(studentId)) {
                total++;
                if (a.isPresent()) present++;
            }
        }
        if (total == 0) return 0.0;
        return (present * 100.0) / total;
    }
}
