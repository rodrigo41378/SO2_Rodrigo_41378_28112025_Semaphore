import java.io.*;
import java.net.*;
import java.time.LocalTime;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Criar arquivos automaticamente
        CriadorDeInputs.criarArquivos();

        Scanner sc = new Scanner(System.in);

        System.out.println("Carregar parâmetros de qual problema?");
        System.out.println("1) Produtor–Consumidor");
        System.out.println("2) Filósofos");
        System.out.println("3) Barbeiro Dorminhoco");
        System.out.print("Escolha: ");

        int escolha = sc.nextInt();

        Map<String, String> parametros;

        switch (escolha) {

            case 1:
                parametros = InputReader.ler("produtor_consumidor.txt");
                ProdutorConsumidor.executar(parametros);
                break;

            case 2:
                parametros = InputReader.ler("filosofos.txt");
                Filosofos.executar(parametros);
                break;

            case 3:
                parametros = InputReader.ler("barbeiro.txt");
                BarbeiroDorminhoco.executar(parametros);
                break;

            default:
                System.out.println("Opção inválida.");
        }

        sc.close();
    }
}
