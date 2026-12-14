package lab06;

import java.util.ArrayList;
import java.util.List;

interface Loggable {
    void log(String event);
}

interface Notifiable {
    void notify(String message);
}

abstract class User {
    private final String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String role();
}

class Student extends User implements Loggable, Notifiable {
    private final String studentId;

    public Student(String name, String studentId) {
        super(name);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    public String role() {
        return "Student";
    }

    @Override
    public void log(String event) {
        System.out.println("log: " + event);
    }

    @Override
    public void notify(String message) {
        System.out.println("notify: " + getName() + ": " + message);
    }
}

class Teacher extends User implements Loggable, Notifiable {
    private final String department;

    public Teacher(String name, String department) {
        super(name);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String role() {
        return "Teacher";
    }

    @Override
    public void log(String event) {
        System.out.println("log: " + event);
    }

    @Override
    public void notify(String message) {
        System.out.println("notify: " + getName() + ": " + message);
    }
}

class Administrator extends User implements Loggable, Notifiable {
    private final String office;

    public Administrator(String name, String office) {
        super(name);
        this.office = office;
    }

    public String getOffice() {
        return office;
    }

    @Override
    public String role() {
        return "Administrator";
    }

    @Override
    public void log(String event) {
        System.out.println("log: " + event);
    }

    @Override
    public void notify(String message) {
        System.out.println("notify: " + getName() + ": " + message);
    }
}

public class Exercise10Demo {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new Student("Ada", "S001"));
        users.add(new Teacher("Lin", "CS"));
        users.add(new Administrator("Sam", "Admin Office"));

        for (User user : users) {
            System.out.println(user.getName() + " (" + user.role() + ")");

            if (user instanceof Loggable loggable) {
                if (user instanceof Student) {
                    loggable.log(user.getName() + " checked grades");
                } else if (user instanceof Teacher) {
                    loggable.log(user.getName() + " submitted marks");
                } else {
                    loggable.log(user.getName() + " updated roster");
                }
            }

            if (user instanceof Notifiable notifiable) {
                if (user instanceof Student) {
                    notifiable.notify("exam tomorrow");
                } else if (user instanceof Teacher) {
                    notifiable.notify("meeting at 15:00");
                } else {
                    notifiable.notify("system maintenance");
                }
            }
        }
    }
}