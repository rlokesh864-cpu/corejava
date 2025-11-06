package Abstraction;

class Circle extends Shape{
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    double arae(){
        return Math.PI * radius * radius;
    }
}
