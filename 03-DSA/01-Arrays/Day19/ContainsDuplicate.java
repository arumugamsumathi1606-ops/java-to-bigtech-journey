import java.util.HashSet;
public class ContainsDuplicate {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        int[] nums = {1, 2, 3, 1, 3};

        for(int i=0 ; i < nums.length ; i++)
        {

    
    if(set.contains(nums[i]))
    {
 System.out.println("Duplicate found: " + nums[i]);
 // break;
    }
    else{
        set.add(nums[i]);
    }
   

}


        }
      

    }
