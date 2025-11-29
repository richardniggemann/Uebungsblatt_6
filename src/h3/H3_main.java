package h3;

import java.util.Arrays;

public class H3_main {
    public static void main(String[] args) {
    }

    public static boolean compareArraysVal(int[] a, int[] b) {
        if (a == null && b == null)
            return true;

        if (a == null || b == null)
            return false;

        if (a.length != b.length)
            return false;

        // sort the array so order does not matter
        Arrays.sort(a);
        Arrays.sort(b);

        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i])
                return false;
        }

        return true;
    }
}
