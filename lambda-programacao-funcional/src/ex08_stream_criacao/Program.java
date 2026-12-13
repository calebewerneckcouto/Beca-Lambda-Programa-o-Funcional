package ex08_stream_criacao;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/** Demo - criação de streams: stream(), Stream.of, Stream.iterate (com limit). */
public class Program {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(3, 4, 5, 10, 7);

        Stream<Integer> st1 = list.stream();
        System.out.println(Arrays.toString(st1.toArray()));

        Stream<String> st2 = Stream.of("Maria", "Alex", "Bob");
        System.out.println(Arrays.toString(st2.toArray()));

        // Stream infinita: limit (short-circuit) é obrigatório
        Stream<Integer> st3 = Stream.iterate(0, x -> x + 2);
        System.out.println(Arrays.toString(st3.limit(10).toArray()));

        // Fibonacci
        Stream<Long> st4 = Stream.iterate(new long[]{0L, 1L}, p -> new long[]{p[1], p[0] + p[1]}).map(p -> p[0]);
        System.out.println(Arrays.toString(st4.limit(10).toArray()));

        // Single-use: uma stream só pode ser usada uma vez
        Stream<String> st5 = Stream.of("a", "b");
        st5.count();
        try {
            st5.count();
        } catch (IllegalStateException e) {
            System.out.println("Erro ao reusar stream: " + e.getMessage());
        }
    }
}
