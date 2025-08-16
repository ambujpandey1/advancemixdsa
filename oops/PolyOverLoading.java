public class PolyOverLoading {
  public static class S {
    // Generic method for adding numbers
    public <T extends Number> double add(T num1, T num2) {
      return num1.doubleValue() + num2.doubleValue();
    }
  }

  public static void main(String[] args) {
    S st = new S();
    System.out.println(st.add(10.5, 20.5));
    // System.out.println(st.add("Ambuj", "Kumar"));
    System.out.println(st.add(10, 20));
  }
}
