package homework.h02;

// base
// https://leetcode.com/problems/add-digits/
public class T1 {

    public int addDigits(int num) {
        if (num == 0) {
            return 0;
        }
        return 1 + (num - 1) % 9;
    }

    public static void main(String[] args) {
        T1 solver = new T1();
        System.out.println(solver.addDigits(38)); // 2
        System.out.println(solver.addDigits(0));  // 0
    }
}
