package dsa_java;

public class FindNum {

	public static void main(String[] args) {
		
		int[] nums = {4, 6, 3, 8, 2};
		int[] num = {4, 6, 3, 8, 2};
		int target = 10;
		
		for(int i = 0 ; i < nums.length ; i++) {
			
			for(int j = 0 ; j < num.length ; j++) {
				
				if(nums[i] + num[j] == target) {
					
					System.out.println(nums[i] +"+"+num[j]);
					
					
				}
			}
		}
	}
}
