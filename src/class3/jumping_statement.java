package class3;

public class jumping_statement {
    public static void main(String[] args) {
        //break statement
        for ( int i = 1; i<= 20; i++){
            if (i%3 ==0 && i%5==0){
                break;
            }
            System.out.println("iterations: "+ i);
        }
        System.out.println("--------------------------------------");

        //continue statement
        for( int j=1;j<=25;j++){
            if(j%5==0){
                continue;
            }
            System.out.println("iterations: "+j);
        }
    }
}
