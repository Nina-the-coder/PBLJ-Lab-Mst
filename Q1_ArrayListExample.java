import java.util.*;

class EmptyListException extends Exception {
    public EmptyListException(String message) {
        super(message);
    }
}

public class Q1_ArrayListExample {
    private ArrayList<String> students = new ArrayList<>();

    public void addStudent(String name) {
        students.add(name);
    }

    public void removeStudent(String name) {
        students.remove(name);
    }

    public void displayStudents() throws EmptyListException {
        if (students.isEmpty()) {
            throw new EmptyListException("Student list is empty!");
        }
        Collections.sort(students);
        System.out.println("Sorted names: " + students);
    }

    public static void main(String[] args) {
        Q1_ArrayListExample obj = new Q1_ArrayListExample();
        obj.addStudent("Deepanshu");
        obj.addStudent("Gauri");
        obj.addStudent("Nina");
        try {
            obj.displayStudents();
            obj.removeStudent("Nina");
            obj.displayStudents();
            obj.students.clear();
            obj.displayStudents(); 
        } catch (EmptyListException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
