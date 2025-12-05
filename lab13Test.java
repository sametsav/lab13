import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.util.*;
import org.junit.jupiter.api.*;

public class lab13Test {

    private lab13 obj;
    private String inputFile = "lab13_input_data.txt";
    private String expectedFile = "lab13_expected_results.txt";

    private Integer[] expected1;
    private Integer[] expected2;
    private Integer[] expected3;

    @BeforeEach
    public void setUp() {
        obj = new lab13();
        obj.readData(inputFile);

        ArrayList<ArrayList<Integer>> lists = new ArrayList<>();
        lists.add(new ArrayList<>());
        lists.add(new ArrayList<>());
        lists.add(new ArrayList<>());

        try {
            BufferedReader br = new BufferedReader(new FileReader(expectedFile));
            String line;
            int which = 0;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                if (line.startsWith("result")) {
                    which = Character.getNumericValue(line.charAt(6)) - 1;
                    continue;
                }
                lists.get(which).add(Integer.parseInt(line));
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        expected1 = lists.get(0).toArray(new Integer[0]);
        expected2 = lists.get(1).toArray(new Integer[0]);
        expected3 = lists.get(2).toArray(new Integer[0]);
    }

    @Test
    public void testGetTotalCount() {
        assertEquals(1000, obj.getTotalCount());
    }

    @Test
    public void testGetOddCount() {
        assertEquals(507, obj.getOddCount());
    }

    @Test
    public void testGetEvenCount() {
        assertEquals(493, obj.getEvenCount());
    }

    @Test
    public void testGetDistinctGreaterThanFiveCount() {
        assertEquals(94, obj.getDistinctGreaterThanFiveCount());
    }

    @Test
    public void testGetResult1() {
        assertArrayEquals(expected1, obj.getResult1());
    }

    @Test
    public void testGetResult2() {
        assertArrayEquals(expected2, obj.getResult2());
    }

    @Test
    public void testGetResult3() {
        assertArrayEquals(expected3, obj.getResult3());
    }
}
