import warehouse.controllers.SistemaController;
import warehouse.presentation.ConsoleUI;
import warehouse.services.DataManager;

/**
 * Classe principal do Sistema de Gestão de Armazém
 * Implementa os casos de uso Startup e Shutdown
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE GESTÃO DE ARMAZÉM - PCO 2024/2025          ║");
        System.out.println("║            Universidade dos Açores - FCT                   ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();

        // Inicializa o controller
        SistemaController controller = new SistemaController();

        // Inicializa o gestor de dados
        DataManager dataManager = new DataManager();

        // UC STARTUP: Carrega dados do ficheiro
        System.out.println("=== STARTUP: A carregar dados do sistema ===");
        dataManager.carregarDados(controller);
        System.out.println();

        // Adiciona shutdown hook para guardar dados ao sair
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\n=== SHUTDOWN: A guardar dados do sistema ===");
            dataManager.guardarDados(controller);
            System.out.println("Sistema encerrado com sucesso!");
        }));

        // Inicia a interface de consola
        ConsoleUI ui = new ConsoleUI(controller);
        ui.iniciar();
    }
}