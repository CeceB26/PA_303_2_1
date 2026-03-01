package PA_303_2_1;

public class CoreJavaBasics {
    public static void main(String[] args) {
//Problem 1
        int x1 = 10;
        int x2 = 15;
        int total1 = x1 + x2;
        System.out.println("sum:" + (total1));

//Problem 2
        double y1 = 2.3;
        double y2 = 3.2;
        double total2 = y1 + y2;
        System.out.println("sum:" + (total2));

//Problem 3
        int z1 = 5;
        double z2 = 0.5;
        double total3 = z1 + z2;
        System.out.println("sum:" + (total3));


 //Problem 4
        int a1 = 25;
        int a2 = 5;
        int total4 =  a1 / a2;
                System.out.println("Quotient: " + (total4));

 //Problem 5
        double b1 = 5.5;
        double b2 = 2.5;
        double total5 = b1 /b2;
        System.out.println("Quotient: " + (total5));

//Problem 6
        int x = 5;
        int y = 6;
        int q = y/x;
        System.out.println("Quotient: " + (q));

//Problem 6.2
        double xx = 5.5;
        double yy = 10.5;
        double qq = yy/xx;
        System.out.println("Quotient: " + (qq));

//Problem 7
        final double Tax_RATE = 0.07;
        double price = 100.00;
        double total = price + (price * Tax_RATE);
        System.out.println("Total with tax:" + total);

 //Problem 8
        double coffee =  3.99;
        double muffin = 1.99;
        double  water = 0.05;
        double subtotal = coffee + muffin + water;
        double SALES_TAX = 0.07;
        double tax = subtotal * SALES_TAX;
        double totalSale = subtotal + tax;
        System.out.printf("Balance Due: %.2f%n" , totalSale);
    }}