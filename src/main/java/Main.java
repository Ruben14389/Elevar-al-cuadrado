import ElevarAlCuadrado.ElevarAlCuadrado;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        ElevarAlCuadrado elevarAlCuadrado = new ElevarAlCuadrado();
        List<Integer> lista = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Integer> res = elevarAlCuadrado.process(lista);
        System.out.println(res);

    }
}