package Abstract;

class Student extends Person{
    String course;

    Student(String name, int age, String course)
    {
    super(name, age);
    this.course = course;
    }
    void display(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}
