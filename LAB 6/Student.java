//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 6.2

//A program to implement student class
public class Student {
    private String matricNo;
    private String name;
    private double score;

    public Student(String matricNo, String name, double score) {
        this.matricNo = matricNo;
        this.name = name;
        this.score = score;
    }

    @Override
    public String toString() {
        return "Student[Matric: " + matricNo + ", Name: " + name + ", Score: " + score + "]";
    }

    public static void main(String[] args) {
        Student s1 = new Student("CIS/CSC/23/001", "mavis Terna", 78.5);
        Student s2 = new Student("CIS/CSS/23/002", "Chinedu Okafor", 85.0);
        Student s3 = new Student("CIS/INS/23/003", "Tunde Bakare", 64.0);
        Student s4 = new Student("CIS/SSE/23/004", "Terpine Kenneth", 91.5);
        Student s5 = new Student("CIS/CSC/23/005", "Comfort Gawan", 72.0);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
    }
}
