package class1;

public class Identifiers {
    public static void main(String[] args) {
        // RULE 1 states identifiers can contain only a-z,A-Z,0-9,$ and _
        String Full_Name; // identifier contains uppercase, lowercase and underscore_
        String Address_1; // identifier contains uppercase, lowercase, numeric value and underscore
        String $amount; // identifier contains dollar sign
        //String *newname; // invalid because identifier contains * which is not allowed


        //RULE 2 states identifier can not begin with numeric value/digit
        //int 1st_amount; // invalid identifier because variable can not start with digit
        int $first_amount; // valid because $ can be used to begin an identifier


        //RULE 3 states identifier should not contain any space.
        // Present Address; //invalid identifier because there is a space between 'Present' and 'Address'
        String Present_Address; // valid since there's no space in between


        //RULE 4 states java identifiers are case-sensitive
        double amount;
        double Amount;  // in this case both the identifiers are different, as 'amount' has 'a' and 'Amount' has 'A'.


        //RULE 5 states java keywords can not be used as identifiers.
        //String int; // invalid since 'int' is keyword in java
        //String public; // invalid since 'public' is a keyword in java
        //String float; // invalid since 'float' is a keyword in java
        String key;


        //Two variable can not be declared the same
        String remarks;
        //int remarks; // invalid because the variable has already been declared in previous line 32


    }
}
