import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueue1 {
  private static class Student {
    String name;
    Integer rollno;
    String dob;
    Integer mark;
  }

  private static class StudentComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
      if (s1.mark > s2.mark)
        return -1; // max heap
      else if (s1.mark < s2.mark)
        return 1; // max heap
      else {
        if (s1.rollno > s2.rollno)
          return 1; // min heap
        else if (s1.rollno < s2.rollno)
          return -1; // min heap
        else
          return 0; // min heap
      }
    }

  }

  public static void main(String[] args) {
    // PriorityQueue<Integer> pq = new PriorityQueue<>(); // default is min heap
    // // PriorityQueue<Integer> pq = new
    // PriorityQueue<>(Comparator.reverseOrder());
    // // min heap - smallest element is at the top
    // pq.add(10);
    // pq.add(20);
    // pq.add(15);
    // pq.add(5);
    // pq.add(7);

    // System.out.println(pq); // [5, 7, 15, 20, 10]
    // System.out.println(pq.peek()); // 5
    // pq.remove(); // 5
    // System.out.println(pq.remove()); // 7
    // System.out.println(pq.peek()); // 10
    // System.out.println(pq); // [10, 20, 15]

    PriorityQueue<Student> StudentPriorityQueue = new PriorityQueue<>(new StudentComparator());

    Student harsh = new Student();
    harsh.name = "Harsh";
    harsh.rollno = 14;
    harsh.mark = 98;
    harsh.dob = "2004-08-12";

    Student ragav = new Student();
    ragav.name = "Ragav";
    ragav.rollno = 18;
    ragav.mark = 99;
    ragav.dob = "2005-07-11";

    StudentPriorityQueue.add(harsh);
    StudentPriorityQueue.add(ragav);
    System.out.println(StudentPriorityQueue.peek().name); // Ragav
    System.out.println(StudentPriorityQueue.peek().mark); // 99
    System.out.println(StudentPriorityQueue.peek().rollno); // 18
    System.out.println(StudentPriorityQueue.peek().dob); // 2005-07-11
    System.out.println(StudentPriorityQueue); // [Ragav, Harsh]
  }
}
