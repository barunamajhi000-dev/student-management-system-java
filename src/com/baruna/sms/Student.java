package com.baruna.sms;

public class Student {
    private int id;
    private String name;
    private int age;
    private String course;

    //Constructor
    public Student() {
        this(0, "Unknown", 0, "Not Assigned");
    }

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getCourse(){
        return course;
    }
    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;

    }
    public void setCourse(String course){
        this.course = course;
    }
    @Override
    public String toString() {
        return "ID      : " + id +
                "\nName    : " + name +
                "\nAge     : " + age +
                "\nCourse  : " + course;

    }

}
