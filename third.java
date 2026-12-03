
class SafeMath {

    static long add(int a, int b) {
        long result = (long) a + b;

        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            throw new ArithmeticException("Integer addition overflow");
        }

        return result;
    }

    static long multiply(int a, int b) {
        long result = (long) a * b;

        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            throw new ArithmeticException("Integer multiplication overflow");
        }

        return result;
    }

    static byte toByte(int value) {
        if (value > Byte.MAX_VALUE || value < Byte.MIN_VALUE) {
            throw new ArithmeticException("Byte conversion overflow");
        }

        return (byte) value;
    }

    public static void main(String[] args) {

        System.out.println("Addition: " + add(100, 200));

        System.out.println("Multiplication: " + multiply(100, 20));

        System.out.println("Byte conversion: " + toByte(100));

        System.out.println("Overflow test: " + add(2147483647, 1));
    }
}
