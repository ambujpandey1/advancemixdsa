package StringBuilder;

public class stringBulder {
  public static void main(String[] args) {
    StringBuilder sb = new StringBuilder("Ambuj");
    System.out.println(sb);
    sb.append(" Kumar");
    System.out.println(sb);
    System.out.println(sb.charAt(1));
    sb.setCharAt(0, 'P');
    System.out.println(sb);

    sb.insert(0, 'A');
    System.out.println(sb);
    sb.delete(1, 2);
    System.out.println(sb);

    sb.append(" Pppppp");
    System.out.println(sb);

    System.out.println(sb.length());
    System.out.println(sb.capacity());
    System.out.println(sb.reverse());

  }
}
