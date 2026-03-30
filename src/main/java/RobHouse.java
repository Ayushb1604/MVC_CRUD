import java.util.Arrays;

public class RobHouse {
        int[] memo;
        public int rob(int[] nums) {
            memo = new int[nums.length + 1];
            Arrays.fill(memo, -1);
            return robHelper(nums, nums.length - 1);
        }

        private int robHelper(int[] nums, int i) {
            if (i < 0) {
                return 0;
            }

            if (memo[i] >= 0) {
                return memo[i];
            }

            return memo[i] = Math.max(
                    robHelper(nums, i - 2) + nums[i],
                    robHelper(nums, i - 1)
            );

        }


        public static void main(String[] args) {

            RobHouse sol = new RobHouse();

            int[] nums = {2, 7, 9, 3, 1};

            int result = sol.rob(nums);

            System.out.println("Maximum money that can be robbed: " + result);
        }

}
