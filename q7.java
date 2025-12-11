
/**
 * Write a description of class q7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q7
{
    public static void main(String[] args){
        double[] numbers = {12,45,23,35,95,84,37,28};
        double sum = 0;
        for (int i = 0; i <= 7; i++){
            sum = sum + numbers[i];
        }
        double average = sum / numbers.length;
        System.out.println("Total number of numbers is: " + numbers.length);
        System.out.println("Average of the numbers in array numbers is: " + average);
    }
}