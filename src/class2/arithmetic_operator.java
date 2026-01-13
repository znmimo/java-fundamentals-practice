package class2;

public class arithmetic_operator {
    public static void main(String[] args) {
        int a = 100;
        int b = 200;
        int c = 15;

        a = a + b;
        System.out.println("addition of a and b is = "+ a);  // 100+200 = 300
        b = b - c;
        System.out.println("subtraction of c from b is = "+ b); // 200 - 15 = 185
        a = a * c;
        System.out.println("multiplication of a and c is = "+ a); // 300*15 = 4500
        int d = b / c;
        System.out.println("division of b by c is = "+ d); // 185/15 = 12
        int mod = b % c;
        System.out.println("remainder after dividing b by c is = "+ mod); // 185 % 15 = 5

    }
}
