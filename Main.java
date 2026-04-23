import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input Student
        System.out.print("Masukkan nama mahasiswa: ");
        String sName = sc.nextLine();
        System.out.print("Masukkan alamat mahasiswa: ");
        String sAddress = sc.nextLine();

        Student student = new Student(sName, sAddress);

        System.out.print("Jumlah mata kuliah: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Nama MK: ");
            String mk = sc.nextLine();
            System.out.print("Nilai: ");
            int nilai = sc.nextInt();
            sc.nextLine();

            student.addCourseGrade(mk, nilai);
        }

        System.out.println("\nData Mahasiswa:");
        System.out.println(student);
        student.printGrades();
        System.out.println("Rata-rata: " + student.getAverageGrade());

        // Input Teacher
        System.out.print("\nMasukkan nama dosen: ");
        String tName = sc.nextLine();
        System.out.print("Masukkan alamat dosen: ");
        String tAddress = sc.nextLine();

        Teacher teacher = new Teacher(tName, tAddress);

        System.out.print("Jumlah MK diajar: ");
        int t = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < t; i++) {
            System.out.print("Nama MK: ");
            String mk = sc.nextLine();
            if (teacher.addCourse(mk)) {
                System.out.println("Berhasil ditambahkan");
            } else {
                System.out.println("MK sudah ada");
            }
        }

        System.out.println("\nData Dosen:");
        System.out.println(teacher);

        sc.close();
    }
}