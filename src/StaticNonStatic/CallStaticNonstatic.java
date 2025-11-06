package StaticNonStatic;

public class CallStaticNonstatic {
    static void staticMethod() {
        System.out.println("Inside static method");

        CallStaticNonstatic obj = new CallStaticNonstatic();
        obj.nonStaticMethod();
    }
    void nonStaticMethod() {
        System.out.println("Inside non-static method");
        staticMethod();
    }
    public static void main(String[] args) {
        staticMethod();
        CallStaticNonstatic obj = new CallStaticNonstatic();
        obj.nonStaticMethod();
    }

}
