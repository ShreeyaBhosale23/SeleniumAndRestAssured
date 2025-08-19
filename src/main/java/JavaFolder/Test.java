package JavaFolder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test {
	
	static int solution(int t, int[] capacity, int[] recharge) {
	    int n = capacity.length;
	    int[] nextAvailable = new int[n]; // When each battery will be ready again
	    int time = 0;
	    int usedBatteries = 0;
	    int currentBattery = 0;

	    while (time < t) {
	        boolean found = false;

	        // Try each battery in cyclic order starting from currentBattery
	        for (int i = 0; i < n; i++) {
	            int idx = (currentBattery + i) % n;
	            if (nextAvailable[idx] <= time) {
	                // Use this battery
	                time += capacity[idx];
	                nextAvailable[idx] = time + recharge[idx]; // Set next available time
	                usedBatteries++;
	                currentBattery = (idx + 1) % n; // Start next search from next battery
	                found = true;
	                break;
	            }
	        }

	        if (!found) {
	            // No battery is available at this time
	            return -1;
	        }
	    }

	    return usedBatteries;
	}
	
	static ArrayList<Integer> subarraySum(int[] arr, int target) {
		int start = 0, sum = 0;

        for (int end = 0; end < arr.length; end++) {
            sum += arr[end];

            // Shrink the window from the left if sum exceeds target
            while (sum > target && start < end) {
                sum -= arr[start];
                start++;
            }

            // Check if current window matches the target
            if (sum == target) {
                // Return 1-based indices
                ArrayList<Integer> result = new ArrayList<>();
                result.add(start + 1);
                result.add(end + 1);
                return result;
            }
        }

        // No subarray found
        ArrayList<Integer> notFound = new ArrayList<>();
        notFound.add(-1);
        return notFound;
    }

	public static void main(String[] args) {
		int arr[]= {1,2,3,7,5};
		ArrayList<Integer> list=subarraySum(arr,12);
		System.out.println(list);
	}
}
