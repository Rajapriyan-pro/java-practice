
class BitTricks {

    // A) Swap two numbers using XOR
    static void swap(int[] a) {
        a[0] = a[0] ^ a[1];
        a[1] = a[0] ^ a[1];
        a[0] = a[0] ^ a[1];
    }

    // B) Check power of two
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // C) Count set bits
    static int countSetBits(int n) {
        int count = 0;

        while (n != 0) {
            count += n & 1;
            n = n >>> 1;
        }

        return count;
    }

    // D) Check odd number using AND
    static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    // E) Multiply by 8 using left shift
    static int multiplyBy8(int n) {
        return n << 3;
    }

    // E) Divide by 4 using right shift
    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        // A) Swap
        int[] a = {10, 20};

        System.out.println("Before swap: " + a[0] + " " + a[1]);

        swap(a);

        System.out.println("After swap: " + a[0] + " " + a[1]);

        // Test values
        int[] numbers = {1, 2, 3, 8, 15, -8};

        System.out.println("\nNumber\tPowerOf2\tSetBits\tOdd\tMultiply8\tDivide4");

        for (int n : numbers) {
            System.out.println(
                n + "\t" +
                isPowerOfTwo(n) + "\t\t" +
                countSetBits(n) + "\t" +
                isOdd(n) + "\t" +
                multiplyBy8(n) + "\t\t" +
                divideBy4(n)
            );
        }

        // Difference between >> and >>>
        int n = -8;

        System.out.println("\nNegative number: " + n);
        System.out.println("Using >>  : " + (n >> 2));
        System.out.println("Using >>> : " + (n >>> 2));
    }
}