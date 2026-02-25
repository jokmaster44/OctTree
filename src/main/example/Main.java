package example;

public class Main {
    public static void main(String[] args) throws Exception {
        A a = new A();
        long bytes = MomentoMeasure.measure(a);
        System.out.println(bytes);
    }
}

