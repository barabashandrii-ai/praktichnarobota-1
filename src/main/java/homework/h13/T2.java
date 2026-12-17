package homework.h13;

// advanced
// https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/

public class T2 {

    public int maximumCount(int[] nums) {
        int negCount = 0;
        int posCount = 0;

        for (int num : nums) {
            if (num < 0) {
                negCount++;
            } else if (num > 0) {
                posCount++;
            }
        }

        return Math.max(negCount, posCount);
    }

    public static void main(String[] args) {
        T2 solver = new T2();
        System.out.println(solver.maximumCount(new int[] {-2, -1, -1, 1, 2, 3})); // 3
        System.out.println(solver.maximumCount(new int[] {-3, -2, -1, 0, 0, 1, 2})); // 3
        System.out.println(solver.maximumCount(new int[] {5, 20, 66, 1314})); // 4
    }
}