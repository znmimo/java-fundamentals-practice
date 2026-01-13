package class2;

public class logical_operator {
    public static void main(String[] args) {

        int a = 150;
        int b = 260;
        int c = 310;

        //logical AND operator &&
        System.out.println( "1 "+ (a > b && b < c)); // False
        System.out.println( "2 "+ (a < b && b < c)); // true

        //logical OR operator ||
        System.out.println("3 "+ (a > b || b < c)); // true
        System.out.println("4 "+ (a > b || b > c)); // false

        //not operator !
        System.out.println("5 "+ (!(a < b || b < c))); // false
    }
}
