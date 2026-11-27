//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 7.4

//Pass by value, program  that tries to swap two int parameters
public class Task7_4 {

    public static void trySwap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println("Inside trySwap: a = " + a + ", b = " + b);
    }

    public static void main(String[] args) {
        int x = 10;
        int y = 20;

        System.out.println("Before trySwap: x = " + x + ", y = " + y);
        trySwap(x, y);
        System.out.println("After trySwap:  x = " + x + ", y = " + y);
    }
}

