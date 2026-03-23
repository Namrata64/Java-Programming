package Experiment2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class Student implements Comparable<Student> {
    int rollNo;
    String name;
    double marks;

  
    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    
	public int compareTo(Student s) {
        return this.rollNo - s.rollNo;
    }

    
	public String toString() {
        return rollNo + " " + name + " " + marks;
    }

  
    public static void main(String[] args) {

        List<Student> list = new ArrayList<>();

        
        list.add(new Student(3, "Namrata", 85.5));
        list.add(new Student(1, "Amrut", 90.0));
        list.add(new Student(2, "Uttam", 78.0));

       
        Collections.sort(list);
        System.out.println("Sorted by Roll Number:");
        for (Student s : list) {
            System.out.println(s);
        }

    
        Collections.sort(list, new SortByName());
        System.out.println("\nSorted by Name:");
        for (Student s : list) {
            System.out.println(s);
        }

     
        Collections.sort(list, new SortByMarks());
        System.out.println("\nSorted by Marks:");
        for (Student s : list) {
            System.out.println(s);
        }
    }
}

class SortByName implements Comparator<Student> {
    
	public int compare(Student a, Student b) {
        return a.name.compareTo(b.name);
    }
}


class SortByMarks implements Comparator<Student> {
    
	public int compare(Student a, Student b) {
        return Double.compare(a.marks, b.marks);
    }
}


