package warehouse.presentation;

import warehouse.controllers.SistemaController;
import warehouse.domain.users.*;
import warehouse.domain.products.*;
import warehouse.domain.stock.*;
import warehouse.domain.reception.*;
import warehouse.domain.orders.*;
import warehouse.domain.expedition.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Interface de Consola para o Sistema de Armazém
 * Implementa todos os casos de uso através de menus interativos
 */
public class ConsoleUI {
    private SistemaController controller;
    private Scanner scanner;
    private MenuHelper menu;
    private boolean executando;

    public ConsoleUI(SistemaController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
        this.menu = new MenuHelper(scanner);
        this.executando = true;
    }

    /**
     * Inicia a interface
     */
    public void iniciar() {
        menu.exibirCabecalho("SISTEMA DE GESTÃO DE ARMAZÉM");
        System.out.println("\nBem-vindo ao Sistema de Gestão de Armazém!");

        while (executando) {
            if (!controller.isAutenticado()) {
                menuLogin();
            } else {
                menuPrincipal();
            }
        }

        System.out.println("\nObrigado por usar o Sistema de Gestão de Armazém!");
        scanner.close();
    }

    // ========== LOGIN ==========

    private void menuLogin() {
        menu.exibirCabecalho("AUTENTICAÇÃO");

        String[] opcoes = {"Iniciar Sessão", "Sair do Sistema"};
        menu.exibirMenu(opcoes);

        int opcao = menu.lerOpcao();

        switch (opcao) {
            case 1: iniciarSessao(); break;
            case 0: executando = false; break;
            default: menu.erro("Opção inválida!");
        }
    }

    private void iniciarSessao() {
        menu.exibirCabecalho("INICIAR SESSÃO");

        String nomeUtilizador = menu.lerString("Nome de utilizador: ");
        String password = menu.lerString("Password: ");

        if (controller.iniciarSessao(nomeUtilizador, password)) {
            menu.sucesso("Login efetuado com sucesso!");
            menu.sucesso("Bem-vindo, " + controller.getUtilizadorAutenticado().getPrimeiroNome() + "!");
            menu.pausar();
        } else {
            menu.erro("Credenciais inválidas!");
            menu.pausar();
        }
    }

    // ========== MENU PRINCIPAL ==========

    private void menuPrincipal() {
        Utilizador user = controller.getUtilizadorAutenticado();

        menu.limparTela();
        menu.exibirCabecalho("MENU PRINCIPAL - " + user.getPapel());
        System.out.println("Utilizador: " + user.getNomeUtilizador());

        if (user instanceof Administrador) {
            menuAdministrador();
        } else if (user instanceof OperadorRecepcao) {
            menuOperadorRecepcao();
        } else if (user instanceof OperadorArmazem) {
            menuOperadorArmazem();
        } else if (user instanceof OperadorSelecao) {
            menuOperadorSelecao();
        } else if (user instanceof GestorLogistico) {
            menuGestorLogistico();
        }
    }

    // ========== MENU ADMINISTRADOR ==========

    private void menuAdministrador() {
        String[] opcoes = {
                "Registar Utilizador",
                "Criar Fornecedor",
                "Consultar Fornecedores",
                "Criar Produto",
                "Consultar Produtos",
                "Editar Produto",
                "Remover Produto",
                "Gerir Lojas",
                "Gerir Localizações",
                "Terminar Sessão"
        };

        menu.exibirMenu(opcoes);
        int opcao = menu.lerOpcao();

        switch (opcao) {
            case 1: uc02RegistarUtilizador(); break;
            case 2: uc03CriarFornecedor(); break;
            case 3: uc04ConsultarFornecedores(); break;
            case 4: uc05CriarProduto(); break;
            case 5: uc06ConsultarProdutos(); break;
            case 6: uc17EditarProduto(); break;
            case 7: uc18RemoverProduto(); break;
            case 8: uc22GerirLojas(); break;
            case 9: uc23GerirLocalizacoes(); break;
            case 10: controller.fimInicioSessao(); menu.sucesso("Sessão terminada!"); break;
            case 0: controller.fimInicioSessao(); break;
            default: menu.erro("Opção inválida!");
        }

        if (opcao != 0 && opcao != 10) menu.pausar();
    }

    // ========== MENU OPERADOR RECEÇÃO ==========

    private void menuOperadorRecepcao() {
        String[] opcoes = {
                "Registar Receção de Mercadoria",
                "Consultar Receções",
                "Terminar Sessão"
        };

        menu.exibirMenu(opcoes);
        int opcao = menu.lerOpcao();

        switch (opcao) {
            case 1: uc07RegistarRecepcao(); break;
            case 2: uc08ConsultarRecepcoes(); break;
            case 3: controller.fimInicioSessao(); menu.sucesso("Sessão terminada!"); break;
            case 0: controller.fimInicioSessao(); break;
            default: menu.erro("Opção inválida!");
        }

        if (opcao != 0 && opcao != 3) menu.pausar();
    }

    // ========== MENU OPERADOR ARMAZÉM ==========

    private void menuOperadorArmazem() {
        String[] opcoes = {
                "Mover Expedição",
                "Criar Ajuste de Stock",
                "Expedir Encomenda",
                "Consultar Inventário por Localização",
                "Terminar Sessão"
        };

        menu.exibirMenu(opcoes);
        int opcao = menu.lerOpcao();

        switch (opcao) {
            case 1: uc12MoverExpedicao(); break;
            case 2: uc16CriarAjusteStock(); break;
            case 3: uc21ExpedirEncomenda(); break;
            case 4: uc11ConsultarInventario(); break;
            case 5: controller.fimInicioSessao(); menu.sucesso("Sessão terminada!"); break;
            case 0: controller.fimInicioSessao(); break;
            default: menu.erro("Opção inválida!");
        }

        if (opcao != 0 && opcao != 5) menu.pausar();
    }

    // ========== MENU OPERADOR SELEÇÃO ==========

    private void menuOperadorSelecao() {
        String[] opcoes = {
                "Preparar Expedição",
                "Consultar Encomendas",
                "Terminar Sessão"
        };

        menu.exibirMenu(opcoes);
        int opcao = menu.lerOpcao();

        switch (opcao) {
            case 1: uc10PrepararExpedicao(); break;
            case 2: consultarEncomendas(); break;
            case 3: controller.fimInicioSessao(); menu.sucesso("Sessão terminada!"); break;
            case 0: controller.fimInicioSessao(); break;
            default: menu.erro("Opção inválida!");
        }

        if (opcao != 0 && opcao != 3) menu.pausar();
    }

    // ========== MENU GESTOR LOGÍSTICO ==========

    private void menuGestorLogistico() {
        String[] opcoes = {
                "Registar Encomenda de Loja",
                "Aprovar Ajuste de Stock",
                "Consultar Encomendas",
                "Terminar Sessão"
        };

        menu.exibirMenu(opcoes);
        int opcao = menu.lerOpcao();

        switch (opcao) {
            case 1: uc09RegistarEncomenda(); break;
            case 2: uc13AprovarAjusteStock(); break;
            case 3: consultarEncomendas(); break;
            case 4: controller.fimInicioSessao(); menu.sucesso("Sessão terminada!"); break;
            case 0: controller.fimInicioSessao(); break;
            default: menu.erro("Opção inválida!");
        }

        if (opcao != 0 && opcao != 4) menu.pausar();
    }

    // ========== UC02: REGISTAR UTILIZADOR ==========

    private void uc02RegistarUtilizador() {
        menu.exibirCabecalho("UC02 - REGISTAR UTILIZADOR");

        try {
            controller.iniciarRegisto();

            String primeiroNome = menu.lerString("Primeiro Nome: ");
            String ultimoNome = menu.lerString("Último Nome: ");
            String email = menu.lerString("Email: ");
            String nomeUtilizador = menu.lerString("Nome de Utilizador: ");
            String password = menu.lerString("Password: ");

            System.out.println("\nPapéis disponíveis:");
            System.out.println("1. Administrador");
            System.out.println("2. Operador de Receção");
            System.out.println("3. Operador de Armazém");
            System.out.println("4. Operador de Seleção");
            System.out.println("5. Gestor Logístico");

            int escolhaPapel = menu.lerInt("Escolha o papel (1-5): ");
            String papel = switch (escolhaPapel) {
                case 1 -> "Administrador";
                case 2 -> "OperadorRecepcao";
                case 3 -> "OperadorArmazem";
                case 4 -> "OperadorSelecao";
                case 5 -> "GestorLogistico";
                default -> null;
            };

            if (papel == null) {
                menu.erro("Papel inválido!");
                controller.cancelarRegisto();
                return;
            }

            if (!controller.inserirInformacoes(primeiroNome, ultimoNome, email,
                    nomeUtilizador, password, papel)) {
                menu.erro("Nome de utilizador já existe!");
                controller.cancelarRegisto();
                return;
            }

            // Mostrar resumo
            System.out.println("\n--- RESUMO ---");
            System.out.println("Nome: " + primeiroNome + " " + ultimoNome);
            System.out.println("Email: " + email);
            System.out.println("Utilizador: " + nomeUtilizador);
            System.out.println("Papel: " + papel);

            if (menu.confirmar("Confirmar registo?")) {
                Utilizador criado = controller.confirmarRegisto();
                menu.sucesso("Utilizador registado com sucesso! ID: " + criado.getId());
            } else {
                controller.cancelarRegisto();
                menu.aviso("Registo cancelado!");
            }

        } catch (Exception e) {
            menu.erro(e.getMessage());
            controller.cancelarRegisto();
        }
    }

    // ========== UC03: CRIAR FORNECEDOR ==========

    private void uc03CriarFornecedor() {
        menu.exibirCabecalho("UC03 - CRIAR FORNECEDOR");

        try {
            controller.criarFornecedor();

            String nome = menu.lerString("Nome do Fornecedor: ");
            String email = menu.lerString("Email (contacto logístico): ");
            String telefone = menu.lerString("Telefone: ");

            if (!controller.fornecerDadosFornecedor(nome, email, telefone)) {
                menu.erro("Já existe um fornecedor com este nome!");
                controller.cancelarCriacaoFornecedor();
                return;
            }

            // Mostrar resumo
            System.out.println("\n--- RESUMO ---");
            System.out.println("Nome: " + nome);
            System.out.println("Email: " + email);
            System.out.println("Telefone: " + telefone);

            if (menu.confirmar("Confirmar criação?")) {
                Fornecedor criado = controller.confirmarCriacaoFornecedor();
                menu.sucesso("Fornecedor criado com sucesso! ID: " + criado.getId());
            } else {
                controller.cancelarCriacaoFornecedor();
                menu.aviso("Criação cancelada!");
            }

        } catch (Exception e) {
            menu.erro(e.getMessage());
            controller.cancelarCriacaoFornecedor();
        }
    }

    // ========== UC04: CONSULTAR FORNECEDORES ==========

    private void uc04ConsultarFornecedores() {
        menu.exibirCabecalho("UC04 - CONSULTAR FORNECEDORES");

        List<Fornecedor> fornecedores = controller.listarTodosFornecedores();

        if (fornecedores.isEmpty()) {
            menu.aviso("Não há fornecedores registados!");
            return;
        }

        System.out.println("\n--- LISTA DE FORNECEDORES ---");
        for (Fornecedor f : fornecedores) {
            System.out.println("ID " + f.getId() + ": " + f);
        }
        System.out.println("\nTotal: " + fornecedores.size() + " fornecedores");
    }

    // ========== UC05: CRIAR PRODUTO ==========

    private void uc05CriarProduto() {
        menu.exibirCabecalho("UC05 - CRIAR PRODUTO");

        try {
            controller.criarProduto();

            String sku = menu.lerString("SKU (código): ");
            String nome = menu.lerString("Nome do Produto: ");
            String unidadeMedida = menu.lerString("Unidade de Medida (ex: kg, litros, unidade): ");
            String restricoes = menu.lerString("Restrições (ex: frio, perigoso) [Enter para nenhuma]: ");
            boolean exigeValidade = menu.lerBoolean("Exige validade?");

            if (!controller.fornecerDadosProduto(sku, nome, unidadeMedida, restricoes, exigeValidade)) {
                menu.erro("Já existe um produto com este SKU!");
                controller.cancelarCriacaoProduto();
                return;
            }

            // Mostrar resumo
            System.out.println("\n--- RESUMO ---");
            System.out.println("SKU: " + sku);
            System.out.println("Nome: " + nome);
            System.out.println("Unidade: " + unidadeMedida);
            System.out.println("Restrições: " + (restricoes.isEmpty() ? "Nenhuma" : restricoes));
            System.out.println("Exige Validade: " + (exigeValidade ? "Sim" : "Não"));

            if (menu.confirmar("Confirmar criação?")) {
                Product criado = controller.confirmarCriacaoProduto();
                menu.sucesso("Produto criado com sucesso! ID: " + criado.getId());
            } else {
                controller.cancelarCriacaoProduto();
                menu.aviso("Criação cancelada!");
            }

        } catch (Exception e) {
            menu.erro(e.getMessage());
            controller.cancelarCriacaoProduto();
        }
    }

    // ========== UC06: CONSULTAR PRODUTOS ==========

    private void uc06ConsultarProdutos() {
        menu.exibirCabecalho("UC06 - CONSULTAR PRODUTOS");

        List<Product> produtos = controller.listarTodosProdutos();

        if (produtos.isEmpty()) {
            menu.aviso("Não há produtos registados!");
            return;
        }

        System.out.println("\n--- LISTA DE PRODUTOS ---");
        for (Product p : produtos) {
            System.out.println("ID " + p.getId() + ": " + p);
        }
        System.out.println("\nTotal: " + produtos.size() + " produtos");
    }

    // ========== UC07: REGISTAR RECEÇÃO ==========

    private void uc07RegistarRecepcao() {
        menu.exibirCabecalho("UC07 - REGISTAR RECEÇÃO DE MERCADORIA");

        try {
            controller.registarRecepcao();

            // Listar fornecedores
            List<Fornecedor> fornecedores = controller.listarTodosFornecedores();
            System.out.println("\n--- FORNECEDORES DISPONÍVEIS ---");
            for (Fornecedor f : fornecedores) {
                System.out.println("ID " + f.getId() + ": " + f.getNome());
            }

            long fornecedorId = menu.lerLong("\nID do Fornecedor: ");
            controller.selecionarFornecedor(fornecedorId);

            menu.sucesso("Fornecedor selecionado!");

            // Registar linhas
            int numeroLinha = 1;
            boolean continuarAdicionando = true;

            while (continuarAdicionando) {
                System.out.println("\n--- LINHA " + numeroLinha + " ---");

                String sku = menu.lerString("SKU do Produto: ");
                int quantidade = menu.lerInt("Quantidade: ");
                String lote = menu.lerString("Código do Lote: ");

                LocalDate validade = null;
                if (menu.lerBoolean("Produto tem validade?")) {
                    validade = menu.lerData("Data de Validade");
                }

                if (controller.introduzirDadosRecepcao(sku, numeroLinha, quantidade, lote, validade)) {
                    menu.sucesso("Linha adicionada!");
                    numeroLinha++;
                } else {
                    menu.erro("Produto não encontrado! Tente novamente.");
                    continue;
                }

                continuarAdicionando = menu.lerBoolean("Adicionar mais linhas?");
            }

            // Confirmar
            if (menu.confirmar("Confirmar registo da receção?")) {
                Recepcao recepcao = controller.confirmarRegistoMercadoria();
                menu.sucesso("Receção registada com sucesso! ID: " + recepcao.getId());

                if (recepcao.isTemNaoConformidades()) {
                    menu.aviso("ATENÇÃO: Esta receção tem não conformidades!");
                    System.out.println("Linhas com problemas:");
                    for (LinhaRecepcao linha : recepcao.getLinhasComNaoConformidades()) {
                        System.out.println("  - " + linha);
                        for (var nc : linha.getNaoConformidades()) {
                            System.out.println("    * " + nc);
                        }
                    }
                }
            } else {
                controller.cancelarRecepcao();
                menu.aviso("Receção cancelada!");
            }

        } catch (Exception e) {
            menu.erro(e.getMessage());
            controller.cancelarRecepcao();
        }
    }

    // ========== UC08: CONSULTAR RECEÇÕES ==========

    private void uc08ConsultarRecepcoes() {
        menu.exibirCabecalho("UC08 - CONSULTAR RECEÇÕES");

        List<Recepcao> recepcoes = controller.listarTodasRecepcoes();

        if (recepcoes.isEmpty()) {
            menu.aviso("Não há receções registadas!");
            return;
        }

        System.out.println("\n--- LISTA DE RECEÇÕES ---");
        for (Recepcao r : recepcoes) {
            System.out.println("ID " + r.getId() + ": " + r);
        }
        System.out.println("\nTotal: " + recepcoes.size() + " receções");
    }

    // ========== UC09: REGISTAR ENCOMENDA ==========

    private void uc09RegistarEncomenda() {
        menu.exibirCabecalho("UC09 - REGISTAR ENCOMENDA DE LOJA");

        try {
            controller.registarEncomenda();

            // Listar lojas
            List<Loja> lojas = controller.listarTodasLojas();
            if (lojas.isEmpty()) {
                menu.erro("Não há lojas registadas!");
                return;
            }

            System.out.println("\n--- LOJAS DISPONÍVEIS ---");
            for (Loja l : lojas) {
                System.out.println("ID " + l.getId() + ": " + l.getNome());
            }

            long lojaId = menu.lerLong("\nID da Loja: ");

            System.out.println("\nPrioridade:");
            System.out.println("1. Alta");
            System.out.println("2. Normal");
            System.out.println("3. Baixa");
            int escolhaPrioridade = menu.lerInt("Escolha (1-3): ");
            String prioridade = switch (escolhaPrioridade) {
                case 1 -> "Alta";
                case 2 -> "Normal";
                case 3 -> "Baixa";
                default -> "Normal";
            };

            // Adicionar produtos
            boolean continuarAdicionando = true;

            while (continuarAdicionando) {
                System.out.println("\n--- ADICIONAR PRODUTO ---");

                String sku = menu.lerString("SKU do Produto: ");
                int quantidade = menu.lerInt("Quantidade: ");

                try {
                    controller.fornecerDadosEncomenda(lojaId, prioridade, sku, quantidade);
                    menu.sucesso("Produto adicionado!");
                } catch (Exception e) {
                    menu.erro(e.getMessage());
                    continue;
                }

                continuarAdicionando = menu.lerBoolean("Adicionar mais produtos?");
            }

            // Confirmar
            if (menu.confirmar("Confirmar criação da encomenda?")) {
                Encomenda encomenda = controller.confirmarCriacaoEncomenda();
                menu.sucesso("Encomenda criada com sucesso! Número: " + encomenda.getNumeroEncomenda());

                System.out.println("\n--- RESUMO DA RESERVA ---");
                System.out.println("Quantidade Total: " + encomenda.getQuantidadeTotal());
                System.out.println("Quantidade Reservada: " + encomenda.getQuantidadeTotalReservada());
                System.out.println("Quantidade Pendente: " + encomenda.getQuantidadeTotalPendente());

                if (!encomenda.isTotalmenteReservada()) {
                    menu.aviso("ATENÇÃO: Stock insuficiente para alguns itens!");
                }
            } else {
                controller.cancelarEncomenda();
                menu.aviso("Encomenda cancelada!");
            }

        } catch (Exception e) {
            menu.erro(e.getMessage());
            controller.cancelarEncomenda();
        }
    }

    // ========== UC10: PREPARAR EXPEDIÇÃO ==========

    private void uc10PrepararExpedicao() {
        menu.exibirCabecalho("UC10 - PREPARAR EXPEDIÇÃO");

        try {
            // Listar encomendas por preparar
            List<Encomenda> encomendas = controller.listarEncomendasPorEstado("por_preparar");

            if (encomendas.isEmpty()) {
                menu.aviso("Não há encomendas para preparar!");
                return;
            }

            System.out.println("\n--- ENCOMENDAS DISPONÍVEIS ---");
            for (Encomenda e : encomendas) {
                System.out.println("ID " + e.getId() + ": " + e);
            }

            System.out.println("\nSelecione as encomendas (IDs separados por vírgula):");
            String idsStr = menu.lerString("IDs: ");

            List<Long> ids = java.util.Arrays.stream(idsStr.split(","))
                    .map(String::trim)
                    .map(Long::parseLong)
                    .toList();

            controller.selecionarEncomendas(ids);
            menu.sucesso("Encomendas selecionadas!");

            if (menu.confirmar("Executar tarefas de seleção?")) {
                controller.executarTarefas();
                menu.sucesso("Tarefas executadas! Stock atualizado.");

                if (menu.confirmar("Confirmar preparação da expedição?")) {
                    Expedicao expedicao = controller.confirmarEncomenda();
                    menu.sucesso("Expedição preparada! Número: " + expedicao.getNumeroExpedicao());
                    menu.sucesso("Manifesto gerado!");
                }
            }

        } catch (Exception e) {
            menu.erro(e.getMessage());
        }
    }

    // ========== UC11: CONSULTAR INVENTÁRIO ==========

    private void uc11ConsultarInventario() {
        menu.exibirCabecalho("UC11 - CONSULTAR INVENTÁRIO POR LOCALIZAÇÃO");

        List<Localizacao> localizacoes = controller.listarTodasLocalizacoes();

        if (localizacoes.isEmpty()) {
            menu.aviso("Não há localizações registadas!");
            return;
        }

        System.out.println("\n--- LOCALIZAÇÕES DISPONÍVEIS ---");
        for (Localizacao loc : localizacoes) {
            System.out.println("ID " + loc.getId() + ": " + loc);
        }

        long localizacaoId = menu.lerLong("\nID da Localização: ");

        List<Stock> stocks = controller.consultarInventario(localizacaoId);

        if (stocks.isEmpty()) {
            menu.aviso("Não há stock nesta localização!");
            return;
        }

        System.out.println("\n--- INVENTÁRIO ---");
        for (Stock s : stocks) {
            System.out.println(s);
        }
        System.out.println("\nTotal: " + stocks.size() + " itens");
    }

    // ========== UC12: MOVER EXPEDIÇÃO ==========

    private void uc12MoverExpedicao() {
        menu.exibirCabecalho("UC12 - MOVER EXPEDIÇÃO");

        try {
            List<Expedicao> expedicoes = controller.moverExpedicao();

            if (expedicoes.isEmpty()) {
                menu.aviso("Não há expedições para mover!");
                return;
            }

            System.out.println("\n--- EXPEDIÇÕES DISPONÍVEIS ---");
            for (Expedicao exp : expedicoes) {
                System.out.println("ID " + exp.getId() + ": " + exp);
            }

            long expedicaoId = menu.lerLong("\nID da Expedição: ");

            // Listar localizações
            List<Localizacao> localizacoes = controller.listarTodasLocalizacoes();
            System.out.println("\n--- LOCALIZAÇÕES ---");
            for (Localizacao loc : localizacoes) {
                System.out.println("ID " + loc.getId() + ": " + loc);
            }

            long localizacaoId = menu.lerLong("\nID da Nova Localização: ");

            if (menu.confirmar("Confirmar movimentação?")) {
                controller.confirmarMovimentacaoExpedicao(expedicaoId, localizacaoId);
                menu.sucesso("Expedição movida com sucesso!");
                menu.sucesso("Histórico de movimentação registado!");
            }

        } catch (Exception e) {
            menu.erro(e.getMessage());
        }
    }

    // ========== UC13: APROVAR AJUSTE DE STOCK ==========

    private void uc13AprovarAjusteStock() {
        menu.exibirCabecalho("UC13 - APROVAR AJUSTE DE STOCK");

        try {
            List<AjusteStock> ajustes = controller.consultarAjustes();

            if (ajustes.isEmpty()) {
                menu.aviso("Não há ajustes pendentes!");
                return;
            }

            System.out.println("\n--- AJUSTES PENDENTES ---");
            for (AjusteStock aj : ajustes) {
                System.out.println(aj);
            }

            long ajusteId = menu.lerLong("\nID do Ajuste: ");

            boolean aprovar = menu.lerBoolean("Aprovar ajuste?");
            String comentario = menu.lerString("Comentário: ");

            controller.confirmarDecisaoAjuste(ajusteId, aprovar, comentario);

            if (aprovar) {
                menu.sucesso("Ajuste aprovado! Stock atualizado.");
            } else {
                menu.sucesso("Ajuste rejeitado!");
            }

        } catch (Exception e) {
            menu.erro(e.getMessage());
        }
    }

    // ========== UC16: CRIAR AJUSTE DE STOCK ==========

    private void uc16CriarAjusteStock() {
        menu.exibirCabecalho("UC16 - CRIAR AJUSTE DE STOCK");

        try {
            String sku = menu.lerString("SKU do Produto: ");

            List<Localizacao> localizacoes = controller.listarTodasLocalizacoes();
            System.out.println("\n--- LOCALIZAÇÕES ---");
            for (Localizacao loc : localizacoes) {
                System.out.println("ID " + loc.getId() + ": " + loc);
            }

            long localizacaoId = menu.lerLong("\nID da Localização: ");
            int quantidadeAjustada = menu.lerInt("Quantidade Ajustada (+/-): ");

            System.out.println("\nMotivos:");
            System.out.println("1. Quebra");
            System.out.println("2. Devolução");
            System.out.println("3. Contagem");
            System.out.println("4. Extravio");

            int escolhaMotivo = menu.lerInt("Escolha (1-4): ");
            String motivo = switch (escolhaMotivo) {
                case 1 -> "Quebra";
                case 2 -> "Devolucao";
                case 3 -> "Contagem";
                case 4 -> "Extravio";
                default -> "Outros";
            };

            AjusteStock ajuste = controller.criarAjuste(sku, localizacaoId, quantidadeAjustada, motivo);
            menu.sucesso("Ajuste criado com sucesso! ID: " + ajuste.getId());
            menu.aviso("O ajuste aguarda aprovação do gestor logístico.");

        } catch (Exception e) {
            menu.erro(e.getMessage());
        }
    }

    // ========== UC17: EDITAR PRODUTO ==========

    private void uc17EditarProduto() {
        menu.exibirCabecalho("UC17 - EDITAR PRODUTO");

        try {
            List<Product> produtos = controller.listarTodosProdutos();
            if (produtos.isEmpty()) {
                menu.aviso("Não há produtos registados!");
                return;
            }

            System.out.println("\n--- PRODUTOS ---");
            for (Product p : produtos) {
                System.out.println("ID " + p.getId() + ": " + p);
            }

            long produtoId = menu.lerLong("\nID do Produto a editar: ");

            // Inputs (Enter para manter no nome/unidade)
            String novoNome = menu.lerString("Novo nome [Enter para manter]: ");
            if (novoNome.isEmpty()) novoNome = null;

            String novaUnidade = menu.lerString("Nova unidade de medida [Enter para manter]: ");
            if (novaUnidade.isEmpty()) novaUnidade = null;

            // Aqui deixo limpar restrições se quiser (Enter = sem restrições)
            String restricoes = menu.lerString("Novas restrições (ex: frio, perigoso) [Enter para limpar]: ");
            // Se quiser manter como está, em vez de limpar, troca isto por:
            // if (restricoes.isEmpty()) restricoes = null;

            boolean exigeValidade = menu.lerBoolean("Exige validade?");

            if (!menu.confirmar("Confirmar alterações?")) {
                menu.aviso("Edição cancelada!");
                return;
            }

            boolean ok = controller.editarProduto(produtoId, novoNome, novaUnidade, restricoes, exigeValidade);

            if (ok) {
                menu.sucesso("Produto atualizado com sucesso!");
            } else {
                menu.erro("Produto não encontrado!");
            }

        } catch (Exception e) {
            menu.erro(e.getMessage());
        }
    }


    // ========== UC18: REMOVER PRODUTO ==========

    private void uc18RemoverProduto() {
        menu.exibirCabecalho("UC18 - REMOVER PRODUTO");

        try {
            List<Product> produtos = controller.listarTodosProdutos();
            if (produtos.isEmpty()) {
                menu.aviso("Não há produtos registados!");
                return;
            }

            System.out.println("\n--- PRODUTOS ---");
            for (Product p : produtos) {
                System.out.println("ID " + p.getId() + ": " + p);
            }

            long produtoId = menu.lerLong("\nID do Produto a remover: ");

            if (!menu.confirmar("Tem a certeza que quer remover este produto?")) {
                menu.aviso("Remoção cancelada!");
                return;
            }

            boolean removido = controller.removerProduto(produtoId);

            if (removido) {
                menu.sucesso("Produto removido com sucesso!");
            } else {
                menu.erro("Não foi possível remover o produto (pode ter stock, reservas ou encomendas associadas)!");
            }

        } catch (Exception e) {
            menu.erro(e.getMessage());
        }
    }

    // ========== UC20: REMOVER FORNECEDOR ==========

    private void uc20RemoverFornecedor() {
        menu.exibirCabecalho("UC20 - REMOVER FORNECEDOR");

        try {
            List<Fornecedor> fornecedores = controller.listarTodosFornecedores();

            if (fornecedores.isEmpty()) {
                menu.aviso("Não há fornecedores registados!");
                return;
            }

            System.out.println("\n--- FORNECEDORES ---");
            for (Fornecedor f : fornecedores) {
                System.out.println("ID " + f.getId() + ": " + f);
            }

            long fornecedorId = menu.lerLong("\nID do fornecedor a remover: ");

            if (!menu.confirmar("Confirmar remoção do fornecedor?")) {
                menu.aviso("Operação cancelada!");
                return;
            }

            boolean removido = controller.removerFornecedor(fornecedorId);

            if (removido) {
                menu.sucesso("Fornecedor removido com sucesso!");
            } else {
                menu.erro("Não foi possível remover o fornecedor (inexistente ou com dependências)!");
            }

        } catch (Exception e) {
            menu.erro(e.getMessage());
        }
    }


    // ========== UC21: EXPEDIR ENCOMENDA ==========

    private void uc21ExpedirEncomenda() {
        menu.exibirCabecalho("UC21 - EXPEDIR ENCOMENDA");

        try {
            // Listar expedições prontas para expedir
            List<Expedicao> expedicoes = controller.moverExpedicao(); // Reutiliza a listagem

            if (expedicoes.isEmpty()) {
                menu.aviso("Não há expedições para expedir!");
                return;
            }

            System.out.println("\n--- EXPEDIÇÕES PRONTAS ---");
            for (Expedicao exp : expedicoes) {
                System.out.println("ID " + exp.getId() + ": " + exp);
            }

            long expedicaoId = menu.lerLong("\nID da Expedição: ");

            // Listar transportadores
            List<Transportador> transportadores = controller.listarTodosTransportadores();
            System.out.println("\n--- TRANSPORTADORES ---");
            for (Transportador t : transportadores) {
                System.out.println("ID " + t.getId() + ": " + t);
            }

            long transportadorId = menu.lerLong("\nID do Transportador: ");

            if (menu.confirmar("Confirmar expedição?")) {
                controller.expedirEncomenda(expedicaoId, transportadorId);
                menu.sucesso("Encomenda expedida com sucesso!");
                menu.sucesso("Comprovativo gerado!");
            }

        } catch (Exception e) {
            menu.erro(e.getMessage());
        }
    }

    // ========== UC22: GERIR LOJAS ==========

    private void uc22GerirLojas() {
        menu.exibirCabecalho("UC22 - GERIR LOJAS");

        String[] opcoes = {"Criar Loja", "Listar Lojas", "Editar Loja", "Remover Loja"};
        menu.exibirMenu(opcoes);

        int opcao = menu.lerOpcao();

        try {
            switch (opcao) {
                case 1: // Criar
                    String codigo = menu.lerString("Código da Loja: ");
                    String nome = menu.lerString("Nome: ");
                    String morada = menu.lerString("Morada: ");
                    Loja loja = controller.criarLoja(codigo, nome, morada);
                    menu.sucesso("Loja criada! ID: " + loja.getId());
                    break;

                case 2: // Listar
                    List<Loja> lojas = controller.listarTodasLojas();
                    System.out.println("\n--- LOJAS ---");
                    for (Loja l : lojas) {
                        System.out.println("ID " + l.getId() + ": " + l);
                    }
                    break;

                case 3: // Editar
                    long idEditar = menu.lerLong("ID da Loja: ");
                    String novoCodigo = menu.lerString("Novo Código: ");
                    String novoNome = menu.lerString("Novo Nome: ");
                    String novaMorada = menu.lerString("Nova Morada: ");
                    controller.editarLoja(idEditar, novoCodigo, novoNome, novaMorada);
                    menu.sucesso("Loja atualizada!");
                    break;

                case 4: // Remover
                    long idRemover = menu.lerLong("ID da Loja: ");
                    if (controller.removerLoja(idRemover)) {
                        menu.sucesso("Loja removida!");
                    } else {
                        menu.erro("Não foi possível remover a loja (pode ter encomendas associadas)!");
                    }
                    break;
            }
        } catch (Exception e) {
            menu.erro(e.getMessage());
        }
    }

    // ========== UC23: GERIR LOCALIZAÇÕES ==========

    private void uc23GerirLocalizacoes() {
        menu.exibirCabecalho("UC23 - GERIR LOCALIZAÇÕES");

        String[] opcoes = {"Criar Localização", "Listar Localizações", "Editar Localização", "Remover Localização"};
        menu.exibirMenu(opcoes);

        int opcao = menu.lerOpcao();

        try {
            switch (opcao) {
                case 1: // Criar
                    String tipo = menu.lerString("Tipo (Armazenamento/Doca/Quarentena): ");
                    int capacidade = menu.lerInt("Capacidade Máxima: ");
                    boolean frio = menu.lerBoolean("Suporta Frio?");
                    boolean perigoso = menu.lerBoolean("Suporta Perigoso?");
                    Localizacao loc = controller.criarLocalizacao(tipo, capacidade, frio, perigoso);
                    menu.sucesso("Localização criada! ID: " + loc.getId());
                    break;

                case 2: // Listar
                    List<Localizacao> localizacoes = controller.listarTodasLocalizacoes();
                    System.out.println("\n--- LOCALIZAÇÕES ---");
                    for (Localizacao l : localizacoes) {
                        System.out.println("ID " + l.getId() + ": " + l);
                    }
                    break;

                case 3: // Editar
                    long idEditar = menu.lerLong("ID da Localização: ");
                    String novoTipo = menu.lerString("Novo Tipo: ");
                    int novaCapacidade = menu.lerInt("Nova Capacidade: ");
                    boolean novoFrio = menu.lerBoolean("Suporta Frio?");
                    boolean novoPerigoso = menu.lerBoolean("Suporta Perigoso?");
                    controller.editarLocalizacao(idEditar, novoTipo, novaCapacidade, novoFrio, novoPerigoso);
                    menu.sucesso("Localização atualizada!");
                    break;

                case 4: // Remover
                    long idRemover = menu.lerLong("ID da Localização: ");
                    if (controller.removerLocalizacao(idRemover)) {
                        menu.sucesso("Localização removida!");
                    } else {
                        menu.erro("Não foi possível remover (ainda tem stock)!");
                    }
                    break;
            }
        } catch (Exception e) {
            menu.erro(e.getMessage());
        }
    }

    // ========== CONSULTAR ENCOMENDAS (Auxiliar) ==========

    private void consultarEncomendas() {
        menu.exibirCabecalho("CONSULTAR ENCOMENDAS");

        System.out.println("\nEstados disponíveis:");
        System.out.println("1. Por Preparar");
        System.out.println("2. Preparadas");
        System.out.println("3. Expedidas");

        int escolha = menu.lerInt("Escolha (1-3): ");
        String estado = switch (escolha) {
            case 1 -> "por_preparar";
            case 2 -> "preparada";
            case 3 -> "expedida";
            default -> "por_preparar";
        };

        List<Encomenda> encomendas = controller.listarEncomendasPorEstado(estado);

        if (encomendas.isEmpty()) {
            menu.aviso("Não há encomendas neste estado!");
            return;
        }

        System.out.println("\n--- ENCOMENDAS [" + estado.toUpperCase() + "] ---");
        for (Encomenda e : encomendas) {
            System.out.println("ID " + e.getId() + ": " + e);
        }
    }
}