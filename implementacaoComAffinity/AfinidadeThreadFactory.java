import net.openhft.affinity.Affinity;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class AfinidadeThreadFactory implements ThreadFactory {

    private final int[] cpus;
    private final boolean verboso;
    private final AtomicInteger contador = new AtomicInteger(0);

    public AfinidadeThreadFactory(int[] cpus, boolean verboso) {
        if (cpus == null || cpus.length == 0) {
            throw new IllegalArgumentException("É necessário informar ao menos uma CPU.");
        }
        int processadores = Runtime.getRuntime().availableProcessors();
        for (int cpu : cpus) {
            if (cpu < 0 || cpu >= processadores) {
                throw new IllegalArgumentException("CPU " + cpu + " inválida: esta máquina possui "
                        + processadores + " processadores lógicos (0 a " + (processadores - 1) + ").");
            }
        }
        this.cpus = cpus;
        this.verboso = verboso;
    }

    public static int[] cpusPadrao(int numeroThreads) {
        int processadores = Runtime.getRuntime().availableProcessors();
        int[] cpus = new int[numeroThreads];
        for (int i = 0; i < numeroThreads; i++) {
            cpus[i] = i % processadores;
        }
        return cpus;
    }

    @Override
    public Thread newThread(Runnable tarefaDoPool) {
        int indice = contador.getAndIncrement();
        int cpu = cpus[indice % cpus.length];

        return new Thread(() -> {
            try {
                Affinity.setAffinity(cpu);
                if (verboso) {
                    System.out.printf("  [afinidade] thread %d -> CPU %d (executando na CPU %d)%n",
                            indice, cpu, Affinity.getCpu());
                }
                tarefaDoPool.run();
            } finally {
                Affinity.resetToBaseAffinity();
            }
        }, "trabalhador-afinidade-" + indice);
    }
}
