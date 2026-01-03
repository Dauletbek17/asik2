import java.util.*;

public class Main {

    public static class Person {
        String name;
        String id;
        String email;

        public Person(String id, String name, String email) {
            this.id = id;
            this.name = name;
            this.email = email;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public String getRole() {
            return "Person";
        }

        @Override
        public String toString() {
            return getRole() + " {ID: " + id + ", Name: " + name + ", Email: " + email + "}";
        }
    }

    public static class Professor extends Person {
        String department;
        double rating;

        public Professor(String id, String name, String email, String department, double rating) {
            super(id, name, email);
            this.department = department;
            this.rating = rating;
        }

        public String getDepartment() {
            return department;
        }

        public double getRating() {
            return rating;
        }

        @Override
        public String getRole() {
            return "Professor";
        }

        @Override
        public String toString() {
            return super.toString() + ", Department: " + department + ", Rating: " + rating;
        }
    }

    public static class Course {
        String courseCode;
        String courseName;
        int credits;
        Professor instructor;

        public Course(String courseCode, String courseName, int credits) {
            this.courseCode = courseCode;
            this.courseName = courseName;
            this.credits = credits;
        }

        public void assignProfessor(Professor professor) {
            this.instructor = professor;
        }

        @Override
        public String toString() {
            String instructorName = (instructor == null) ? "None" : instructor.getName();
            return "Course {Code: " + courseCode + ", Name: " + courseName + ", Credits: " + credits +
                    ", Instructor: " + instructorName + "}";
        }
    }

    public static class University {
        String name;
        List<Course> courses;
        List<Professor> professors;

        public University(String name) {
            this.name = name;
            this.courses = new ArrayList<>();
            this.professors = new ArrayList<>();
        }

        public void addCourse(Course course) {
            courses.add(course);
        }

        public void addProfessor(Professor professor) {
            professors.add(professor);
        }

        public Professor findProfessorById(String id) {
            for (Professor professor : professors) {
                if (professor.getId().equals(id)) {
                    return professor;
                }
            }
            return null;
        }

        public Course findCourseByCode(String code) {
            for (Course course : courses) {
                if (course.courseCode.equals(code)) {
                    return course;
                }
            }
            return null;
        }

        public void assignProfessorToCourse(String professorId, String courseCode) {
            Professor professor = findProfessorById(professorId);
            Course course = findCourseByCode(courseCode);
            if (professor != null && course != null) {
                course.assignProfessor(professor);
            } else {
                System.out.println("Professor or Course not found.");
            }
        }

        public void listCourses() {
            for (Course course : courses) {
                System.out.println(course);
            }
        }

        public void listProfessors() {
            for (Professor professor : professors) {
                System.out.println(professor);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        University university = new University("AITU");

        while (true) {
            System.out.println("\n1. Add Professor");
            System.out.println("2. Add Course");
            System.out.println("3. Assign Professor to Course");
            System.out.println("4. List Professors");
            System.out.println("5. List Courses");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter Professor ID: ");
                    String profId = sc.nextLine();
                    System.out.print("Enter Professor Name: ");
                    String profName = sc.nextLine();
                    System.out.print("Enter Professor Email: ");
                    String profEmail = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();
                    System.out.print("Enter Rating (0-5): ");
                    double rating = Double.parseDouble(sc.nextLine());

                    Professor professor = new Professor(profId, profName, profEmail, department, rating);
                    university.addProfessor(professor);
                    break;

                case "2":
                    System.out.print("Enter Course Code: ");
                    String courseCode = sc.nextLine();
                    System.out.print("Enter Course Name: ");
                    String courseName = sc.nextLine();
                    System.out.print("Enter Credits: ");
                    int credits = Integer.parseInt(sc.nextLine());

                    Course course = new Course(courseCode, courseName, credits);
                    university.addCourse(course);
                    break;

                case "3":
                    System.out.print("Enter Professor ID: ");
                    String professorId = sc.nextLine();
                    System.out.print("Enter Course Code: ");
                    String courseCodeForAssign = sc.nextLine();

                    university.assignProfessorToCourse(professorId, courseCodeForAssign);
                    break;

                case "4":
                    System.out.println("Professors List:");
                    university.listProfessors();
                    break;

                case "5":
                    System.out.println("Courses List:");
                    university.listCourses();
                    break;

                case "0":
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
