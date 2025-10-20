package org.example.Main;
import org.example.dao.LMSServiceImpl;
import org.example.entity.*;
import org.example.exception.*;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Scanner;

public class LMSApp {
    public static void main(String[] args) {
        LMSServiceImpl service = new LMSServiceImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== LMS Menu ===");
            System.out.println("1. Add Course");
            System.out.println("2. Get Course");
            System.out.println("3. Delete Course");
            System.out.println("4. Add Lesson");
            System.out.println("5. Get Lesson");
            System.out.println("6. Add User");
            System.out.println("7. Get User");
            System.out.println("8. Add Assessment");
            System.out.println("9. Issue Certificate");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Title: "); String t = sc.nextLine();
                        System.out.print("Description: "); String d = sc.nextLine();
                        System.out.print("Duration: "); String dur = sc.nextLine();
                        System.out.print("Instructor Id: "); int iid = sc.nextInt(); sc.nextLine();
                        Course c = new Course(0, t, d, dur, iid);
                        if (service.addCourse(c)) System.out.println("Course added.");
                    }
                    case 2 -> {
                        System.out.print("Course Id: "); int id = sc.nextInt(); sc.nextLine();
                        Course c = service.getCourseById(id);
                        System.out.println(c);
                    }
                    case 3 -> {
                        System.out.print("Course Id to delete: "); int idd = sc.nextInt(); sc.nextLine();
                        if (service.deleteCourse(idd)) System.out.println("Deleted.");
                    }
                    case 4 -> {
                        System.out.print("Course Id: "); int cid = sc.nextInt(); sc.nextLine();
                        System.out.print("Title: "); String lt = sc.nextLine();
                        System.out.print("Content: "); String lc = sc.nextLine();
                        System.out.print("Order number: "); int ord = sc.nextInt(); sc.nextLine();
                        Lesson l = new Lesson(0, cid, lt, lc, ord);
                        if (service.addLesson(l)) System.out.println("Lesson added.");
                    }
                    case 5 -> {
                        System.out.print("Lesson Id: "); int lid = sc.nextInt(); sc.nextLine();
                        System.out.println(service.getLessonById(lid));
                    }
                    case 6 -> {
                        System.out.print("Name: "); String name = sc.nextLine();
                        System.out.print("Email: "); String email = sc.nextLine();
                        System.out.print("Role: "); String role = sc.nextLine();
                        System.out.print("Password: "); String pwd = sc.nextLine();
                        User user = new User(0, name, email, role, pwd);
                        if (service.addUser(user)) System.out.println("User added.");
                    }
                    case 7 -> {
                        System.out.print("User Id: "); int uid = sc.nextInt(); sc.nextLine();
                        System.out.println(service.getUserById(uid));
                    }
                    case 8 -> {
                        System.out.print("Course Id: "); int ac = sc.nextInt(); sc.nextLine();
                        System.out.print("Title: "); String at = sc.nextLine();
                        System.out.print("Type: "); String atype = sc.nextLine();
                        System.out.print("Max Score: "); int ms = sc.nextInt(); sc.nextLine();
                        Assessment as = new Assessment(0, ac, at, atype, ms);
                        if (service.addAssessment(as)) System.out.println("Assessment added.");
                    }
                    case 9 -> {
                        System.out.print("User Id: "); int uid2 = sc.nextInt(); sc.nextLine();
                        System.out.print("Course Id: "); int cid2 = sc.nextInt(); sc.nextLine();
                        System.out.print("Grade: "); String grade = sc.nextLine();
                        Certificate cert = new Certificate(0, uid2, cid2, Date.valueOf(LocalDate.now()), grade);
                        if (service.issueCertificate(cert)) System.out.println("Certificate issued.");
                    }
                    case 0 -> {
                        System.out.println("Exiting."); sc.close(); System.exit(0);
                    }
                    default -> System.out.println("Invalid.");
                }
            } catch (CourseNotFoundException | LessonNotFoundException | UserNotFoundException |
                     CertificateGenerationException ex) {
                System.out.println("Operation failed: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }
}
