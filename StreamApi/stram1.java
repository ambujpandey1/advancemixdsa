import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class stram1 {
  public static void main(String[] args) {
    // List<String> names = Arrays.asList("Alice", "Ambuj", "Bob", "Charlie",
    // "David", "Eve", "Frank");
    // List<String> af = names.stream().filter(s ->
    // s.startsWith("A")).collect(Collectors.toList());

    // System.out.println(af);

    // find all even number
    // List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 1);
    // List<Integer> even = numbers.stream().filter(x -> x % 2 ==
    // 0).collect(Collectors.toList());
    // System.out.println(even);

    // convert a list of names to uppercase
    List<String> names = Arrays.asList("Alice", "Ambuj", "Bob", "Charlie", "David", "Eve", "Frank");
    List<String> upper = names.stream().map(String::toUpperCase).collect(Collectors.toList());
    System.out.println(upper);
  }
}
