package homework.h01;

// base
// https://leetcode.com/problems/smallest-even-multiple/
public class T1 {

    public int smallestEvenMultiple(int n) {
        return (n % 2 == 0) ? n : n * 2;
    }

    public static void main(String[] args) {
        T1 solver = new T1();
        System.out.println(solver.smallestEvenMultiple(5)); // 10
        System.out.println(solver.smallestEvenMultiple(6)); // 6
    }
}