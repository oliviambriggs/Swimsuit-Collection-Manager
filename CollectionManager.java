import java.io.*;
import java.util.*;
// Olivia Briggs
// June 6, 2025
// CSE 123: C3

// This class provides management for a collection of Swimsuits, formatted as a BST
public class CollectionManager {
    private Node overallRoot;

    // Initializes empty collection of swimsuits
    public CollectionManager() {
        overallRoot = null;
    }

    // Loads a collection of swimsuits from the file input, builds a collection
    // Throws IllegalArgumentException if input is null
    public CollectionManager(Scanner input) {
        if (input == null) {
            throw new IllegalArgumentException();
        }

        overallRoot = null;

        while (input.hasNextLine()) {
            Swimsuit suit = Swimsuit.parse(input);
            overallRoot = add(overallRoot, suit);
        }
    }

    // Adds Swimsuit item to the collection
    // swimsuit: swimsuit to add to the collection
    // Throws IllegalArgumentException if swimsuit is null
    public void add(Swimsuit swimsuit) {
        if (swimsuit == null) {
            throw new IllegalArgumentException();
        }
        overallRoot = add(overallRoot, swimsuit);
    }

    // private helper method for add
    private Node add(Node curr, Swimsuit swimsuit) {
        if (swimsuit == null) {
            throw new IllegalArgumentException();
        }
        if (curr == null) {
            return new Node(swimsuit);
        }
        if (swimsuit.compareTo(curr.swimsuit) < 0) {
            curr.left = add(curr.left, swimsuit);
        } else if (swimsuit.compareTo(curr.swimsuit) > 0) {
            curr.right = add(curr.right, swimsuit);
        }
        return curr;
    }

    // Returns true if the collection contains the specified item, and false otherwise.
    // swimsuit: the swimsuit to look for in the collection
    // Throws IllegalArgumentException if swimsuit is null
    // returns false if collection is empty
    public boolean contains(Swimsuit swimsuit) {
        if (swimsuit == null) {
            throw new IllegalArgumentException();
        }
        return contains(swimsuit, overallRoot);
    }

    // private helper method for contains
    private boolean contains(Swimsuit swimsuit, Node curr) {
        if (curr == null) {
            return false;
        }
        int compare = swimsuit.compareTo(curr.swimsuit);
        if (compare == 0) {
            return true;
        } else if (compare < 0) {
            return contains(swimsuit, curr.left);
        } else {
            return contains(swimsuit, curr.right);
        }
    }

    // Returns readable string representation of the collection in sorted order
    // returns an empty string if collection is empty
    public String toString() {
        return toString(overallRoot);
    }

    // private helper for toString
    private String toString(Node curr) {
        if (curr == null) {
            return "";
        }
        String leftNode = toString(curr.left);
        String rightNode = toString(curr.right);
        String result = "";

        // /
        if (!leftNode.isEmpty()) {
            result += leftNode + "\n";
        }

        // |
        result += curr.swimsuit.toString();

        // \
        if (!rightNode.isEmpty()) {
            result += "\n" + rightNode;
        }
        return result;
    }

    // Saves this current collection to the given PrintStream
    // prints each swimsuit attribute on a new line, in the order of
    // Type, Brand, Color, Pattern
    // output: the PrintStream to save to
    // Throws IllegalArgumentException if output is null
    public void save(PrintStream output) {
        if (output == null) {
            throw new IllegalArgumentException();
        }
        
        saveHelper(output, overallRoot);
    }

    // private helper method for save, in-order traversal
    private void saveHelper(PrintStream output, Node curr) {
        if (curr != null) {
            saveHelper(output, curr.left); // left
            output.println(curr.swimsuit.getType());
            output.println(curr.swimsuit.getBrand());
            output.println(curr.swimsuit.getColor());
            output.println(curr.swimsuit.getPattern());
            saveHelper(output, curr.right); // right
        }
    }

    // Makes a list with only swimsuits of a particular type
    // type: the type of swimsuit to look for/return/add to list
    // returns a string of swimsuits with the particular type
    // throws IllegalArgumentException if type is null
    // if collection is empty, returns an empty list
    public List<Swimsuit> filterType(String type) {
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException();
        }
        List<Swimsuit> result = new ArrayList<>();
        filterTypeHelper(overallRoot, type, result);
        return result;
    }

    // private helper method for filterType
    private void filterTypeHelper(Node curr, String type, List<Swimsuit> result) {
        if (curr != null) {
            filterTypeHelper(curr.left, type, result);
            if (curr.swimsuit.getType().equalsIgnoreCase(type)) {
                result.add(curr.swimsuit);
            }
            filterTypeHelper(curr.right, type, result);
        }
    }

    // Makes a list with only swimsuits of a particular brand
    // brand: the brand of swimsuit to look for/return/add to list
    // returns a string of swimsuits with the particular brand
    // throws IllegalArgumentException if brand is null or empty
    // if collection is empty, returns an empty list
    public List<Swimsuit> filterBrand(String brand) {
        if (brand == null || brand.isEmpty()) {
            throw new IllegalArgumentException();
        }
        List<Swimsuit> result = new ArrayList<>();
        filterBrandHelper(overallRoot, brand, result);
        return result;
    }

    // private helper method for filterBrand
    private void filterBrandHelper(Node curr, String brand, List<Swimsuit> result) {
        if (curr != null) {
            filterBrandHelper(curr.left, brand, result);
            if (curr.swimsuit.getBrand().equalsIgnoreCase(brand)) {
                result.add(curr.swimsuit);
            }
            filterBrandHelper(curr.right, brand, result);
        }
    }

    // This class creates Swimsuit nodes, usable in a BST
    private static class Node {
        public Swimsuit swimsuit;
        public Node left;
        public Node right;

        public Node(Swimsuit swimsuit) {
            this(swimsuit, null, null);
        }

        public Node(Swimsuit swimsuit, Node left, Node right) {
            this.swimsuit = swimsuit;
            this.left = left;
            this.right = right;
        }
        
        public String toString() {
            return swimsuit.toString();
        }


    }
}