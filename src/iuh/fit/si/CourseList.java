package iuh.fit.si;

import java.util.*;

public class CourseList {
    private int count = 0;
    private Course[] courses;

    public CourseList(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Length of the array must be greater than 0");
        }
        courses = new Course[n];
    }

    public boolean addCourse(Course c) {
        if (exists(c)) {
            System.out.println("Error: Course ID already exists!");
            return false;
        }
        if (count >= courses.length) {
            courses = Arrays.copyOf(courses, courses.length * 2);
        }
        courses[count++] = c;
        return true;
    }

    public boolean exists(Course c) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(c.getId())) {
                return true;
            }
        }
        return false;
    }

    public Course[] getCourses() {
        return Arrays.copyOf(courses, count);
    }

    public boolean removeCourse(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) {
                for (int j = i; j < count - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[--count] = null;
                return true;
            }
        }
        System.out.println("Error: Course ID not found!");
        return false;
    }

    public Course searchCourseById(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) {
                return courses[i];
            }
        }
        return null;
    }

    public Course[] searchCourseByTitle(String title) {
        List<Course> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            if (courses[i].getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(courses[i]);
            }
        }
        return result.isEmpty() ? null : result.toArray(new Course[0]);
    }

    public Course[] searchCourseByDepartment(String dept) {
        List<Course> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            if (courses[i].getDepartment().equalsIgnoreCase(dept)) {
                result.add(courses[i]);
            }
        }
        return result.isEmpty() ? null : result.toArray(new Course[0]);
    }

    public Course[] sortCourseByTitle() {
        Course[] sorted = Arrays.copyOf(getCourses(), count);
        Arrays.sort(sorted, Comparator.comparing(Course::getTitle));
        return sorted;
    }

    public Course[] findMaxCreditCourses() {
        if (count == 0) return null;
        int maxCredit = Arrays.stream(getCourses()).mapToInt(Course::getCredit).max().getAsInt();
        List<Course> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            if (courses[i].getCredit() == maxCredit) {
                result.add(courses[i]);
            }
        }
        return result.toArray(new Course[0]);
    }

    public String findDepartmentWithMostCourses() {
        if (count == 0) return null;
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < count; i++) {
            map.put(courses[i].getDepartment(),
                    map.getOrDefault(courses[i].getDepartment(), 0) + 1);
        }
        return Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey();
    }
}
