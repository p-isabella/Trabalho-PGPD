import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PrincipalSuspeitas {

    private static final int AQUECIMENTOS = 2;

    public static void main(String[] args) {
        int quantidadeTransacoes = args.length > 0 ? Integer.parseInt(args[0]) : 1_000_000;
        int numeroThreads = args.length > 1 ? Integer.parseInt(args[1]) : 4;
        int repeticoes = args.length > 2 ? Integer.parseInt(args[2]) : 5;
        int[] cpus = args.length > 3 ? lerCpus(args[3]) : AfinidadeThreadFactory.cpusPadrao(numeroThreads);

        System.out.println("Processadores disponíveis : " + Runtime.getRuntime().availableProcessors());
        System.out.println("Transações                : " + quantidadeTransacoes);
        System.out.println("Threads                   : " + numeroThreads);
        System.out.println("CPUs (com afinidade)      : " + Arrays.toString(cpus));
        System.out.println("Repetições                : " + repeticoes + " (+" + AQUECIMENTOS + " de aquecimento)");
        System.out.println();

        System.out.println("Gerando transações");
        List<Transacao> lista = GeradorTransacoesSuspeitas.gerar(quantidadeTransacoes, 42L);

        DeteccaoSuspeitaSequencial sequencial = new DeteccaoSuspeitaSequencial();
        DeteccaoSuspeitaExecutorService semAfinidade = new DeteccaoSuspeitaExecutorService();
        DeteccaoSuspeitaExecutorAfinidade comAfinidade = new DeteccaoSuspeitaExecutorAfinidade(cpus, false);

        System.out.println("Aquecendo a JVM");
        for (int i = 0; i < AQUECIMENTOS; i++) {
            sequencial.detectar(lista);
            semAfinidade.detectar(lista, numeroThreads);
            comAfinidade.detectar(lista, numeroThreads);
        }

        System.out.println("Mapeamento thread - CPU:");
        new DeteccaoSuspeitaExecutorAfinidade(cpus, true).detectar(lista, numeroThreads);
        System.out.println();

        List<Long> temposSeq = new ArrayList<>();
        List<Long> temposSem = new ArrayList<>();
        List<Long> temposCom = new ArrayList<>();
        ResultadoSuspeitas resSeq = null, resSem = null, resCom = null;

        for (int i = 0; i < repeticoes; i++) {
            long t0 = System.nanoTime();
            resSeq = sequencial.detectar(lista);
            temposSeq.add(System.nanoTime() - t0);

            t0 = System.nanoTime();
            resSem = semAfinidade.detectar(lista, numeroThreads);
            temposSem.add(System.nanoTime() - t0);

            t0 = System.nanoTime();
            resCom = comAfinidade.detectar(lista, numeroThreads);
            temposCom.add(System.nanoTime() - t0);
        }

        boolean consistente = resSeq.getTotalSuspeitas() == resSem.getTotalSuspeitas()
                && resSeq.getTotalSuspeitas() == resCom.getTotalSuspeitas()
                && resSeq.getSuspeitas().size() == resCom.getSuspeitas().size();

        resSeq.exibirValores();
        System.out.println("Resultados idênticos nas 3 versões: " + (consistente ? "SIM" : "NÃO"));
        System.out.println();

        double ts = medianaMs(temposSeq);
        double tsem = medianaMs(temposSem);
        double tcom = medianaMs(temposCom);

        System.out.printf("%-28s %12s %10s %12s%n", "Versão", "Tempo (ms)", "Speedup", "Eficiência");
        System.out.printf("%-28s %12.2f %10s %12s%n", "Sequencial", ts, "1,00", "-");
        linha("Executor (sem afinidade)", tsem, ts, numeroThreads);
        linha("Executor + Affinity", tcom, ts, numeroThreads);
        System.out.println("(tempos = mediana de " + repeticoes + " execuções)");
    }

    private static void linha(String nome, double tempo, double tempoSequencial, int threads) {
        double speedup = tempoSequencial / tempo;
        double eficiencia = speedup / threads * 100.0;
        System.out.printf("%-28s %12.2f %10.2f %11.1f%%%n", nome, tempo, speedup, eficiencia);
    }

    private static double medianaMs(List<Long> temposNs) {
        List<Long> copia = new ArrayList<>(temposNs);
        Collections.sort(copia);
        int n = copia.size();
        double ns = (n % 2 == 1) ? copia.get(n / 2) : (copia.get(n / 2 - 1) + copia.get(n / 2)) / 2.0;
        return ns / 1_000_000.0;
    }

    private static int[] lerCpus(String texto) {
        String[] partes = texto.split(",");
        int[] cpus = new int[partes.length];
        for (int i = 0; i < partes.length; i++) {
            cpus[i] = Integer.parseInt(partes[i].trim());
        }
        return cpus;
    }
}
