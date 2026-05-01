public class Test1 {
    public static void main(String[] args) {
        Typist t = new Typist('①', "TURBOFINGERS", 0.85);
        t.typeCharacter();
        t.typeCharacter();
        t.typeCharacter();
        t.slideBack(100);
        System.out.println(t.getProgress()); // expected: 0, progress cannot go below zero
    }
}