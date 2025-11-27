import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.Map;
import java.time.LocalTime;

public class ProdutorConsumidor {

    static int[] buffer;
    static int posicao = 0;

    static Semaphore mutex;
    static Semaphore vagas;
    static Semaphore itens;

    public static void executar(Map<String, String> p) {
        System.out.println("\n=== PRODUTOR–CONSUMIDOR ===");

        int produtores = Integer.parseInt(p.get("produtores"));
        int consumidores = Integer.parseInt(p.get("consumidores"));
        int tamanhoBuffer = Integer.parseInt(p.get("tamanho_buffer"));
        int itensPorProdutor = Integer.parseInt(p.get("itens_produtor"));

        int delayProdMin = Integer.parseInt(p.get("tempo_min_producao"));
        int delayProdMax = Integer.parseInt(p.get("tempo_max_producao"));
        int delayConsMin = Integer.parseInt(p.get("tempo_min_consumo"));
        int delayConsMax = Integer.parseInt(p.get("tempo_max_consumo"));

        buffer = new int[tamanhoBuffer];
        mutex = new Semaphore(1);
        vagas = new Semaphore(tamanhoBuffer);
        itens = new Semaphore(0);

        Thread[] threadsProd = new Thread[produtores];
        Thread[] threadsCons = new Thread[consumidores];

        Random rnd = new Random();

        // Produtores
        for (int id = 0; id < produtores; id++) {
            int prodId = id;

            threadsProd[id] = new Thread(() -> {
                try {
                    for (int i = 0; i < itensPorProdutor; i++) {

                        vagas.acquire();
                        mutex.acquire();

                        buffer[posicao] = i;
                        System.out.println(LocalTime.now() +
                                " [Produtor-" + prodId + "] produziu " + i);

                        posicao++;

                        mutex.release();
                        itens.release();

                        Thread.sleep(rnd.nextInt(delayProdMax - delayProdMin + 1) + delayProdMin);
                    }
                } catch (Exception e) {}
            });

            threadsProd[id].start();
        }

        // Consumidores
        for (int id = 0; id < consumidores; id++) {
            int consId = id;

            threadsCons[id] = new Thread(() -> {
                try {
                    for (int i = 0; i < itensPorProdutor; i++) {

                        itens.acquire();
                        mutex.acquire();

                        posicao--;
                        int valor = buffer[posicao];

                        System.out.println(LocalTime.now() +
                                " [Consumidor-" + consId + "] consumiu " + valor);

                        mutex.release();
                        vagas.release();

                        Thread.sleep(rnd.nextInt(delayConsMax - delayConsMin + 1) + delayConsMin);
                    }
                } catch (Exception e) {}
            });

            threadsCons[id].start();
        }

        try {
            for (Thread t : threadsProd) t.join();
            for (Thread t : threadsCons) t.join();
        } catch (Exception e) {}

        System.out.println("\nFim do Produtor–Consumidor.\n");
    }
}
