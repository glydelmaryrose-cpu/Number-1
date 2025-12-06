/**
 * Write a description of class number1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class number1
{
    public static void main(String [] args){
    
        Scanner scanner = new Scanner(System.in);
        int num;
        
        do{
            System.out.print("Enter a number (1-100): ");
            num = scanner.nextInt();
        } while (num < 1 || num > 100);
        
        System.out.println("You entered a valid number: " + num);
        scanner.close();
    }
}
