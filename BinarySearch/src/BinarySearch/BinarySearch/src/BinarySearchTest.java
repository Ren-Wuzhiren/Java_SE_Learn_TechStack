package BinarySearch;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTest {

    @Test
    @DisplayName("≤‚ ‘ binarySearchBasic")
    void binarySearchBasic() {
        int[] a = {7, 13, 21, 30, 38, 44, 52, 53};
        assertEquals(0, BinarySearch.BinarySearchBasic(a, 7));
        assertEquals(1, BinarySearch.BinarySearchBasic(a, 13));
        assertEquals(2, BinarySearch.BinarySearchBasic(a, 21));
        assertEquals(3, BinarySearch.BinarySearchBasic(a, 30));
        assertEquals(4, BinarySearch.BinarySearchBasic(a, 38));
        assertEquals(5, BinarySearch.BinarySearchBasic(a, 44));
        assertEquals(6, BinarySearch.BinarySearchBasic(a, 52));
        assertEquals(7, BinarySearch.BinarySearchBasic(a, 53));

        assertEquals(-1, BinarySearch.BinarySearchBasic(a, 0));
        assertEquals(-1, BinarySearch.BinarySearchBasic(a, 15));
        assertEquals(-1, BinarySearch.BinarySearchBasic(a, 60));
    }

    @Test
    @DisplayName("≤‚ ‘ binarySearchAlternative")
    void binarySearchAlternative() {
        int[] a = {7, 13, 21, 30, 38, 44, 52, 53};
        assertEquals(0, BinarySearch.BinarySearchAlternative(a, 7));
        assertEquals(1, BinarySearch.BinarySearchAlternative(a, 13));
        assertEquals(2, BinarySearch.BinarySearchAlternative(a, 21));
        assertEquals(3, BinarySearch.BinarySearchAlternative(a, 30));
        assertEquals(4, BinarySearch.BinarySearchAlternative(a, 38));
        assertEquals(5, BinarySearch.BinarySearchAlternative(a, 44));
        assertEquals(6, BinarySearch.BinarySearchAlternative(a, 52));
        assertEquals(7, BinarySearch.BinarySearchAlternative(a, 53));

        assertEquals(-1, BinarySearch.BinarySearchAlternative(a, 0));
        assertEquals(-1, BinarySearch.BinarySearchAlternative(a, 15));
        assertEquals(-1, BinarySearch.BinarySearchAlternative(a, 60));
    }
}