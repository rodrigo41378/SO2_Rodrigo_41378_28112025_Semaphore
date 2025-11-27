import java.io.*;
import java.util.HashMap;

public class InputReader {

    public static HashMap<String,String> ler(String file) {
        HashMap<String,String> map = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String linha;
            while ((linha = br.readLine()) != null) {

                linha = linha.trim();
                if (linha.isEmpty() || linha.startsWith("#"))
                    continue;

                String[] partes = linha.split("=");

                if (partes.length == 2) {
                    map.put(partes[0].trim(), partes[1].trim());
                }
            }

        } catch (Exception e) {
            System.out.println("Erro ao ler input: " + e.getMessage());
        }

        return map;
    }
}
