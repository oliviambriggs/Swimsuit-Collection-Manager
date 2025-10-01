import java.util.Scanner;
// Olivia Briggs
// June 6, 2025
// CSE 123: C3


/**
 * This class represents a Swimsuit object with various swimsuit-specific features such as
 * type, brand, color, and pattern.
 */
public class Swimsuit implements Comparable<Swimsuit> {
    public static final String[] TYPE = {"bikini", "tankini", "one-piece", "techsuit", "kneeskin"};
    
    private final String type;
    private final String brand;
    private final String color;
    private final String pattern;

    /**
     * Constructs a Swimsuit object with the specified coverage, brand, color,
     * and pattern.
     * @param brand - the brand of the suit
     * @param color - the color of the suit
     * @param pattern - the pattern on the suit
     * @param type - the type of suit
     */
    public Swimsuit(String brand, String color, String pattern, String type) {
        this.type = type;
        this.brand = brand;
        this.color = color;
        this.pattern = pattern;
    }

    /**
     * Constructs a Swimsuit object by copying the properties of another Swimsuit object.
     * Assumes that the inputted Swimsuit is not null.
     * @param suit - the suit object to copy
     */
    public Swimsuit(Swimsuit suit) {
        this(suit.brand, suit.color, suit.pattern, suit.type);
    }

    /**
     * Prompts the user for input to create a new Swimsuit object.
     * @param input the Scanner object used to read user input
     * @return a new Swimsuit with the provided attributes from user input
     */
    public static Swimsuit parse(Scanner input) {
        System.out.print("What type of swimsuit is this? ");
        String type = input.nextLine();

        System.out.print("What is the brand of this swimsuit? ");
        String brand = input.nextLine();

        System.out.print("What is the color of this swimsuit? ");
        String color = input.nextLine();

        System.out.print("What is the pattern on this swimsuit? ");
        String pattern = input.nextLine();

        return new Swimsuit(brand, color, pattern, type);
    }

    /**
     * Returns the index of the swimsuit type in the TYPE array
     * @param type - the type of suit to check for
     * @return the index of the type of swimsuit in TYPE, or -1 if not found
     */
    public static int getTypeIndex(String type) {
        type = type.toLowerCase();
        for (int i = 0; i < TYPE.length; i++) {
            if (TYPE[i].equals(type)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Returns the type of swimsuit
     * @return the type of swimsuit
     */
    public String getType() {
        return this.type;
    }

    /**
     * Returns the brand of swimsuit
     * @return the brand of swimsuit
     */
    public String getBrand() {
        return this.brand;
    }

    /**
     * Returns the color of swimsuit
     * @return the color of swimsuit
     */
    public String getColor() {
        return this.color;
    }

        /**
     * Returns the pattern of swimsuit
     * @return the pattern of swimsuit
     */
    public String getPattern() {
        return this.pattern;
    }


    /**
     * Returns a String representation of the Swimsuit object
     * @return a String representation of the Swimsuit object
     */
    public String toString() {
        return this.type + " (" + this.brand + ", " + this.color + ", " + this.pattern + ")";
    }

    /**
     * Compares this Swimsuit object to another Swimsuit object by type, brand, color, and pattern 
     * @param other - the Swimsuit object to compare to
     * @return a negative integer, zero, or a positive integer as this object is 
     * less than, equal to, or greater than the specified object respectively
     */
    public int compareTo(Swimsuit other) {
        if (!this.type.equals(other.type)) {
            return Swimsuit.getTypeIndex(this.type) - 
                    Swimsuit.getTypeIndex(other.type);
        } else if (!this.brand.equals(other.brand)) {
            return this.brand.compareTo(other.brand);
        } else if (this.color != other.color) {
            return this.color.compareTo(other.color);  
        } else {
            return this.pattern.compareTo(other.pattern);
        }
    }

    /**
     * Checks if this Swimsuit object is equal to another Swimsuit object
     * @param o - the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (o instanceof Swimsuit) {
            Swimsuit otherSuit = (Swimsuit) o;
            return this.type.equals(otherSuit.type)
                    && this.brand.equals(otherSuit.brand) 
                    && this.color.equals(otherSuit.color) 
                    && this.pattern.equals(otherSuit.pattern);
        } else {
            return false;
        }
    }

    /**
     * Returns a hash code value for this Swimsuit object
     * @return a hash code value for this Swimsuit object
     */
    public int hashCode() {
        return 31 * this.type.hashCode() + 31 * (this.brand.hashCode() 
                + 31 * (this.color.hashCode() + 31 * this.pattern.hashCode()));
    }
}
