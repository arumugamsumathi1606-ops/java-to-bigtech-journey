//import java.utils.HashMap;
public class Majority_Element { 
    public static void main(String[] args)
    {
       
        int[] numbers = {3, 3, 4, 2, 3, 3, 5, 3, 1};
         //HashMap <Integer> map = new HashMap<>();
         int Candidate = numbers[0]; //number we are tracking.
         int Count = 1; //increases/dec votes by one.

         for(int i=1; i< numbers.length ; i++)
         {
            if (numbers[i] == Candidate)
            {
                Count++;
            }
            else 
            {
                Count--;
            }
            if(Count==0)
            {
Candidate = numbers[i];
Count++;
            }
         }
         System.out.println("The Majority Element is " + Candidate + " and the Count " + "= " + Count);
    }
}