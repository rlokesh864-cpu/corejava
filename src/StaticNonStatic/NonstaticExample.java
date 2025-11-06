package StaticNonStatic;

public class NonstaticExample {
        int instanceCounter = 0;
        void incrementinstanceCounter(){
            instanceCounter++;
            System.out.println("Instance Counter: " + instanceCounter); 
        }
    public static void main(String[] args) {
        NonstaticExample obj1 = new NonstaticExample();
        NonstaticExample obj2 = new NonstaticExample();

        obj1.incrementinstanceCounter();
        obj1.incrementinstanceCounter();
        obj2.incrementinstanceCounter();
    } 
}
