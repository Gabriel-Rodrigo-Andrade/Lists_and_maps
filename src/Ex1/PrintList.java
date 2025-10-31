package Ex1;

import java.util.List;

public class PrintList {
  public static void printList(List<?> lista) {
    for (Object item : lista) {
      System.out.println(item);
    }
  }
}
