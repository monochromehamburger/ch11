/**
 * A single die with any number of sides.
 */
public class Die {
    private int sides;
    private int value;

    /** Makes a die with the given number of sides and rolls it once. */
    public Die(int sides) {
        this.sides = sides;
        roll();
    }

    /** Makes a standard six-sided die and rolls it once. */
    public Die() {
        sides = 6;
        roll();
    }

    /** Rolls the die and returns the new face value (1 to sides). */
    public int roll() {
        value = (int) (Math.random() * sides) + 1;
        return value;
    }

    public int getValue() { return value; }
    public int getSides() { return sides; }

    /** Returns true if this die shows the same value as other. */
    public boolean matches(Die other) {
        return value == other.value;
    }

    public String toString() {
        return "d" + sides + " showing " + value;
    }
}


