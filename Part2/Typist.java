import java.awt.Color;

/**
 * Write a description of class Typist here.
 *
 * Starter code generously abandoned by Ty Posaurus, your predecessor,
 * who typed with two fingers and considered that "good enough".
 * He left a sticky note: "the slide-back thing is optional probably".
 * It is not optional. Good luck.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Typist
{
    // Fields of class Typist
    // Hint: you will need six fields. Think carefully about their types.
    // One of them tracks how far along the passage the typist has reached.
    // Another tracks whether the typist is currently burnt out.
    // A third tracks HOW MANY turns of burnout remain (not just whether they are burnt out).
    // The remaining three should be fairly obvious.

    private char symbol;
    private String name;
    private int progress;
    private boolean burntOut;
    private int burnoutTurnsRemaining;
    private double accuracy;
    private int correctKeystrokes;
    private int totalKeystrokes;
    private String sponsor;

    private Color color;

    private boolean hasWristSupport;
    private boolean hasEnergyDrink;
    private boolean hasHeadphones;

    /**
     * Constructor for objects of class Typist.
     * Creates a new typist with a given symbol, name, and accuracy rating.
     *
     * @param typistSymbol  a single Unicode character representing this typist (e.g. '①', '②', '③')
     * @param typistName    the name of the typist (e.g. "TURBOFINGERS")
     * @param typistAccuracy the typist's accuracy rating, between 0.0 and 1.0
     */
    public Typist(char typistSymbol, String typistName, double typistAccuracy, Color typistColor)
    {
        symbol = typistSymbol;
        name = typistName;
        accuracy = typistAccuracy;
        progress = 0;
        burntOut = false;
        burnoutTurnsRemaining = 0;
        color = typistColor;
    }

    public Typist(char typistSymbol, String typistName, double typistAccuracy)
    {
        this(typistSymbol, typistName, typistAccuracy, new Color(
            (int)(Math.random()*200),
            (int)(Math.random()*200),
            (int)(Math.random()*200)
        ));
    }


    // Methods of class Typist

    /**
     * Sets this typist into a burnout state for a given number of turns.
     * A burnt-out typist cannot type until their burnout has worn off.
     *
     * @param turns the number of turns the burnout will last
     */
    public void burnOut(int turns)
    {
        // wrist support reduces burnout duration
        if (hasWristSupport) {
            turns = Math.max(1, turns - 1);
        }

        burntOut = true;
        burnoutTurnsRemaining = turns;
    }

    /**
     * Reduces the remaining burnout counter by one turn.
     * When the counter reaches zero, the typist recovers automatically.
     * Has no effect if the typist is not currently burnt out.
     */
    public void recoverFromBurnout()
    {
        if (burntOut == true){
            burnoutTurnsRemaining--;
            if (burnoutTurnsRemaining <= 0){
                burntOut = false;
            }
        }
    }

    /**
     * Returns the typist's accuracy rating.
     *
     * @return accuracy as a double between 0.0 and 1.0
     */
    public double getAccuracy()
    {
        return accuracy;
    }

    /**
     * Returns the typist's current progress through the passage.
     * Progress is measured in characters typed correctly so far.
     * Note: this value can decrease if the typist mistypes.
     *
     * @return progress as a non-negative integer
     */
    public int getProgress()
    {
        return progress;
    }

    /**
     * Returns the name of the typist.
     *
     * @return the typist's name as a String
     */
    public String getName()
    {
        return name;
    }

    /**
     * Returns the character symbol used to represent this typist.
     *
     * @return the typist's symbol as a char
     */
    public char getSymbol()
    {
        return symbol;
    }

    /**
     * Returns the number of turns of burnout remaining.
     * Returns 0 if the typist is not currently burnt out.
     *
     * @return burnout turns remaining as a non-negative integer
     */
    public int getBurnoutTurnsRemaining()
    {
        return burnoutTurnsRemaining;
    }

    /**
     * Resets the typist to their initial state, ready for a new race.
     * Progress returns to zero, burnout is cleared entirely.
     */
    public void resetToStart()
    {
        progress = 0;
        burntOut = false;
        burnoutTurnsRemaining = 0;

        correctKeystrokes = 0;
        totalKeystrokes = 0;
    }

    /**
     * Returns true if this typist is currently burnt out, false otherwise.
     *
     * @return true if burnt out
     */
    public boolean isBurntOut()
    {
        return burntOut;
    }

    /**
     * Advances the typist forward by one character along the passage.
     * Should only be called when the typist is not burnt out.
     */
    public void typeCharacter()
    {
        progress++;
        correctKeystrokes++;
        totalKeystrokes++;
    }

    /**
     * Moves the typist backwards by a given number of characters (a mistype).
     * Progress cannot go below zero — the typist cannot slide off the start.
     *
     * @param amount the number of characters to slide back (must be positive)
     */
    public void slideBack(int amount)
    {
        progress -= amount;
        if (progress < 0){
            progress = 0;
        }

        totalKeystrokes++;
    }

    /**
     * Sets the accuracy rating of the typist.
     * Values below 0.0 should be set to 0.0; values above 1.0 should be set to 1.0.
     *
     * @param newAccuracy the new accuracy rating
     */
    public void setAccuracy(double newAccuracy)
    {
        if (newAccuracy < 0.0){
            accuracy = 0.0;
        }
        else if (newAccuracy > 1.0){
            accuracy = 1.0;
        }
        else{
            accuracy = newAccuracy;
        }
    }

    public double getActualAccuracy()
    {
        if (totalKeystrokes == 0) return 1.0;
        return (double) correctKeystrokes / totalKeystrokes;
    }
    

    /**
     * Sets the symbol used to represent this typist.
     *
     * @param newSymbol the new symbol character
     */
    public void setSymbol(char newSymbol)
    {
        symbol = newSymbol;
    }

    public Color getColor() {
        return color;
    }

    public double calculateWPM(int passageLength, long timeMs) {
        double minutes = timeMs / 60000.0;
        if (minutes == 0) return 0;
        int charsTyped = Math.min(progress, passageLength);
        return (charsTyped / 5.0) / minutes;
    }

    // accessory setters
    public void setHasWristSupport(boolean val) { 
        hasWristSupport = val; 
    }
    public void setHasEnergyDrink(boolean val) { 
        hasEnergyDrink = val; 
    }
    public void setHasHeadphones(boolean val) { 
        hasHeadphones = val; 
    }

    // getters
    public boolean hasWristSupport() { 
        return hasWristSupport; 
    }
    public boolean hasEnergyDrink() { 
        return hasEnergyDrink; 
    }
    public boolean hasHeadphones() { 
        return hasHeadphones; 

    }

    //sponsor screen stuff 
    public void setSponsor(String s){ 
        sponsor = s; 
    }
    public String getSponsor(){ 
        return sponsor;
    }
}