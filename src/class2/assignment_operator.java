package class2;

public class assignment_operator {
    public static void main(String[] args) {
        //simple assignment operator
        int a = 5;
        int b = 3;
        System.out.println("value of a = " + a);//5

        //add and assign
        a+=10; // a = a+10
        System.out.println("value of a = " + a);//15

        //subtract and assign
        a-=3; // a = a-3
        System.out.println("value of a = "+ a); //12

        //multiply and assign
        b*=a; // b = b*a;
        System.out.println("value of b = "+b);//36

        //divide and assign
        a/=2;
        System.out.println("value of a = "+ a);//6

        //modulus assign
        b%=2;
        System.out.println("value of b ="+ b); //0
    }
}
