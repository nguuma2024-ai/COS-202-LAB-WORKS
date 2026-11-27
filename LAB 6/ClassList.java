//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 6.6

// Array, Print the student with the highest score and the average score of the class.
public class ClassList {
    private String name;
    private double score;

    public ClassList(String name, double score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    @Override
    public String toString() {
        return name + " (" + score + ")";
    }

    public static void main(String[] args) {
        ClassList[] students = new ClassList[10];
        students[0] = new ClassList("Gambo james", 78.5);
        students[1] = new ClassList("Chinedu Okafor", 85.0);
        students[2] = new ClassList("Tunde Bakare", 64.0);
        students[3] = new ClassList("Esther Gonzuk", 91.5);
        students[4] = new ClassList("Japhet Terpine", 72.0);
        students[5] = new ClassList("Samuel Terfa", 88.0);
        students[6] = new ClassList("Samuel Audu", 59.5);
        students[7] = new ClassList("Terpine kenneth", 94.0);
        students[8] = new ClassList("David Terfa", 67.5);
        students[9] = new ClassList("Destiny Aondofe", 81.0);

        ClassList highestStudent = students[0];
        double sum = 0;

        for (ClassList s : students) {
            sum += s.getScore();
            if (s.getScore() > highestStudent.getScore()) {
                highestStudent = s;
            }
        }

        double average = sum / students.length;

        System.out.println("Student with highest score: " + highestStudent);
        System.out.printf("Class average score: %.2f%n", average);
    }
}
