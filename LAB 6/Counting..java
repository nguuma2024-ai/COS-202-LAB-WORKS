//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 6.5

//Counting objects.
class counting {
    public static void main(String[] args) {
        StudentRecord s1 = new StudentRecord("Kenneth", 20);
        StudentRecord s2 = new StudentRecord("Comfort", 22);
        StudentRecord s3 = new StudentRecord("Tunde", 19);

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();

        System.out.println("Total Student objects created: " + StudentRecord.getCount());
    }
}

class StudentRecord {
    private String name;
    private int age;
    private static int count = 0;

    public StudentRecord(String name, int age) {
        this.name = name;
        this.age = age;
        count++;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static int getCount() {
        return count;
    }
}
