package com.student;

import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            System.out.println("ID: " + s.id +
                    ", Name: " + s.name +
                    ", Age: " + s.age);
        }
    }

    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                System.out.println("Student Found:");
                System.out.println("ID: " + s.id +
                        ", Name: " + s.name +
                        ", Age: " + s.age);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void deleteStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                students.remove(s);
                System.out.println("Student deleted.");
                return;
            }
        }
        System.out.println("Student not found.");
    }
}

