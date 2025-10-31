package h2;

public class H2_main {
    public static void main(String[] args) {
        int i = 2, j = 4, k = 8, min = 1, max = 130;

        if (i < j && i < k) {
            min = i;
        }

        if (j < i && j < k) {
            min = j;
        }

        if (k < i && k < j) {
            min = k;
        }

        if (i > k && i > j) {
            max = i;
        }

        if (j > i && j > k) {
            max = j;
        }

        if (k > i && k > j) {
            max = k;
        }
        System.out.println("min: "+ min);
        System.out.println("max: " + max);
    }
}

