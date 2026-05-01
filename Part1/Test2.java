public class Test2 {
    public static void main(String[] args) {
        Typist t = new Typist('①', "TURBOFINGERS", 0.85);
        t.burnOut(3);
        System.out.println(t.isBurntOut()); // expected: true
        System.out.println(t.getBurnoutTurnsRemaining()); // expected: 3
        t.recoverFromBurnout();
        System.out.println(t.getBurnoutTurnsRemaining()); // expected: 2
        t.recoverFromBurnout();
        System.out.println(t.getBurnoutTurnsRemaining()); // expected: 1
        t.recoverFromBurnout();
        System.out.println(t.getBurnoutTurnsRemaining()); // expected: 0
        System.out.println(t.isBurntOut()); // expected: false, burnout clears at zero
    }
}