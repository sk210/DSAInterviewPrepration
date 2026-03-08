package Array;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesfromSortedArray {

	public static int removeDuplicates(int[] nums) {
		Set<Integer> set = new HashSet<Integer>();
		
		int i = 0;
		int j = 0;
		
		while(i < nums.length) {
			if(!set.contains(nums[i])) {
				set.add(nums[i]);
				nums[j] = nums[i]; 
				i++;
				j++;
			}
			else {
				i++;
			}
		}
		
		return j;
	}

	public static void main(String[] args) {
		System.out.println(removeDuplicates(new int[] {1,1,2}));
	}

}
