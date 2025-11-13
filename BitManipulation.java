/* 
 * a collection of static bit manipulation methods
 */

public class BitManipulation {
    // is power of two
    public static boolean powOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // is power of four
    public static boolean powOfFour(int n) {
        if (!(n > 0 && (n & (n - 1)) == 0)) return false;
        return (0x55555555 & n) == n;
    }

    // number of bits (Kernighan's algorithm)
    public static int numOfBits(int n) {
        int count = 0;
        while (n > 0) {
            n &= n - 1;
            count++;
        }
        return count;
    }

    // get least significant set bit
    public static int getLSB(int n) {
        return n & -n;
    }

    // get index of least significant set bit
    public static int getLSBIndex(int n) {
        return Integer.numberOfTrailingZeros(n);
    }

    // clear least significant set bit
    public static int clearLSB(int n) {
        return n & (n - 1);
    }

    // get most significant bit using bit propagation
    public static int getMSB(int n) {
        n |= n >> 1;
        n |= n >> 2;
        n |= n >> 4;
        n |= n >> 8;
        n |= n >> 16;
        return n - (n >>> 1);
    }

    // get index of most significant bit
    public static int getMSBIndex(int n) {
        return 31 - Integer.numberOfLeadingZeros(n);
    }

    // hamming distance between integers a and b
    public static int hammingDistance(int a, int b) {
        return Integer.bitCount(a ^ b);
    }
}
