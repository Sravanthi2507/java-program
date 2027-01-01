class solution
public int[] twosum(int[] nums,int target){
	for(int i=0;i<nums.length;i++){
		for(j=i+1;j<nums.length;j++){
			if(nums[i]+nums[j]==target){
				system.out.println("numbers are:"+nums[i]+"nums"+nums[j]);
				return new int[]{i,j};
			}
		}
		return new int[]{
}
}
