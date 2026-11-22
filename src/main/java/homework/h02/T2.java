package homework.h02;

// advanced
// https://leetcode.com/problems/a-number-after-a-double-reversal/
public class T2 {

    public boolean isSameAfterReversals(int num) {
        return num == 0 || num % 10 != 0;
    }

    public static void main(String[] args) {
        T2 solver = new T2();
        System.out.println(solver.isSameAfterReversals(526));  // true
        System.out.println(solver.isSameAfterReversals(1800)); // false
        System.out.println(solver.isSameAfterReversals(0));    // true
    }
}
