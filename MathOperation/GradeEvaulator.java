package MathOperation;
import java.util.Scanner;


/**
 * Write a description of class GradeEvaulator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GradeEvaulator
{
    
    public static void main(String[]arg)
    {
        Scanner sc = new Scanner(System.in);
      System.out.println("Enter the Grade");
      int grade = sc.nextInt();
      String result = (grade >=40)? "Pass" : "Fail";
       
      System.out.println(result);
      
      
    }
}