public class Test4 {
    public static void main(String[] args) {
        Typist t = new Typist('①', "TURBOFINGERS", 0.85);
        t.setAccuracy(1.5);
        System.out.println(t.getAccuracy()); // expected: 1.0, value restricted to upper boundary
        t.setAccuracy(-0.5);
        System.out.println(t.getAccuracy()); // expected: 0.0, value restricted to lower boundary
        t.setAccuracy(0.7);
        System.out.println(t.getAccuracy()); // expected: 0.7, valid value set normally
    }
}