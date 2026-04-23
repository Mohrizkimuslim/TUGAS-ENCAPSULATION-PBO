class Teacher extends Person {
    private String[] courses;
    private int numCourses;

    public Teacher(String name, String address) {
        super(name, address);
        courses = new String[10];
        numCourses = 0;
    }

    public boolean addCourse(String course) {
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equals(course)) {
                return false; // sudah ada
            }
        }
        courses[numCourses++] = course;
        return true;
    }

    public boolean removeCourse(String course) {
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equals(course)) {
                for (int j = i; j < numCourses - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                numCourses--;
                return true;
            }
        }
        return false; // tidak ditemukan
    }

    @Override
    public String toString() {
        return "Teacher: " + super.toString();
    }
}