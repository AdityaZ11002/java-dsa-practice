package pro;

public class main1 {

	public static void main(String[] args) {
		
		int arr[] = {1,2,3,4,5,6};
		int sum = findSum(arr);
		System.out.println(sum);
	}
	public static int findSum(int arr[]) {
		int sum = 0;
		for(int i=0;i<arr.length-1;i++) {
			sum = sum + arr[i];
		}
		return sum;
	}

}
