import java.util.Map;
import java.util.concurrent.Semaphore;

public class Filosofos {

    static final int PENSANDO = 0;
    static final int FAMINTO = 1;
    static final int COMENDO = 2;

    static int[] estado;
    static Semaphore mutex;
    static Semaphore[] semFilosofo;
    static int quantidade;

    static long[] tempoEsperaTotal;
    static int[] refeicoes;

    public static void testar(int i) {
        if (estado[i] == FAMINTO &&
                estado[(i + quantidade - 1) % quantidade] != COMENDO &&
                estado[(i + 1) % quantidade] != COMENDO) {

            estado[i] = COMENDO;
            semFilosofo[i].release();
        }
    }

    static class Filosofo extends Thread {
        int id;
        int pensarMsMin, pensarMsMax;
        int comerMsMin, comerMsMax;

        public Filosofo(int id, int pensarMin, int pensarMax, int comerMin, int comerMax) {
            this.id = id;
            this.pensarMsMin = pensarMin;
            this.pensarMsMax = pensarMax;
            this.comerMsMin = comerMin;
            this.comerMsMax = comerMax;
        }

        @Override
        public void run() {
            while (true) {
                try {
                    Thread.sleep(rand(pensarMsMin, pensarMsMax));

                    mutex.acquire();
                    estado[id] = FAMINTO;
                    tempoEsperaTotal[id] -= System.currentTimeMillis();
                    testar(id);
                    mutex.release();

                    semFilosofo[id].acquire();

                    tempoEsperaTotal[id] += System.currentTimeMillis();
                    refeicoes[id]++;

                    Thread.sleep(rand(comerMsMin, comerMsMax));

                    mutex.acquire();
                    estado[id] = PENSANDO;
                    testar((id + quantidade - 1) % quantidade);
                    testar((id + 1) % quantidade);
                    mutex.release();

                } catch (Exception e) {}
            }
        }
    }

    public static int rand(int min, int max) {
        return (int)(Math.random() * (max - min + 1)) + min;
    }

    // AGORA RECEBE MAP!!!
    public static void executar(Map<String, String> cfg) {

        quantidade = Integer.parseInt(cfg.get("filosofos"));
        int duracao = Integer.parseInt(cfg.get("tempo_execucao")) * 1000;

        int thinkMin = Integer.parseInt(cfg.get("tempo_pensar_min"));
        int thinkMax = Integer.parseInt(cfg.get("tempo_pensar_max"));
        int eatMin = Integer.parseInt(cfg.get("tempo_comer_min"));
        int eatMax = Integer.parseInt(cfg.get("tempo_comer_max"));

        estado = new int[quantidade];
        semFilosofo = new Semaphore[quantidade];
        tempoEsperaTotal = new long[quantidade];
        refeicoes = new int[quantidade];

        mutex = new Semaphore(1);

        for (int i = 0; i < quantidade; i++) {
            estado[i] = PENSANDO;
            semFilosofo[i] = new Semaphore(0);
            tempoEsperaTotal[i] = 0;
            refeicoes[i] = 0;
        }

        Filosofo[] f = new Filosofo[quantidade];
        for (int i = 0; i < quantidade; i++) {
            f[i] = new Filosofo(i, thinkMin, thinkMax, eatMin, eatMax);
            f[i].start();
        }

        long inicio = System.currentTimeMillis();
        while (System.currentTimeMillis() - inicio < duracao) {
            try { Thread.sleep(500); } catch (Exception e) {}
        }

        System.out.println("=== RESULTADOS FINAIS DOS FILÓSOFOS ===");

        for (int i = 0; i < quantidade; i++) {
            long tempoMedio = refeicoes[i] == 0 ? 0 : tempoEsperaTotal[i] / refeicoes[i];
            System.out.println("Filósofo " + i + ": refeições=" + refeicoes[i] +
                    ", média de espera=" + tempoMedio + "ms");
        }
    }
}
