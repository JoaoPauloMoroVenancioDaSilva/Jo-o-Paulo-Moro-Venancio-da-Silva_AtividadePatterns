
public class Main {
    public static void main(String[] args) {

        // Computador básico
        Computador basico = new ComputadorBuilder()
                .setProcessador("Intel Core i3-12100")
                .setMemoriaRam("8GB DDR4")
                .setArmazenamento("256GB SSD")
                .build();

        // Computador gamer
        Computador gamer = new ComputadorBuilder()
                .setProcessador("Intel Core i9-13900K")
                .setMemoriaRam("32GB DDR5")
                .setArmazenamento("1TB SSD NVMe")
                .setPlacaVideo("NVIDIA RTX 4080")
                .build();

        System.out.println("=== Computador Básico ===");
        System.out.println(basico);

        System.out.println();

        System.out.println("=== Computador Gamer ===");
        System.out.println(gamer);
    }
}