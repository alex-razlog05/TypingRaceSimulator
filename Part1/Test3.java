public class Test3 {
    public static void main(String[] args) {
        Typist t = new Typist('①', "TURBOFINGERS", 0.85);
        t.typeCharacter();
        t.typeCharacter();
        t.burnOut(5);
        t.resetToStart();
        System.out.println(t.getProgress()); // expected: 0
        System.out.println(t.isBurntOut()); // expected: false
        System.out.println(t.getBurnoutTurnsRemaining()); // expected: 0, all state cleared
    }
}
