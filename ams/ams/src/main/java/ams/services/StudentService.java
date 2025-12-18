package ams.services;

import ams.entities.Student;

public interface StudentService {
    boolean registerStudent(Student s);
    Student findByRoll(String roll);
}
