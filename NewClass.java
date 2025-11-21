import java.util.Scanner;

/**
 * Write a description of class NewClass here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class NewClass
{
        public static void main(String[]arg)
    {
    Scanner sc=new Scanner(System.in);

    String medicine="Paracetamol";
    int price=25;
    int stock=500;
    
    System.out.println("Enter the name of medicine:");
    String med1=sc.nextLine();
    System.out.println("Enter the quantity:");
    int quantity=sc.nextInt();
    
    int price1=quantity*price;
    System.out.println("The Price is "+price);
    
    int newstock=stock-quantity;
    System.out.println("Stock left "+newstock);
    
    
    }
}