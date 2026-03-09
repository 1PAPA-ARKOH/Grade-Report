import java.util.Scanner;

public class GradeReport {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int MidsemesterMarks = 0;
        int SemesterMarks = 0;
        int sum;
        int attempts = 0;
        int MAX_ATTEMPTS = 3;
        boolean isCorrect = false;

         while(attempts < MAX_ATTEMPTS && !isCorrect){
        System.out.println("Please enter your midsem marks :");
        MidsemesterMarks = input.nextInt();
        if (MidsemesterMarks >= 1 && MidsemesterMarks <= 30) {
            System.out.println("Valid Midsem Marks ");
        } else {
            System.out.println("Invalid Midsem marks. Midsem marks should be between 1 to 30.");
        }
        if(!isCorrect){
            System.out.println("You have exhuasted your attempts limit.");
        }
    

        System.out.println("Please enter your end of semster marks :");
        SemesterMarks = input.nextInt();
        if (SemesterMarks >= 1 && SemesterMarks <= 70) {
            System.out.println("Valid end of semeste marks ");
        } else {
            System.out.println("Invalid marks. Marks should be between 1 to 70");
        }
        input.close();

        sum = MidsemesterMarks + SemesterMarks;
        // marks should be between 1 to 100 after calculation
        if (sum >= 1 && sum <= 100) {
            System.out.println("Valid Score");
        } else if (sum > 100) {
            System.out.println(
                    "Invalid Score. Please check the values you entered for the midsem and end of semester marks.");
        }
    
        input.close();

        System.out.println("Sum " + sum);
        if (sum >= 70 && sum <= 100) {
            System.out.println("Grade A");
        } else if (sum >= 60 && sum <= 69) {
            System.out.println("Grade B");
        } else if (sum >= 50 && sum <= 59) {
            System.out.println("Grade C");
        } else if (sum >= 40 && sum <= 49) {
            System.out.println("Grade D");
        } else if (sum <= 40) {
            System.out.println("Grade F");
        }
    }

    }
}
