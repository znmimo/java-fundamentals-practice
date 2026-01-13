package class3;

public class loop_statement {
    public static void main(String[] args) {

        //for loop
        for ( int i=5; i>=1;i--){
            System.out.println("For Loop: "+ i);
        }

        //extend loop
        int[] numbers = {10,30,40,20,60,50};
        int i = 1;
        for ( int num : numbers){
            System.out.println( i + " num: " + num);
            i++;
        }
        //while loop
        int j = 1;
        while ( j<=5){
            System.out.println("while loop: "+j);
            j++;
        }
        //do-while loop
        int m = 1;
        do{
            System.out.println("do while loop: "+ m);
            m++;
        }while( m <= 4);

    }
}
