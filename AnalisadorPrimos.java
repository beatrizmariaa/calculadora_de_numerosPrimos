import java.util.ArrayList;
import java.util.List;

/**
 * APS - Análise de Algoritmos: Números Primos
 * Curso: Sistemas de Informação
 * Linguagem: Java 25
 *
 * Este programa compara três métodos para verificar e gerar números primos:
 * 1. Força Bruta
 * 2. Método Otimizado (raiz quadrada)
 * 3. Crivo de Eratóstenes
 *
 * Autor: Beatriz
 * Data: Novembro/2025
 */

public class AnalisadorPrimos {

    // Novo estilo Java 25: método main simplificado
    public static void main(String... args) {

        // -------------------------------------------
        // CONFIGURAÇÃO DOS TESTES
        // -------------------------------------------
        var testesPrimos = new int[]{97, 1_000_003};   // números primos
        var testesCompostos = new int[]{1_000_000};    // número composto
        var limiteCrivo = 100_000;                     // limite do crivo
        var repeticoes = 5;                            // quantidade de repetições

        // -------------------------------------------
        // FASE 1 - TESTE DE PRIMALIDADE (FORÇA BRUTA)
        // -------------------------------------------
        System.out.println("=== Teste de primalidade (Força Bruta) ===");
        for (var n : testesPrimos) {
            var media = medirMediaTempoBoolean(() -> isPrimoForcaBruta(n), repeticoes);
            System.out.printf("isPrimoForcaBruta(%d) média: %d ns -> resultado: %b%n",
                    n, media, isPrimoForcaBruta(n));
        }

        // -------------------------------------------
        // FASE 2 - TESTE DE PRIMALIDADE (OTIMIZADO)
        // -------------------------------------------
        System.out.println("\n=== Teste de primalidade (Otimizado) ===");
        for (var n : testesPrimos) {
            var media = medirMediaTempoBoolean(() -> isPrimoOtimizado(n), repeticoes);
            System.out.printf("isPrimoOtimizado(%d) média: %d ns -> resultado: %b%n",
                    n, media, isPrimoOtimizado(n));
        }

        // -------------------------------------------
        // TESTE COMPOSTO PARA COMPARAÇÃO
        // -------------------------------------------
        System.out.println("\n=== Teste com número composto ===");
        for (var n : testesCompostos) {
            var mediaFB = medirMediaTempoBoolean(() -> isPrimoForcaBruta(n), repeticoes);
            var mediaOpt = medirMediaTempoBoolean(() -> isPrimoOtimizado(n), repeticoes);
            System.out.printf("n=%d -> ForçaBruta: %d ns, Otimizado: %d ns%n",
                    n, mediaFB, mediaOpt);
        }

        // -------------------------------------------
        // FASE 3 - CRIVO DE ERATÓSTENES
        // -------------------------------------------
        System.out.println("\n=== Crivo de Eratóstenes ===");
        var start = System.nanoTime();
        var primos = gerarPrimosComCrivo(limiteCrivo);
        var end = System.nanoTime();

        System.out.printf("Gerados %d primos até %d em %d ns%n",
                primos.size(), limiteCrivo, (end - start));

        // Mostrar primeiros 20 primos (para conferência)
        System.out.println("Primeiros 20 primos gerados:");
        for (int i = 0; i < Math.min(20, primos.size()); i++) {
            System.out.print(primos.get(i) + (i < 19 ? ", " : "\n"));
        }
    }

    // -------------------------------------------------------
    // FASE 1 - MÉTODO DE FORÇA BRUTA
    // -------------------------------------------------------
    public static boolean isPrimoForcaBruta(int n) {
        if (n < 2) return false;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // -------------------------------------------------------
    // FASE 2 - MÉTODO OTIMIZADO (RAIZ QUADRADA)
    // -------------------------------------------------------
    public static boolean isPrimoOtimizado(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false; // elimina pares
        var limite = (int) Math.sqrt(n);
        for (int i = 3; i <= limite; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // -------------------------------------------------------
    // FASE 3 - CRIVO DE ERATÓSTENES
    // -------------------------------------------------------
    public static List<Integer> gerarPrimosComCrivo(int limite) {
        var resultado = new ArrayList<Integer>();
        if (limite < 2) return resultado;

        var crivo = new boolean[limite + 1];
        for (int i = 2; i * i <= limite; i++) {
            if (!crivo[i]) {
                for (int j = i * i; j <= limite; j += i) {
                    crivo[j] = true; // marca como composto
                }
            }
        }

        for (int i = 2; i <= limite; i++) {
            if (!crivo[i]) resultado.add(i);
        }
        return resultado;
    }

    // -------------------------------------------------------
    // FUNÇÃO AUXILIAR PARA MEDIR TEMPO
    // -------------------------------------------------------
    @FunctionalInterface
    interface BooleanSupplier {
        boolean get();
    }

    public static long medirMediaTempoBoolean(BooleanSupplier f, int repeticoes) {
        long soma = 0;
        for (int i = 0; i < repeticoes; i++) {
            var start = System.nanoTime();
            f.get();
            var end = System.nanoTime();
            soma += (end - start);
        }
        return soma / repeticoes;
    }
}
