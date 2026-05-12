package termico;

/**
 * Componente (Component) — Interface do Padrão Composite.
 *
 * <p>Define o contrato uniforme para todos os elementos do sistema térmico,
 * sejam eles sensores individuais (Folha) ou zonas de monitoramento compostas
 * (Composto). Qualquer cliente que interaja com {@code ElementoTermico} não
 * precisa saber com qual tipo concreto está lidando.</p>
 *
 * <p><b>Padrão:</b> Composite — Papel: Component</p>
 *
 * @author  Arquiteto de Software — Câmara Fria Inteligente (TCC)
 * @version 1.0
 */
public interface ElementoTermico {

    /**
     * Retorna a temperatura representativa deste elemento.
     *
     * <ul>
     *   <li>Para um {@link SensorIndividual}, retorna a leitura direta do hardware.</li>
     *   <li>Para uma {@link ZonaMonitoramento}, retorna a <em>média ponderada</em>
     *       de todos os sub-elementos contidos.</li>
     * </ul>
     *
     * @return temperatura em graus Celsius (°C)
     */
    double getTemperatura();

    /**
     * Retorna um identificador legível do elemento, útil para exibição
     * em dashboards industriais e logs de telemetria.
     *
     * @return nome do elemento
     */
    String getNome();
}
