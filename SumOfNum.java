 /*
  Ashley Palmer
June 2025
Chapter 4
*/
import java.util.*;
public class SumOfNum{
   static Scanner scanner = new Scanner (System.in);
   public static void main(String[] args){
      //find num
      System.out.print("Give me an integer above 0: ");
      int num = scanner.nextInt();
      //check for below 0
      if (num > 0){
         //do the addition
         int start = 1;
         int add = 2;
         //no need to add if the num is only 1
         //there is no numbers before it
         if (num != 1){
            while (add <= num){
               start += add;
               add += 1;
            }
         }
         System.out.print("Your sum is " + start);
      
      }else
         System.out.print("Invalid Input"); 
      scanner.close();
   }
}