package Interfaces;

class Student implements PersonDetails, StudentDetails{
    private String name, course;
    private int age;
    private double marks;

    public void inputDetails(String name, int age){
        this.name = name;
        this.age  = age;
    }
    public void displayDetails(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
    public void inputStudent(String course, double marks){
    this.course = course;
    this.marks = marks; 
    }
    public void displayStudent(){
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
    }
}
