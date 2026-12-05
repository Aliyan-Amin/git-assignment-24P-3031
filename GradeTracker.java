public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Aliyan", "24P-3031", new double[]{85, 90, 78}),
            new Student("Sara", "24P-3073", new double[]{92, 88, 95}),
            new Student("Ahmed", "24P-3040", new double[]{70, 65, 80})
        };

        for (Student s : students) {
            System.out.printf("%s (%s): %.2f%n",
                    s.getName(), s.getRollNumber(), s.average());
        }
    }
}