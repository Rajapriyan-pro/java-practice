
class Billing {

    // Convert rupees into paise
    static long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");

        long whole = Long.parseLong(parts[0]);

        long decimal = 0;

        if (parts.length > 1) {
            String p = parts[1];

            if (p.length() == 1) {
                p = p + "0";
            }

            decimal = Long.parseLong(p);
        }

        return whole * 100 + decimal;
    }

    // Apply discount using integer arithmetic
    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    // Add GST using integer arithmetic
    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    // Convert paise into rupees format
    static String format(long paise) {
        return "Rs. " + (paise / 100) + "." +
               String.format("%02d", paise % 100);
    }

    public static void main(String[] args) {

        // Prove exact 0.1 + 0.2
        long a = toPaise("0.10");
        long b = toPaise("0.20");

        long sum = a + b;

        System.out.println("0.1 + 0.2 = " + format(sum));

        // Three items
        long item1 = toPaise("100.00");
        long item2 = toPaise("200.00");
        long item3 = toPaise("300.00");

        long total = item1 + item2 + item3;

        System.out.println("Original Bill: " + format(total));

        // Apply 12% discount
        long discounted = applyDiscount(total, 12);

        System.out.println("After Discount: " + format(discounted));

        // Add 18% GST
        long finalAmount = addGst(discounted, 18);

        System.out.println("Final Bill: " + format(finalAmount));
    }
}
