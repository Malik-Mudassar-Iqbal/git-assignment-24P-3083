public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Mudassar Iqbal", "24P-3083", new int[]{85, 90, 78});
        Student s2 = new Student("Ali Khan", "24P-1001", new int[]{70, 65, 80});
        Student s3 = new Student("Sara Ahmed", "24P-1002", new int[]{92, 88, 95});

        System.out.println(s1.getName() + " average: " + s1.average());
        System.out.println(s2.getName() + " average: " + s2.average());
        System.out.println(s3.getName() + " average: " + s3.average());
    }
}
