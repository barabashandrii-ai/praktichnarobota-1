package homework.h01;

// advanced
// https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/
public class T2 {

    public int countOdds(int low, int high) {
        return (high + 1) / 2 - low / 2;
    }

    public static void main(String[] args) {
        T2 solver = new T2();
        System.out.println(solver.countOdds(3, 7)); // 3
        System.out.println(solver.countOdds(8, 10)); // 1
    }
}
