
public class LegacyLogger {

    /**
     * Registra uma mensagem no console.
     *
     * @param level nível do log (ex.: "INFO", "ERROR")
     * @param text  conteúdo da mensagem
     */
    public void log(String level, String text) {
        System.out.println("[" + level + "] " + text);
    }
}