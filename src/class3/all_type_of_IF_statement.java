package class3;

public class all_type_of_IF_statement {
    public static void main(String[] args) {
        int age = 25;
        boolean id = true;

        //simple if statement
        if (age > 21 ){
            System.out.println("Participation Allowed");
        }

        //if-else statement
        if ( age <= 18 ){
            System.out.println("Not Eligible for Participation.");
        }else{
            System.out.println("Eligible for Participation.");
        }

        //if else-if statement

        if ( age <= 18){
            System.out.println("Sorry ! Participant need to be older than 18");
        } else if ( age > 18 && id == true ){
            System.out.println("ID exists. Login with Credential");
        } else {
            System.out.println( "Proceed to Registration Page to Register");
        }

        //nested if statement
        int mark = 85;

        if ( id == true ){
            System.out.println("ID verified.");

            if (mark >= 45){
                System.out.println("Passed The Exam.");
            }else{
                System.out.println("Failed The Exam.");
            }
        }else{
            System.out.println("ID not Found! Login Failed");
        }
    }
}
