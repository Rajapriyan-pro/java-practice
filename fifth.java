
class TypePromotionLab {

    static void printType(String name, Object value) {
        System.out.println(name);
        System.out.println("Value: " + value);
        System.out.println("Type: " + value.getClass().getSimpleName());
        System.out.println();
    }

    public static void main(String[] args) {

        // 1. byte + byte yields int
        byte a = 10;
        byte b = 20;

        Object result1 = a + b;
        printType("1. byte + byte", result1);


        // 2. char + int yields int
        char ch = 'A';
        int num = 5;

        Object result2 = ch + num;
        printType("2. char + int", result2);


        // 3. Compound assignment truncates decimal
        int x = 5;
        Object product = x * 2.5;

        System.out.println("3. Compound assignment");
        System.out.println("Before: " + x);
        System.out.println("Intermediate multiplication: " + product);
        System.out.println("Intermediate type: " +
                           product.getClass().getSimpleName());

        x *= 2.5;

        printType("After x *= 2.5", x);


        // 4. Integer division vs floating-point division
        Object result3 = 5 / 2;
        Object result4 = 5 / 2.0;

        printType("4. Integer division (5 / 2)", result3);
        printType("Floating-point division (5 / 2.0)", result4);


        // 5. int to float precision loss
        int large = 16777217;
        float converted = (float) large;

        System.out.println("5. int to float conversion");
        System.out.println("Original int: " + large);

        Object result5 = converted;

        printType("After converting to float", result5);
    }
}
