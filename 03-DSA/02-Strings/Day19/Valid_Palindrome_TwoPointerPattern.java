public class Valid_Palindrome_TwoPointerPattern {
     public static void main(String[] args) {
        String word = "madam";
        int left = 0;
        int right = word.length() -1;

        //for (int i=0; i< word.length() ; i++)
        while(left<right)
        {
           // char ch = word.charAt(i);
            if(word.charAt(left) == word.charAt(right))
            {
                

left++;
right--;  System.out.println("Valid Palindrome " + word);
break;          }

            else{
                System.out.println("Not Valid Palindrome " + word);
            }
        }
         
     }
}