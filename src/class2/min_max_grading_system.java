package class2;

public class min_max_grading_system {
    public static void main(String[] args) {

        int a = 56;
        int b = 70;

        int max = (a > b) ? a : b;
        System.out.println( "max = " + max);

        int min = (a < b) ? a : b;
        System.out.println( "min = " + min);

        int mark = 85;

        String grade = ( mark >= 90 && mark <= 100  ) ? "Grade = A+":
                ( mark >= 80 && mark <= 89 ) ? "Grade = A":
                        ( mark >= 70 && mark <= 79  ) ? "Grade = B":
                                ( mark >= 60 && mark <= 69) ? "Grade = C" :
                                        (mark >= 50 && mark <= 59) ? "Grade = D":
                                                ( mark >= 0 && mark < 50) ? "Grade = F":
                                                        "Invalid Marks" ;

        System.out.println("Your Result is: " + grade);

    }
}
