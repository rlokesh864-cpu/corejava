package StaticNonStatic;

public class StaticExample {
    static int staticCount = 0;
    static void incrementStaticCount() {
        staticCount++;
        System.out.println("Static count: " + staticCount);
    }
    public static void main(String[] args) {
        StaticExample.incrementStaticCount();
        StaticExample.incrementStaticCount();
        StaticExample.incrementStaticCount();
    }
}

