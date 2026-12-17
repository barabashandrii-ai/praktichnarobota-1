package homework.h13;

// base
// https://leetcode.com/problems/first-bad-version/

public class T1 {
    private int badVersion = 4;

    boolean isBadVersion(int version) {
        return version >= badVersion;
    }

    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    public static void main(String[] args) {
        T1 solver = new T1();

        solver.badVersion = 4;
        System.out.println(solver.firstBadVersion(5)); // 4

        solver.badVersion = 1;
        System.out.println(solver.firstBadVersion(1)); // 1
    }
}
