package Ex2and3;

import java.util.*;

public class StatesAndCitys {
  static void addCitys(Map<String, List<String>> map, String state, String city) {
    // Se estado ainda não estiver no mapa vai criar a lista

    /*
     * O putIfAbsent é como se fosse um if para listas, ele insere uma chave
     * com um valor apenas se a chave ainda não existir no mapa.
     */
    map.putIfAbsent(state, new ArrayList<>());

    // Vai adicionar a cidade na lista do estado
    map.get(state).add(city);
  }

  static List<String> citysOfStates(Map<String, List<String>> map, String state) {
    // Retorna a lista de cidades daquele estado ou vazia se n existir
    /*
     * O getOrDefault é parecido com o método de mapa anterior, porém ele tenta
     * pegar
     * a lista de cidades para o state. Se o estado estiver presente no mapa,
     * retorna sua lista (possivelmente vazia ou com cidades).
     * Se não estiver presente, retorna uma nova ArrayList<>() vazia, sem modificar
     * o mapa.
     */
    return map.getOrDefault(state, new ArrayList<>());
  }

  static void printCitys(Map<String, List<String>> map) {
    // for-each para percorrer cada estado
    // Observação: map.keySet() retorna uma "view" (Set) das chaves atualmente
    // presentes no mapa. Alterações nessa view (remoção via iterator) afetam
    // o mapa original. A iteração abaixo usa as chaves e, em seguida, faz
    // lookup dos valores com map.get(state).
    for (String state : map.keySet()) {
      System.out.println("Estado: " + state);

      // imprime a cidade de cada estado
      for (String city : map.get(state)) {
        System.out.println(" - " + city);
      }
    }
    // Encontrei uma alternativa melhor para o método acima, porém ela é muito
    // verbosa pro momento
    // Seria utilizando entrySet()
    /*
     * O que tenho hoje:
     * Para cada chave (estado) você chama map.get(key) para pegar o valor (lista de
     * cidades).
     * Exemplo:
     * for (String state : map.keySet()) {
     * List<String> cities = map.get(state);
     * ...
     * }
     * 
     * O que o entrySet() faz:
     * Dá direto o par (chave, valor) já junto — você não precisa pedir o valor com
     * get() dentro do laço.
     * Exemplo:
     * for (Map.Entry<String, List<String>> entry : map.entrySet()) {
     * String state = entry.getKey();
     * List<String> cities = entry.getValue();
     * ...
     * }
     */
  }
}
