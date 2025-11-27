import java.io.FileWriter;
import java.io.File;
import java.io.IOException;

public class CriadorDeInputs {

    public static void criarArquivos() {

        criar("produtor_consumidor.txt",
                "# Configurações padrão para Produtor-Consumidor\n" +
                        "produtores=3\n" +
                        "consumidores=3\n" +
                        "tamanho_buffer=10\n" +
                        "itens_produtor=20\n" +
                        "tempo_min_producao=2\n" +
                        "tempo_max_producao=6\n" +
                        "tempo_min_consumo=1\n" +
                        "tempo_max_consumo=4\n"
        );

        criar("filosofos.txt",
                "# Configurações do jantar dos filósofos\n" +
                        "filosofos=5\n" +
                        "tempo_execucao=20\n" +
                        "tempo_pensar_min=50\n" +
                        "tempo_pensar_max=120\n" +
                        "tempo_comer_min=40\n" +
                        "tempo_comer_max=90\n" +
                        "solucao=simetria\n"
        );

        criar("barbeiro.txt",
                "# Configurações do Barbeiro Dorminhoco\n" +
                        "cadeiras_espera=4\n" +
                        "clientes=20\n" +
                        "tempo_chegada_min=10\n" +
                        "tempo_chegada_max=40\n" +
                        "tempo_corte_min=30\n" +
                        "tempo_corte_max=60\n"
        );
    }

    private static void criar(String nomeArquivo, String conteudoPadrao) {

        try {
            File arquivo = new File(nomeArquivo);

            if (!arquivo.exists()) {
                FileWriter fw = new FileWriter(arquivo);
                fw.write(conteudoPadrao);
                fw.close();
                System.out.println("Arquivo criado: " + nomeArquivo);
            }

        } catch (IOException e) {
            System.out.println("Erro ao criar arquivo " + nomeArquivo + ": " + e.getMessage());
        }
    }
}
