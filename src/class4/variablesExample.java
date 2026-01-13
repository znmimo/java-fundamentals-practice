package class4;

public class variablesExample {

    //instance variable
    int instanceVar = 15;
    String name = "Mimo";

    //static variable
    static int staticVar = 20;

    public void showVariables(){
        //local variable
        int localVar = 35;
        System.out.println("4. Local Variable: "+ localVar);
    }

    public void method1(){
        int localVar1 = 45;
        System.out.println("5. Local Variable from method1: "+ localVar1);
    }

    public void method2(){
        int localVar2 = 60;
        System.out.println("6. Local Variable from method2: " + localVar2);
    }

    public static void main(String[] args) {
        //object creating
        variablesExample object = new variablesExample();

        //printing variables
        System.out.println("1. instance variable: "+ object.instanceVar);
        System.out.println("2. instance variable: "+ object.name);
        System.out.println("3. static variable: "+ variablesExample.staticVar);
        object.showVariables();
        object.method1();
        object.method2();
    }
}
