package com.baruna.sms;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentService {
    private ArrayList<Student> students = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    int choice ;
    public void addStudent(){
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();   // Consume the leftover newline

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        Student student = new Student(id,name,age,course);
        students.add(student);
        System.out.println("Student add successfully");
    }
    public void viewStudent(){
        if(students.isEmpty()){
            System.out.println("No Students Found.");
            return;
        }
        System.out.println("\n===== Student List =====");
        for(Student student : students){
            System.out.println(student);
            System.out.println("---------------------------------");
        }
    }
    public void searchStudent(){
        System.out.print("Enter Student's Id : ");
        int searchId = sc.nextInt();
        boolean found = false;
        for(Student student : students){
            if(searchId == student.getId()){
                System.out.print(student);
                return;
            }
            System.out.print("Student not found");
        }
    }
    public void updateStudent(){
        System.out.print("Enter Student's Id : ");
        int searchId = sc.nextInt();
        sc.nextLine();
        for(Student student : students){
            if(student.getId()==searchId){
                System.out.print("Enter Course for Updation : ");
                 String newCourse = sc.nextLine();
                 student.setCourse(newCourse);
                System.out.println("Student updated successfully");
                return ;
            }

        }
        System.out.println("Student not Found.");
    }
    public void deleteStudent(){
        System.out.print("Enter Student's Id : ");
        int searchId = sc.nextInt();
        sc.nextLine();

        for(int i = 0;i< students.size();i++){
            if(students.get(i).getId() == searchId){
                students.remove(i);
                System.out.println("Student removed Successfully");
                return;
            }
        }
        System.out.println("Student not Found.");
    }




}
