package warehouse.presentation;

import java.util.Scanner;

/**
 * Classe auxiliar para menus e inputs
 * Centraliza funções comuns de UI
 */
public class MenuHelper {
    private Scanner scanner;

    public MenuHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Limpa a tela (simulado)
     */
    public void limparTela() {
        System.out.println("\n\n\n");
    }

    /**
     * Pausa até o usuário pressionar Enter
     */
    public void pausar() {
        System.out.println("\nPressione ENTER para continuar...");
        scanner.nextLine();
    }

    /**
     * Exibe cabeçalho
     */
    public void exibirCabecalho(String titulo) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  " + titulo);
        System.out.println("=".repeat(60));
    }

    /**
     * Exibe menu
     */
    public void exibirMenu(String[] opcoes) {
        System.out.println();
        for (int i = 0; i < opcoes.length; i++) {
            System.out.println("  " + (i + 1) + ". " + opcoes[i]);
        }
        System.out.println("  0. Voltar/Sair");
        System.out.print("\nEscolha uma opção: ");
    }

    /**
     * Lê uma opção do menu
     */
    public int lerOpcao() {
        try {
            int opcao = Integer.parseInt(scanner.nextLine().trim());
            return opcao;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Lê string
     */
    public String lerString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Lê inteiro
     */
    public int lerInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite um número inteiro.");
            }
        }
    }

    /**
     * Lê long
     */
    public long lerLong(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite um número.");
            }
        }
    }

    /**
     * Lê boolean (S/N)
     */
    public boolean lerBoolean(String prompt) {
        while (true) {
            System.out.print(prompt + " (S/N): ");
            String resposta = scanner.nextLine().trim().toUpperCase();
            if (resposta.equals("S")) return true;
            if (resposta.equals("N")) return false;
            System.out.println("Opção inválida! Digite S ou N.");
        }
    }

    /**
     * Lê data no formato dd/MM/yyyy
     */
    public java.time.LocalDate lerData(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + " (dd/MM/yyyy): ");
                String dataStr = scanner.nextLine().trim();
                String[] partes = dataStr.split("/");
                return java.time.LocalDate.of(
                        Integer.parseInt(partes[2]),
                        Integer.parseInt(partes[1]),
                        Integer.parseInt(partes[0])
                );
            } catch (Exception e) {
                System.out.println("Data inválida! Use o formato dd/MM/yyyy.");
            }
        }
    }

    /**
     * Exibe mensagem de sucesso
     */
    public void sucesso(String mensagem) {
        System.out.println("\n✓ " + mensagem);
    }

    /**
     * Exibe mensagem de erro
     */
    public void erro(String mensagem) {
        System.out.println("\n✗ ERRO: " + mensagem);
    }

    /**
     * Exibe mensagem de aviso
     */
    public void aviso(String mensagem) {
        System.out.println("\n⚠ AVISO: " + mensagem);
    }

    /**
     * Confirma ação
     */
    public boolean confirmar(String mensagem) {
        return lerBoolean("\n" + mensagem);
    }
}