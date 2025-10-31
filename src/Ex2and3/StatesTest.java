package Ex2and3;

import java.util.*;
import static Ex2and3.StatesAndCitys.*;

public class StatesTest {
  public static void main(String[] args) {
    Map<String, List<String>> states = new HashMap<>();

    addCitys(states, "PR", "Gorpa city");
    addCitys(states, "SP", "São Paulo");
    addCitys(states, "RJ", "Rio de Janeiro");
    addCitys(states, "PR", "Curitiba");

    System.out.println(citysOfStates(states, "PR"));
    printCitys(states);
  }
}