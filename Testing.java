import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.*;
// Olivia Briggs
// June 6, 2025
// CSE 123: C3

// This class provides testing for the Swimsuit object class, Swimsuit node class, and CollectionManager
public class Testing {

    @Test
    public void test1() throws FileNotFoundException {
        Scanner input1 = new Scanner(new File("input1.txt"));
        CollectionManager cm = new CollectionManager(input1);
        
        Swimsuit newSuit = new Swimsuit("Speedo", "black", "solid", "kneeskin");
        cm.add(newSuit);

        // test contains (front case)
        assertTrue(cm.contains(newSuit));

        // test toString
        assertEquals("bikini (Jolyn, red, solid)\nkneeskin (Speedo, black, solid)", cm.toString());

        // test save
        PrintStream out = new PrintStream(new File("test_output.txt"));
        cm.save(out);
        out.close();

        Scanner in = new Scanner(new File("test_output.txt"));
        String first = in.nextLine();
        String second = in.nextLine();
        in.close();

        assertEquals("bikini", first);
        assertEquals("Jolyn", second);

        // test filterType (front case)
        List<Swimsuit> filterType = cm.filterType("bikini");
        assertEquals("bikini (Jolyn, red, solid)", filterType.get(0).toString());

        // test filterBrand (end case)
        List<Swimsuit> filterSpeedo = cm.filterBrand("Speedo");
        assertEquals("kneeskin (Speedo, black, solid)", filterSpeedo.get(0).toString());
        List<Swimsuit> filterJolyn = cm.filterBrand("Jolyn");
        assertEquals("bikini (Jolyn, red, solid)", filterJolyn.get(0).toString());
    }

    @Test
    public void test2() throws FileNotFoundException {
        Scanner input2 = new Scanner(new File("input2.txt"));
        CollectionManager cm = new CollectionManager(input2);
        
        Swimsuit newSuit = new Swimsuit("Speedo", "black", "solid", "kneeskin");
        cm.add(newSuit); // middle case

        // test contains (middle case)
        assertTrue(cm.contains(newSuit));

        // test toString
        assertEquals(
            "bikini (Arena, green, solid)\n" +
            "one-piece (Nike, pink, floral)\n" +
            "techsuit (TYR, black, solid)\n" +
            "kneeskin (Speedo, black, solid)\n" +
            "kneeskin (TYR, black, solid)\n" +
            "kneeskin (TYR, blue, square)",
            cm.toString());

        // test save
        PrintStream out = new PrintStream(new File("test_output2.txt"));
        cm.save(out);
        out.close();

        Scanner in = new Scanner(new File("test_output2.txt"));
        String first = in.nextLine();
        String second = in.nextLine();
        in.close();

        assertEquals("bikini", first);
        assertEquals("Arena", second);

        // test filterType (end case)
        List<Swimsuit> filterType = cm.filterType("kneeskin");
        assertEquals("[" + "kneeskin (Speedo, black, solid), " +
            "kneeskin (TYR, black, solid), " +
            "kneeskin (TYR, blue, square)]", filterType.toString());

        // test filterBrand (front case)
        List<Swimsuit> filterArena = cm.filterBrand("Arena");
        assertEquals("bikini (Arena, green, solid)", filterArena.get(0).toString());
    }

    @Test
    public void test3() throws FileNotFoundException {
        Scanner input3 = new Scanner(new File("input3.txt"));
        CollectionManager cm = new CollectionManager(input3);
        
        Swimsuit newSuit = new Swimsuit("Jolyn", "green", "striped", "tankini");
        cm.add(newSuit);

        // test contains
        assertTrue(cm.contains(newSuit));

        // test toString
        assertEquals(
            "bikini (Jolyn, green, solid)\n" +    
            "tankini (Jolyn, green, striped)\n" +
            "one-piece (Arena, green, striped)\n" +
            "one-piece (Speedo, blue, floral)\n" +
            "kneeskin (Jolyn, purple, geometric)\n" +
            "kneeskin (TYR, black, solid)",
            cm.toString());

        // test save
        PrintStream out = new PrintStream(new File("test_output3.txt"));
        cm.save(out);
        out.close();

        Scanner in = new Scanner(new File("test_output3.txt"));
        String first = in.nextLine();
        String second = in.nextLine();
        in.close();

        assertEquals("bikini", first);
        assertEquals("Jolyn", second);

        // test filterType (front case)
        List<Swimsuit> filterType = cm.filterType("tankini");
        assertEquals("[tankini (Jolyn, green, striped)]", filterType.toString());

        // test filterBrand (end case)
        List<Swimsuit> filterTYR = cm.filterBrand("TYR");
        Swimsuit TYRendCase = new Swimsuit("TYR", "black", "solid", "kneeskin");
        assertTrue(filterTYR.contains(TYRendCase));
    }

}
