package co.istad.collectionFramework;

import co.istad.sms.Student;

import java.util.ArrayList;
import java.util.List;

public class ArrayListWithOOP {
    public static void main(String []args) {
    Student student1 = new Student();
    student1.setId(1);
    student1.setName("Nakk");
    student1.setGender("Male");
    student1.setScore(95.99);


    Student student2 = new Student();
    student2.setId(2);
    student2.setName("Nakkyy");
    student2.setGender("Male");
    student2.setScore(97.99);

        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);

        for(Student student:students){
            System.out.println("-------------------");
            System.out.println(student.getId());
            System.out.println(student.getName());
            System.out.println(student.getGender());
            System.out.println(student.getScore());

    }
    }
}
