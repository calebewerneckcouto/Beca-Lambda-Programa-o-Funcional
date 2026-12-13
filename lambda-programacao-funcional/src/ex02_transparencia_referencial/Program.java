package ex02_transparencia_referencial;

import java.util.Arrays;

/**
 * Exemplo de função que NÃO é referencialmente transparente:
 * depende de uma variável global e altera o array recebido (efeito colateral).
 */
public class Program {

    public static int globalValue = 3;

    public static void main(String[] args) {
        int[] vect = new int[] {3, 4, 5};
        changeOddValues(vect);
        System.out.println(Arrays.toString(vect));

        // Mesma entrada, resultado diferente se o estado global mudar:
        globalValue = 10;
        int[] vect2 = new int[] {3, 4, 5};
        changeOddValues(vect2);
        System.out.println(Arrays.toString(vect2));
    }

    public static void changeOddValues(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 != 0) {
                numbers[i] += globalValue;
            }
        }
    }
}
