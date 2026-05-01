public class Test5 {
    public static void main(String[] args) {
            Typist t = new Typist('①', "TURBOFINGERS", 0.85);
            t.typeCharacter();
            t.typeCharacter();
            t.typeCharacter();
            t.typeCharacter();
            t.typeCharacter();
            System.out.println(t.getProgress()); // expected: 5
    }
}
