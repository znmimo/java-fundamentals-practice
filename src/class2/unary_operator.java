package class2;

public class unary_operator {
    public static void main(String[] args) {
        // ++ --

        int number = 15;

        System.out.println("current value = "+ number); //15
        //using pre increment
        ++number;
        System.out.println("after using pre increment ++number, output = " + number);//16

        //using post increment
        System.out.println("while using post increment number++, output = " + number++); //16
        System.out.println("after using post increment number++, output = " + number);//17

        //post decrement
        System.out.println("using post decrement number--, output = "+ number--); // 17
        System.out.println("after using post decrement, output = "+ number); //16

        //pre decrement
        System.out.println("using pre decrement --number, output = "+ --number); // 15
    }
}
