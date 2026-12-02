public class Longest_Common_Prefix {
    public static void main(String[] args) {
    
        String[] words = {"interview", "internet", "internal"};

String prefix = words[0];// prefix should start from the first word. so if no match we can assure that last word inst match. hence remove last wor 1 by 1.
        for(int i=1; i<words.length; i++)
        {
            while(!words[i].startsWith(prefix))
            {
                prefix = prefix.substring(0, prefix.length() -1);
                
            }
        }
        System.out.println("Longest common prefix is: " + prefix);
    }

}