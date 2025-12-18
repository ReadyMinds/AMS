package ams.services;

import ams.datastore.DataStore;
import ams.entities.Student;
import ams.utils.EmailValidator;
import ams.utils.IdGenerator;

public class StudentServiceImpl implements StudentService {

    @Override
    public boolean registerStudent(Student s) {
        if (s == null) return false;
        // basic checks
        if (s.getRollNumber() == null || s.getRollNumber().length() != 6) {
            System.out.println("Roll must be 6 digits.");
            return false;
        }
        if (!EmailValidator.isValidStudentEmail(s.getEmail())) {
            System.out.println("Invalid student email format.");
            return false;
        }
        if (DataStore.findStudentByRoll(s.getRollNumber()) != null) {
            System.out.println("Student with this roll already exists.");
            return false;
        }
        s.setId(IdGenerator.generate("STU"));
        DataStore.students.add(s);
        DataStore.saveAll();
        return true;
    }

    @Override
    public Student findByRoll(String roll) {
        return DataStore.findStudentByRoll(roll);
    }
}
