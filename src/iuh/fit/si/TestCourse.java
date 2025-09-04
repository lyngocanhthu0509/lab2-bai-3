package iuh.fit.si;

import java.util.Scanner;

public class TestCourse {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        CourseList cl = new CourseList(5);
        initData(cl);

        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add course");
            System.out.println("2. Remove course");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by Title");
            System.out.println("5. Search by Department");
            System.out.println("6. Sort by Title");
            System.out.println("7. Find max credit course(s)");
            System.out.println("8. Find department with most courses");
            System.out.println("9. Display all courses");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter id: ");
                        String id = sc.nextLine();
                        System.out.print("Enter title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter credit: ");
                        int credit = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter department: ");
                        String dept = sc.nextLine();

                        Course c = new Course(id, title, credit, dept);
                        cl.addCourse(c);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.print("Enter id to remove: ");
                    cl.removeCourse(sc.nextLine());
                    break;
                case 3:
                    System.out.print("Enter id: ");
                    Course c = cl.searchCourseById(sc.nextLine());
                    System.out.println(c != null ? c : "Not found");
                    break;
                case 4:
                    System.out.print("Enter title: ");
                    Course[] ct = cl.searchCourseByTitle(sc.nextLine());
                    printCourses(ct);
                    break;
                case 5:
                    System.out.print("Enter department: ");
                    Course[] cd = cl.searchCourseByDepartment(sc.nextLine());
                    printCourses(cd);
                    break;
                case 6:
                    printCourses(cl.sortCourseByTitle());
                    break;
                case 7:
                    printCourses(cl.findMaxCreditCourses());
                    break;
                case 8:
                    System.out.println("Department with most courses: " + cl.findDepartmentWithMostCourses());
                    break;
                case 9:
                    printCourses(cl.getCourses());
                    break;
            }
        } while (choice != 0);
    }

    private static void printCourses(Course[] list) {
        if (list == null || list.length == 0) {
            System.out.println("No courses found");
            return;
        }
        System.out.printf("%-10s %-20s %-5s %-15s\n", "ID", "Title", "Credit", "Department");
        for (Course c : list) {
            System.out.println(c);
        }
    }

    public static void initData(CourseList cl) {
        cl.addCourse(new Course("CS101", "Java Programming", 3, "Computer Science"));
        cl.addCourse(new Course("CS102", "Data Structures", 4, "Computer Science"));
        cl.addCourse(new Course("MA201", "Calculus II", 3, "Mathematics"));
        cl.addCourse(new Course("PH101", "Physics I", 2, "Physics"));
    }
}

