package Abstraction;

class Rectangle extends Shape{
    double length, width;
    Rectangle(double length, double width)
    {
        this.length = length;
        this.width = width;
    }
    double arae() {
        return length * width;
    }
}
