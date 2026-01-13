package class4;

public class methodsExample {

    //void method without return
    void greetings(){
        System.out.println("Welcome to the class!");
    }

    //nonvoid method with return keyword and no parameter
    public int subtraction(){
        int a = 5;
        int b = 2;
        int num = a-b;
        return num;
    }

    // void method with parameter
    void printNumber(int n){
        System.out.println("printing the number: " + n);
    }

    //method with parameter and return
    int calculation(int a, int b, int c){
        return (a+b)/c;
    }

    public static void main(String[] args) {
        //object creating
        methodsExample methodobject = new methodsExample();

        //printing variables
        methodobject.greetings();
        System.out.println("result of subtraction: " + methodobject.subtraction());
        methodobject.printNumber(5);

        int result = methodobject.calculation(60,60,3);
        System.out.println("result of calculation: "+result);
    }


}
