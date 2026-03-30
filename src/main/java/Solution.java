import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(nums);
        backtrack(ans, new ArrayList<>(), nums, 0);
        return ans;
    }
    public static void backtrack(List<List<Integer>> ans, List<Integer> tempList, 
    		int[] nums,int start){
        ans.add(new ArrayList<>(tempList));
        for(int i=start; i<nums.length; i++){
            tempList.add(nums[i]);
            backtrack(ans, tempList, nums, i+1);
            tempList.remove(tempList.size()-1);
        }
    }
    public static void main(String[] args) {
    	int[] arr = {1, 2, 3};
        List<List<Integer>> res = subsets(arr);

       for (List<Integer> subset : res) {
            System.out.print("[");
            for (int i = 0; i < subset.size(); i++) {
                System.out.print(subset.get(i));
                if (i != subset.size() - 1) System.out.print(", ");
            }
            System.out.println("]");
        }

	}
}
