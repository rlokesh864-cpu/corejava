package Inheritance;

class Person {
    String name;

    void input(String name){
        this.name = name;
    }
    void display(){
        System.out.println("Name: " + name);
    }
}
