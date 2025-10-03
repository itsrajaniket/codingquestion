import java.io.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;

class GfG {

    public static int[] findMaxGuests(int[] Entry,
                                      int[] Exit)
    {
        // Finding maximum Entrying time
        int n = Entry.length;
        int maxa = Arrays.stream(Entry).max().getAsInt();

        // Finding maximum Exiting time
        int maxb = Arrays.stream(Exit).max().getAsInt();

        int maxc = Math.max(maxa, maxb);

        int[] x = new int[maxc + 2];
        Arrays.fill(x, 0);

        int cur = 0, idx = 0;

        // Creating an auxiliary array
        for (int i = 0; i < n; i++) {
            // Lazy addition
            for (int j = Entry[i]; j <= Exit[i]; j++) {
                x[j]++;
            }
        }

        int maxy = Integer.MIN_VALUE;

        // Lazily Calculating value at index i
        for (int i = 0; i <= maxc; i++) {
            cur = x[i];
            if (maxy < cur) {
                maxy = cur;
                idx = i;
            }
        }
        return new int[] { maxy, idx };
    }

    // Driver code
    public static void main(String[] args)
    {
        int[] Entry = new int[] { 1, 2, 10, 5, 5 };
        int[] Exit = new int[] { 4, 5, 12, 9, 12 };
        int[] ans = findMaxGuests(Entry, Exit);
        System.out.println(ans[0] + " " + ans[1]);
    }
}