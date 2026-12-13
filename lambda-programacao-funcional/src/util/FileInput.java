package util;

import java.util.Scanner;

/** Lê o caminho de um arquivo; ENTER vazio usa o arquivo de exemplo da pasta data/. */
public class FileInput {
    public static String askPath(Scanner sc, String defaultPath) {
        System.out.print("Enter full file path [ENTER = " + defaultPath + "]: ");
        String path = sc.nextLine().trim();
        return path.isEmpty() ? defaultPath : path;
    }
}
