public class Main {
    public static void main(String[] args) {

        Student s1 = new Student(1, "Vichra", Student.Gender.FEMALE, "Year 2");
        Subject sub1 = new Subject("M101", "Mathematics", "Mr. Dara");
        Exam e1 = new Exam("Final", "10-June-2026");
        Grade g1 = new Grade(s1, sub1, e1, 85.5, "A");
        // setter test (change value)
        e1.setExamDate("12-June-2026");


        System.out.println("=== Student ===");
        System.out.println(s1);


        System.out.println("\n=== Subject ===");
        System.out.println(sub1);

        System.out.println("\n=== Exam ===");
        System.out.println(e1);

        System.out.println("\n=== Grade ===");
        System.out.println(g1);
    }

}