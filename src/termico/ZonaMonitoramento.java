package termico;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Composto (Composite) — Nó intermediário ou raiz do Padrão Composite.
 *
 * <p>Representa uma zona lógica de monitoramento térmico — por exemplo,
 * "Zona Norte", "Prateleira A" ou "Câmara Principal". Uma zona agrupa
 * {@link ElementoTermico}s filhos que podem ser tanto {@link SensorIndividual}s
 * quanto outras {@code ZonaMonitoramento}s, formando uma <em>árvore
 * hierárquica</em> ilimitada.</p>
 *
 * <p>A temperatura de uma zona é calculada como a <strong>média aritmética</strong>
 * das temperaturas de todos os seus filhos diretos, de forma recursiva — cada
 * filho que for também uma zona delegará o cálculo aos seus próprios filhos.</p>
 *
 * <p><b>Padrão:</b> Composite — Papel: Composite</p>
 *
 * @author  Arquiteto de Software — Câmara Fria Inteligente (TCC)
 * @version 1.0
 */
public class ZonaMonitoramento implements ElementoTermico {

    /** Identificador descritivo da zona (ex.: "Zona Norte — Corredor Criogênico"). */
    private final String nome;

    /**
     * Filhos desta zona. Graças ao polimorfismo de {@link ElementoTermico},
     * a lista pode conter livremente sensores e subzonas.
     */
    private final List<ElementoTermico> elementos;

    /**
     * Cria uma zona de monitoramento inicialmente vazia.
     *
     * @param nome identificador da zona; não pode ser nulo ou vazio
     * @throws IllegalArgumentException se {@code nome} for inválido
     */
    public ZonaMonitoramento(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da zona não pode ser nulo ou vazio.");
        }
        this.nome = nome;
        this.elementos = new ArrayList<>();
    }

    // -------------------------------------------------------------------------
    // Gerenciamento de filhos
    // -------------------------------------------------------------------------

    /**
     * Adiciona um {@link ElementoTermico} (sensor ou subzona) a esta zona.
     *
     * @param elemento elemento a ser incorporado; não pode ser {@code null}
     * @throws IllegalArgumentException se {@code elemento} for nulo
     */
    public void adicionarElemento(ElementoTermico elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Não é possível adicionar um elemento nulo à zona.");
        }
        elementos.add(elemento);
    }

    /**
     * Remove um {@link ElementoTermico} desta zona, se existir.
     *
     * @param elemento elemento a ser removido
     * @return {@code true} se o elemento existia e foi removido
     */
    public boolean removerElemento(ElementoTermico elemento) {
        return elementos.remove(elemento);
    }

    /**
     * Retorna uma visão imutável dos filhos desta zona, ideal para
     * iteração segura em dashboards de telemetria.
     *
     * @return lista não-modificável de {@link ElementoTermico}
     */
    public List<ElementoTermico> getElementos() {
        return Collections.unmodifiableList(elementos);
    }

    // -------------------------------------------------------------------------
    // Implementação da interface ElementoTermico
    // -------------------------------------------------------------------------

    /**
     * {@inheritDoc}
     *
     * <p>Calcula a <strong>média aritmética recursiva</strong> das temperaturas
     * de todos os filhos diretos. Caso a zona esteja vazia, retorna {@code 0.0}
     * para evitar divisão por zero.</p>
     *
     * @return média das temperaturas em °C, ou {@code 0.0} se não houver filhos
     */
    @Override
    public double getTemperatura() {
        if (elementos.isEmpty()) {
            return 0.0;
        }
        double soma = elementos.stream()
                               .mapToDouble(ElementoTermico::getTemperatura)
                               .sum();
        return soma / elementos.size();
    }

    /** {@inheritDoc} */
    @Override
    public String getNome() {
        return nome;
    }

    // -------------------------------------------------------------------------
    // Exibição hierárquica — útil para logs e dashboards
    // -------------------------------------------------------------------------

    /**
     * Gera uma representação hierárquica desta zona e de todos os seus
     * descendentes, indentados por nível, como em um relatório de telemetria.
     *
     * @param nivel profundidade atual na árvore (use {@code 0} na chamada raiz)
     * @return string formatada multi-linha
     */
    public String exibirHierarquia(int nivel) {
        String recuo = "  ".repeat(nivel);
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s[Zona] %-35s | Média: %.2f °C%n",
                                recuo, nome, getTemperatura()));
        for (ElementoTermico e : elementos) {
            if (e instanceof ZonaMonitoramento zona) {
                sb.append(zona.exibirHierarquia(nivel + 1));
            } else {
                sb.append(recuo).append("  ").append(e).append(System.lineSeparator());
            }
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format("[Zona] %-35s | Média: %.2f °C", nome, getTemperatura());
    }
}
