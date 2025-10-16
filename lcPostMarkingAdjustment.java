import java.util.Scanner;

public class lcPostMarkingAdjustment
{
    public static double calculateExtraMarks(int originalMark)
    {
        //formula for calculating extra marks
        //assuming exam is out of 400 marks

        double extraMarks = 10.34*(400/100) - (0.0716 * originalMark); //calculate the extra marks
        extraMarks = Math.round(extraMarks);
        return extraMarks;
    }    


    public static void main (String [] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the calculator for Leaving Certificate Post-Marking Adjustment.");
        System.out.println("Note: Marks are assumed to be out of 400. Inputted marks to the calculator should not exceed 400.");
        System.out.println("");

        System.out.println("Please enter your exam paper marks out of 400: ");
        int originalMark = sc.nextInt();

        sc.close();

        //Grade based on original marks
        double originalPercent = (originalMark/4);
        System.out.println("-----------------------------");
        System.out.println("Your original percentage mark for this subject: "+ originalPercent + "%");
        
        if (originalPercent>=90) {
            System.out.println("Your original grade is H1");
        }
        else if (originalPercent < 90 && originalPercent >=80) {
            System.out.println("Your original grade is H2");
        }
        else if (originalPercent < 80 && originalPercent >= 70) {
            System.out.println("Your original grade is H3");
        }
        else if (originalPercent <70 && originalPercent >= 60) {
            System.out.print("Your original grade is H4");
        }
        else if (originalPercent <60 && originalPercent >= 50) {
            System.out.println("Your original grade is H5");
        }
        else if (originalPercent <50 && originalPercent >= 40) {
            System.out.println("Your original grade is H6");
        }
        else if (originalPercent <40 && originalPercent >=30) {
            System.out.println("Your original grade is H7");
        }
        else if (originalPercent <30 && originalPercent >= 20) {
            System.out.println("");
            System.out.println("Your original grade is H8");
        }      
        System.out.println(""); 

        double extraMarks = calculateExtraMarks(originalMark);
        
        double newMarks = (originalMark + extraMarks);

        System.out.println("PMA marks for this subject: "+ extraMarks);
        System.out.println("Your new total marks for this subject: "+ newMarks);
        System.out.println("");

        double examPercent = (newMarks/4);

        System.out.println("Your final percentage mark for this subject is: "+ (examPercent) + "%");

        if (examPercent>=90) {
            System.out.println("Your final grade is H1");
        }
        else if (examPercent < 90 && examPercent >=80) {
            System.out.println("Your final grade is H2");
        }
        else if (examPercent < 80 && examPercent >= 70) {
            System.out.println("Your final grade is H3");
        }
        else if (examPercent <70 && examPercent >= 60) {
            System.out.print("Your final grade is H4");
        }
        else if (examPercent <60 && examPercent >= 50) {
            System.out.println("Your final grade is H5");
        }
        else if (examPercent <50 && examPercent >= 40) {
            System.out.println("Your final grade is H6");
        }
        else if (examPercent <40 && examPercent >=30) {
            System.out.println("Your final grade is H7");
        }
        else if (examPercent <30 && examPercent >= 20) {
            System.out.println("Your final grade is H8");
        }
        
    }
}