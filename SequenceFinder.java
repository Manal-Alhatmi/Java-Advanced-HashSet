import java.util.HashSet;
import java.util.Set;

class SequenceFinder {

    public int longestConsecutiveSequence(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        int longestStreak = 0;
        int currentLength =0;

        for (Integer num : numSet) {
            if (!(numSet.contains(num - 1))){
                int currentNum = num;

                currentLength = 1;
                while (numSet.contains(currentLength + 1)) {
                    currentLength++;
                }
            }
            longestStreak = Math.max(currentLength, longestStreak);
        }
        return longestStreak;
    }
}