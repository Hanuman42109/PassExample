class Test {
    int number;
}

public class PassExample {

    public static void changePrimitive(int x) {
        x = 50;
    }

    public static void changeObject(Test obj) {
        obj.number = 50;
    }

    public static void main(String[] args) {

        int a = 10;
        changePrimitive(a);
        System.out.println("Primitive value after method call: " + a);

        Test t = new Test();
        t.number = 10;
        changeObject(t);
        System.out.println("Object value after method call: " + t.number);
    }
}