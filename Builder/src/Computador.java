
public class Computador {

    private final String processador;
    private final String memoriaRam;
    private final String armazenamento;
    private final String placaVideo;          // opcional
    private final String sistemaOperacional;  // opcional

    Computador(String processador, String memoriaRam, String armazenamento, String placaVideo, String sistemaOperacional) {
        this.processador        = processador;
        this.memoriaRam         = memoriaRam;
        this.armazenamento      = armazenamento;
        this.placaVideo         = placaVideo;
        this.sistemaOperacional = sistemaOperacional;

    }

    public String getProcessador()        {
        return processador;
    }

    public String getMemoriaRam()         {
        return memoriaRam;
    }

    public String getArmazenamento()      {
        return armazenamento;
    }

    public String getPlacaVideo()         {
        return placaVideo;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("┌─────────────────────────────┐\n");
        sb.append("│  Computador                 │\n");
        sb.append("├─────────────────────────────┤\n");
        sb.append(String.format("│  Processador : %s%n", processador));
        sb.append(String.format("│  RAM         : %s%n", memoriaRam));
        sb.append(String.format("│  Armazenamento: %s%n", armazenamento));

        if (placaVideo != null)
            sb.append(String.format("│  Placa vídeo : %s%n", placaVideo));

        if (sistemaOperacional != null)
            sb.append(String.format("│  S.O.        : %s%n", sistemaOperacional));

        sb.append("└─────────────────────────────┘");
        return sb.toString();
    }
}