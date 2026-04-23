class Student extends Person {
    private String[] courses;
    private int[] grades;
    private int numCourses;

    public Student(String name, String address) {
        super(name, address);
        courses = new String[10];
        grades = new int[10];
        numCourses = 0;
    }

    public void addCourseGrade(String course, int grade) {
        courses[numCourses] = course;
        grades[numCourses] = grade;
        numCourses++;
    }

    public void printGrades() {
        for (int i = 0; i < numCourses; i++) {
            System.out.println(courses[i] + ": " + grades[i]);
        }
    }

    public double getAverageGrade() {
        int sum = 0;
        for (int i = 0; i < numCourses; i++) {
            sum += grades[i];
        }
        return (numCourses == 0) ? 0 : (double) sum / numCourses;
    }

    @Override
    public String toString() {
        return "Student: " + super.toString();
    }
}