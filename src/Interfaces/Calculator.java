package Interfaces;

interface Calculator {
    int add(int a, int b);
    int subtract(int a, int b);

    default int multiply(int a, int b){
        return a * b;
    }
    static int divide(int a, int b){
        if (b != 0) return a / b;
        else return 0;
    }
}
