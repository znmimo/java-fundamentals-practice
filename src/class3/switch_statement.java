package class3;

public class switch_statement {
    public static void main(String[] args) {

        //switch statement
        int option = 1;
        switch (option) {
            case 1:
                System.out.println("Check Balance");
                break;
            case 2:
                System.out.println("Withdraw Money");
                break;
            case 3:
                System.out.println("Deposit Money");
                break;
            case 4:
                System.out.println("Contact Customer Service");
                break;
            case 5:
                System.out.println("Submit Complaint");
                break;
            default:
                System.out.println("Invalid Input");

        }
    }
}
