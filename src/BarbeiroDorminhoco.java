import java.util.Map;
import java.util.concurrent.Semaphore;

public class BarbeiroDorminhoco {

    static int cadeiras;
    static int clientesTotal;

    static int clientesAtendidos = 0;
    static int clientesRejeitados = 0;

    static Semaphore mutex = new Semaphore(1);
    static Semaphore cliente = new Semaphore(0);
    static Semaphore barbeiro = new Semaphore(0);

    static int esperando = 0;

    static class Cliente extends Thread {
        int id;
        int tempoServicoMin, tempoServicoMax;

        public Cliente(int id, int servMin, int servMax) {
            this.id = id;
            this.tempoServicoMin = servMin;
            this.tempoServicoMax = servMax;
        }

        @Override
        public void run() {
            try {
                mutex.acquire();
                if (esperando < cadeiras) {
                    esperando++;
                    cliente.release();
                    mutex.release();

                    barbeiro.acquire();
                    Thread.sleep(rand(tempoServicoMin, tempoServicoMax));

                } else {
                    clientesRejeitados++;
                    mutex.release();
                }

            } catch (Exception e) {}
        }
    }

    static class Barbeiro extends Thread {
        @Override
        public void run() {
            while (clientesAtendidos + clientesRejeitados < clientesTotal) {
                try {
                    cliente.acquire();
                    mutex.acquire();
                    esperando--;
                    barbeiro.release();
                    clientesAtendidos++;
                    mutex.release();
                    Thread.sleep(50);

                } catch (Exception e) {}
            }
        }
    }

    public static int rand(int min, int max) {
        return (int)(Math.random() * (max - min + 1)) + min;
    }

    // AGORA RECEBE MAP!!!
    public static void executar(Map<String, String> cfg) {

        cadeiras = Integer.parseInt(cfg.get("cadeiras_espera"));
        clientesTotal = Integer.parseInt(cfg.get("clientes"));

        int interMin = Integer.parseInt(cfg.get("tempo_chegada_min"));
        int interMax = Integer.parseInt(cfg.get("tempo_chegada_max"));
        int servMin = Integer.parseInt(cfg.get("tempo_corte_min"));
        int servMax = Integer.parseInt(cfg.get("tempo_corte_max"));

        Barbeiro b = new Barbeiro();
        b.start();

        for (int i = 0; i < clientesTotal; i++) {
            Cliente c = new Cliente(i, servMin, servMax);
            c.start();

            try {
                Thread.sleep(rand(interMin, interMax));
            } catch (Exception e) {}
        }

        try { b.join(); } catch (Exception e) {}

        System.out.println("=== RESULTADOS DO BARBEIRO ===");
        System.out.println("Clientes atendidos: " + clientesAtendidos);
        System.out.println("Clientes rejeitados: " + clientesRejeitados);
    }
}
