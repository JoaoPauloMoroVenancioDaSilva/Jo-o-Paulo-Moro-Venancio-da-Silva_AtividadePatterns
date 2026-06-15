
public class ComputadorBuilder {

    // Campos obrigatórios
    private String processador;
    private String memoriaRam;
    private String armazenamento;

    // Campos opcionais
    private String placaVideo         = null;
    private String sistemaOperacional = null;


    public ComputadorBuilder setProcessador(String processador) {
        this.processador = processador;
        return this;
    }

    public ComputadorBuilder setMemoriaRam(String memoriaRam) {
        this.memoriaRam = memoriaRam;
        return this;
    }

    public ComputadorBuilder setArmazenamento(String armazenamento) {
        this.armazenamento = armazenamento;
        return this;
    }

    public ComputadorBuilder setPlacaVideo(String placaVideo) {
        this.placaVideo = placaVideo;
        return this;
    }

    public ComputadorBuilder setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
        return this;
    }


    public Computador build() {
        if (processador == null || processador.isBlank())
            throw new IllegalStateException("Processador é obrigatório.");

        if (memoriaRam == null || memoriaRam.isBlank())
            throw new IllegalStateException("Memória RAM é obrigatória.");

        if (armazenamento == null || armazenamento.isBlank())
            throw new IllegalStateException("Armazenamento é obrigatório.");

        return new Computador(processador, memoriaRam, armazenamento,
                placaVideo, sistemaOperacional);
    }
}