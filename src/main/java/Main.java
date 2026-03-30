class Sing {

    public int singleNumber(int[] nums) {
        int fir = 0;
        int sec = 0;

        for (int i : nums) {
            fir ^= (i & (~sec));
            System.out.println(Integer.toBinaryString(fir));
            sec ^= (i & (~fir));
            System.out.println(Integer.toBinaryString(sec));
        }

        return fir;
    }
}

public class Main {

    public static void main(String[] args) {

        Sing sol = new Sing();

        int[] nums = {2, 4, 4, 4, 2, 3, 2};

        int result = sol.singleNumber(nums);

        System.out.println("Single number is: " + result);
    }
}