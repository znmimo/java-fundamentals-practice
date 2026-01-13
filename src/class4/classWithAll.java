package class4;

public class classWithAll {
    int instanceVariable = 40;
    static int staticVariable = 50;

    //default constructor without parameter
    public classWithAll(){
        System.out.println("1. default constructor called.");
        System.out.println("Instance variable: " + instanceVariable);
    }

    //constructor with parameter
    public classWithAll(int n){
        instanceVariable = n;
        System.out.println("2. constructor with Parameter called.");
        System.out.println("updated instance variable: "+ instanceVariable);
    }

    //method to display all the variables
    public void displayVariables(){
        int localVariable = 60;
        System.out.println("Local Variable: " + localVariable);
        System.out.println("Static Variable: "+ staticVariable);
        System.out.println("Instance Variable: "+ instanceVariable);

    }

    public static void main(String[] args) {

        //creating object using default constructor
        classWithAll object1 = new classWithAll();
        object1.displayVariables();

        System.out.println("------------------------------");

        //creating object with parameterized constructor
        classWithAll object2 = new classWithAll(500);
        object2.displayVariables();

    }
}


