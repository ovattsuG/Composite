package termico;

/**
 * Ponto de entrada — demonstração do Padrão Composite aplicado ao sistema de
 * gerenciamento térmico da Câmara Fria Inteligente.
 *
 * <h2>Estrutura da árvore montada</h2>
 * <pre>
 * Câmara Principal
 * ├── Zona Norte
 * │   ├── Sensor-NTC-Norte-A1   (-18.5 °C)
 * │   ├── Sensor-NTC-Norte-A2   (-17.8 °C)
 * │   └── Sensor-PT100-Norte-B1 (-19.2 °C)
 * └── Zona Sul
 *     ├── Prateleira Sul-01 (subzona)
 *     │   ├── Sensor-NTC-Sul-P1-01 (-15.3 °C)
 *     │   └── Sensor-NTC-Sul-P1-02 (-16.1 °C)
 *     └── Prateleira Sul-02 (subzona)
 *         ├── Sensor-NTC-Sul-P2-01 (-20.4 °C)
 *         └── Sensor-PT100-Sul-P2-02 (-21.0 °C)
 * </pre>
 *
 * <p>Todos os comandos {@code getTemperatura()} são enviados à raiz
 * {@code camaraPrincipal}, que delega recursivamente às subzonas e sensores,
 * demonstrando a transparência do padrão Composite.</p>
 *
 * @author  Arquiteto de Software — Câmara Fria Inteligente (TCC)
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {

        // =====================================================================
        // 1. FOLHAS — Criação dos sensores individuais (Leaf)
        // =====================================================================

        // -- Zona Norte --
        SensorIndividual sensorNorteA1  = new SensorIndividual("Sensor-NTC-Norte-A1",   -18.5);
        SensorIndividual sensorNorteA2  = new SensorIndividual("Sensor-NTC-Norte-A2",   -17.8);
        SensorIndividual sensorNorteB1  = new SensorIndividual("Sensor-PT100-Norte-B1", -19.2);

        // -- Prateleira Sul-01 --
        SensorIndividual sensorSulP1_01 = new SensorIndividual("Sensor-NTC-Sul-P1-01",  -15.3);
        SensorIndividual sensorSulP1_02 = new SensorIndividual("Sensor-NTC-Sul-P1-02",  -16.1);

        // -- Prateleira Sul-02 --
        SensorIndividual sensorSulP2_01 = new SensorIndividual("Sensor-NTC-Sul-P2-01",  -20.4);
        SensorIndividual sensorSulP2_02 = new SensorIndividual("Sensor-PT100-Sul-P2-02",-21.0);

        // =====================================================================
        // 2. COMPOSTOS — Montagem da árvore hierárquica de zonas (Composite)
        // =====================================================================

        // -- Zona Norte (filhos diretos: 3 sensores) --
        ZonaMonitoramento zonaNorte = new ZonaMonitoramento("Zona Norte — Corredor Criogênico");
        zonaNorte.adicionarElemento(sensorNorteA1);
        zonaNorte.adicionarElemento(sensorNorteA2);
        zonaNorte.adicionarElemento(sensorNorteB1);

        // -- Prateleiras da Zona Sul (subzonas) --
        ZonaMonitoramento pratSul01 = new ZonaMonitoramento("Prateleira Sul-01");
        pratSul01.adicionarElemento(sensorSulP1_01);
        pratSul01.adicionarElemento(sensorSulP1_02);

        ZonaMonitoramento pratSul02 = new ZonaMonitoramento("Prateleira Sul-02");
        pratSul02.adicionarElemento(sensorSulP2_01);
        pratSul02.adicionarElemento(sensorSulP2_02);

        // -- Zona Sul (filhos: 2 subzonas/prateleiras) --
        ZonaMonitoramento zonaSul = new ZonaMonitoramento("Zona Sul — Área de Armazenagem");
        zonaSul.adicionarElemento(pratSul01);
        zonaSul.adicionarElemento(pratSul02);

        // -- Raiz da árvore: Câmara Principal --
        ZonaMonitoramento camaraPrincipal = new ZonaMonitoramento("Câmara Principal — Frio Industrial");
        camaraPrincipal.adicionarElemento(zonaNorte);
        camaraPrincipal.adicionarElemento(zonaSul);

        // =====================================================================
        // 3. RELATÓRIO DE TELEMETRIA — Leitura uniforme via interface
        // =====================================================================

        String linha = "═".repeat(65);

        System.out.println();
        System.out.println("╔" + linha + "╗");
        System.out.println("║       SISTEMA DE MONITORAMENTO TÉRMICO — CÂMARA FRIA          ║");
        System.out.println("║              Padrão de Projeto: Composite                     ║");
        System.out.println("╚" + linha + "╝");
        System.out.println();

        // Hierarquia completa (recursiva)
        System.out.println("┌─ HIERARQUIA COMPLETA DE DISPOSITIVOS ──────────────────────────");
        System.out.print(camaraPrincipal.exibirHierarquia(0));
        System.out.println("└────────────────────────────────────────────────────────────────");
        System.out.println();

        // Leitura via interface (transparência do padrão Composite)
        System.out.println("┌─ LEITURAS VIA INTERFACE ElementoTermico (Polimorfismo) ────────");
        System.out.printf("│  %-40s → %.2f °C%n",
                          camaraPrincipal.getNome(), camaraPrincipal.getTemperatura());
        System.out.printf("│  %-40s → %.2f °C%n",
                          zonaNorte.getNome(), zonaNorte.getTemperatura());
        System.out.printf("│  %-40s → %.2f °C%n",
                          zonaSul.getNome(), zonaSul.getTemperatura());
        System.out.printf("│  %-40s → %.2f °C%n",
                          pratSul01.getNome(), pratSul01.getTemperatura());
        System.out.printf("│  %-40s → %.2f °C%n",
                          pratSul02.getNome(), pratSul02.getTemperatura());
        System.out.printf("│  %-40s → %.2f °C%n",
                          sensorNorteA1.getNome(), sensorNorteA1.getTemperatura());
        System.out.println("└────────────────────────────────────────────────────────────────");
        System.out.println();

        // Verificação de limiar de segurança (usa a mesma interface para ambos os tipos)
        System.out.println("┌─ VERIFICAÇÃO DE LIMIAR DE SEGURANÇA (< -22.0 °C) ─────────────");
        ElementoTermico[] elementosVerificados = {
            camaraPrincipal, zonaNorte, zonaSul, pratSul01, pratSul02,
            sensorNorteA1, sensorNorteA2, sensorNorteB1,
            sensorSulP1_01, sensorSulP1_02, sensorSulP2_01, sensorSulP2_02
        };
        final double LIMIAR_CRITICO = -22.0;
        for (ElementoTermico e : elementosVerificados) {
            String status = e.getTemperatura() < LIMIAR_CRITICO ? "⚠ ALERTA" : "✔ OK";
            System.out.printf("│  %-40s %.2f °C  [%s]%n",
                              e.getNome(), e.getTemperatura(), status);
        }
        System.out.println("└────────────────────────────────────────────────────────────────");
        System.out.println();

        System.out.printf("  ✅ Temperatura média da Câmara Principal: %.4f °C%n%n",
                          camaraPrincipal.getTemperatura());
    }
}
