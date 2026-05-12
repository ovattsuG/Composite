package termico;

/**
 * Folha (Leaf) — Elemento terminal do Padrão Composite.
 *
 * <p>Representa um único sensor de temperatura físico instalado na câmara fria.
 * Por ser uma <em>folha</em>, não possui filhos e encapsula diretamente a
 * leitura de hardware fornecida no momento de sua criação ou atualização.</p>
 *
 * <p>Exemplos de uso industrial: sensor NTC, PT100, sensor DHT22 acoplado
 * a um microcontrolador ESP32 ou Raspberry Pi.</p>
 *
 * <p><b>Padrão:</b> Composite — Papel: Leaf</p>
 *
 * @author  Arquiteto de Software — Câmara Fria Inteligente (TCC)
 * @version 1.0
 */
public class SensorIndividual implements ElementoTermico {

    /** Identificador único do sensor (ex.: "S-NTC-001"). */
    private final String nome;

    /** Leitura atual proveniente do hardware de aquisição de dados. */
    private double temperaturaAtual;

    /**
     * Constrói um sensor com identificação e leitura inicial de hardware.
     *
     * @param nome             rótulo do sensor (ex.: "Sensor-NTC-Prateleira-A1")
     * @param temperaturaAtual leitura inicial em graus Celsius
     */
    public SensorIndividual(String nome, double temperaturaAtual) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do sensor não pode ser nulo ou vazio.");
        }
        this.nome = nome;
        this.temperaturaAtual = temperaturaAtual;
    }

    /**
     * Simula a atualização da leitura via protocolo de aquisição de dados
     * (ex.: I²C, SPI, MQTT).
     *
     * @param novaLeitura nova temperatura capturada pelo hardware em °C
     */
    public void atualizarLeitura(double novaLeitura) {
        this.temperaturaAtual = novaLeitura;
    }

    /**
     * {@inheritDoc}
     *
     * <p>Para o sensor individual, retorna diretamente a leitura de hardware
     * sem qualquer agregação.</p>
     */
    @Override
    public double getTemperatura() {
        return temperaturaAtual;
    }

    /** {@inheritDoc} */
    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return String.format("[Sensor] %-35s | %.2f °C", nome, temperaturaAtual);
    }
}
