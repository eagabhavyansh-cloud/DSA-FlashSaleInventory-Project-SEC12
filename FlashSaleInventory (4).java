import java.util.*;

public class FlashSaleInventory {

    // CO1: Brute Force
    static boolean brute(int[] ids, int[] stock, int id, int q) {
        for (int i = 0; i < ids.length; i++)
            if (ids[i] == id) {
                if (q < 0 || stock[i] < q) return false;
                stock[i] -= q;
                return true;
            }
        return false;
    }

    // CO1: Optimized Lookup
    static boolean fast(int[] stock, int id, int q) {
        if (id < 0 || id >= stock.length || q < 0 || stock[id] < q) return false;
        stock[id] -= q;
        return true;
    }

    // CO2: Recursive Search
    static int search(int[] a, int x, int i) {
        if (i == a.length) return -1;
        return a[i] == x ? i : search(a, x, i + 1);
    }

    // CO2: Recursive Sum
    static int sum(int[] a, int i) {
        return i == a.length ? 0 : a[i] + sum(a, i + 1);
    }

    // CO2: Factorial
    static int fact(int n) {
        return n <= 1 ? 1 : n * fact(n - 1);
    }

    // CO2: Fibonacci
    static int fib(int n) {
        return n <= 1 ? n : fib(n - 1) + fib(n - 2);
    }

    // CO2: Power
    static int power(int a, int n) {
        return n == 0 ? 1 : a * power(a, n - 1);
    }

    // CO2: Palindrome
    static boolean palindrome(String s, int l, int r) {
        if (l >= r) return true;
        return s.charAt(l) == s.charAt(r) && palindrome(s, l + 1, r - 1);
    }

    // CO3: Two Pointers
    static boolean pairSum(int[] a, int target) {
        int[] b = a.clone();
        Arrays.sort(b);
        int l = 0, r = b.length - 1;
        while (l < r) {
            int s = b[l] + b[r];
            if (s == target) return true;
            if (s < target) l++; else r--;
        }
        return false;
    }

    // CO3: Sliding Window
    static int maxWindow(int[] a, int k) {
        if (k <= 0 || k > a.length) return -1;
        int s = 0;
        for (int i = 0; i < k; i++) s += a[i];
        int max = s;
        for (int i = k; i < a.length; i++) {
            s += a[i] - a[i-k];
            max = Math.max(max, s);
        }
        return max;
    }

    // CO3: Prefix Sum and Range Sum
    static int[] prefix(int[] a) {
        int[] p = new int[a.length + 1];
        for (int i = 0; i < a.length; i++) p[i+1] = p[i] + a[i];
        return p;
    }

    static int rangeSum(int[] p, int l, int r) {
        return p[r+1] - p[l];
    }

    // CO3: HashMap Counting
    static Map<Integer, Integer> count(int[] a) {
        Map<Integer, Integer> m = new TreeMap<>();
        for (int x : a) m.put(x, m.getOrDefault(x, 0) + 1);
        return m;
    }

    // CO3: Difference Array
    static void update(int[] d, int l, int r, int v) {
        d[l] += v;
        if (r + 1 < d.length) d[r+1] -= v;
    }

    public static void main(String[] args) {
        int[] ids = {101, 205, 309, 412};
        int[] stock = {5, 2, 0, 10};

        System.out.println("Flash Sale Inventory Management System");
        System.out.println("Brute Force Order Processing: " + brute(ids, stock, 101, 2));

        int[] direct = new int[1000];
        direct[101] = 5;
        System.out.println("Optimized Order Processing: " + fast(direct, 101, 2));
        System.out.println("Recursive Product Search Index: " + search(ids, 412, 0));
        System.out.println("Total Available Stock: " + sum(stock, 0));
        System.out.println("Factorial of 5: " + fact(5));
        System.out.println("Fibonacci of 6: " + fib(6));
        System.out.println("Power of 2^4: " + power(2, 4));
        System.out.println("Palindrome Check for madam: " + palindrome("madam", 0, 4));
        System.out.println("Two Pointer Pair Sum Found: " + pairSum(stock, 12));
        System.out.println("Maximum Sliding Window Sum: " + maxWindow(stock, 3));
        System.out.println("Range Sum from Index 1 to 3: " + rangeSum(prefix(stock), 1, 3));
        System.out.println("Product Stock Frequency: " + count(stock));

        int[] d = new int[5];
        update(d, 1, 3, 5);
        System.out.println("Difference Array Range Update: " + Arrays.toString(d));
        System.out.println("\nProgram Executed Successfully!");
    }
}
