/**
 * A colour made of red, green and blue parts, each 0 to 255.
 */
public class RGBColor {
    private int red;
    private int green;
    private int blue;

    /** Values below 0 become 0; values above 255 become 255. */
    public RGBColor(int red, int green, int blue) {
        this.red = clamp(red);
        this.green = clamp(green);
        this.blue = clamp(blue);
    }

    private static int clamp(int v) {
        if (v < 0) {
            return 0;
        }
        if (v > 255) {
            return 255;
        }
        return v;
    }

    public int getRed() { return red; }
    public int getGreen() { return green; }
    public int getBlue() { return blue; }

    /** MODIFIER: adds amount to every part (clamped). Changes this colour. */
    public void brighten(int amount) {
        red = clamp(red + amount);
        green = clamp(green + amount);
        blue = clamp(blue + amount);
    }

    /** PURE: returns a NEW colour halfway between this one and other. */
    public RGBColor mix(RGBColor other) {
        return new RGBColor((red + other.red) / 2,
                            (green + other.green) / 2,
                            (blue + other.blue) / 2);
    }

    /** PURE: returns a NEW colour that is the opposite of this one. */
    public RGBColor inverse() {
        return new RGBColor(255 - red, 255 - green, 255 - blue);
    }

    /** Returns the average of the three parts (0 to 255). */
    public int brightness() {
        return (red + green + blue) / 3;
    }

    public boolean equals(RGBColor other) {
        return red == other.red && green == other.green && blue == other.blue;
    }

    /** Returns a web colour code such as "#FF8000". */
    public String toHex() {
        return "#" + hexPair(red) + hexPair(green) + hexPair(blue);
    }

    private static String hexPair(int v) {
        String digits = "0123456789ABCDEF";
        return digits.substring(v / 16, v / 16 + 1) + digits.substring(v % 16, v % 16 + 1);
    }

    public String toString() {
        return "rgb(" + red + ", " + green + ", " + blue + ")";
    }
    private static RGBColor darkest(RGBColor a, RGBColor b, RGBColor c) {
        if(a.brightness()<=b.brightness() && a.brightness()<=b.brightness())return a;
        if(b.brightness()<=c.brightness())return b;
        return c;
    }
}

