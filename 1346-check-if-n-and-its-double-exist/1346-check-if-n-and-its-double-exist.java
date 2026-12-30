import java.util.*;

class Solution {
    public boolean checkIfExist(int[] arr) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        for (int num : arr) {
            if (set.contains(2 * num) && (num != 0 || countZero(arr) > 1)) {
                return true;
            }
        }

        return false;
    }

    public int countZero(int[] arr) {
        int count = 0;

        for (int num : arr) {
            if (num == 0) {
                count++;
            }
        }

        return count;
    }
}