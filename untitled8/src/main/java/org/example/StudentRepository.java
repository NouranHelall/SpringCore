package org.example;

public class StudentRepository {
     public StudentRepository(){
          System.out.println("Instantiation");
}
     public void save(org.example.Student student) {
          System.out.println("Student saved: " + student.getName());
     }
}