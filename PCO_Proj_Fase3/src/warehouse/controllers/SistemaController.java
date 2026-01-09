package warehouse.controllers;

import warehouse.domain.users.*;
import warehouse.domain.products.*;
import warehouse.domain.stock.*;
import warehouse.domain.reception.*;
import warehouse.domain.orders.*;
import warehouse.domain.expedition.*;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Controlador principal do sistema
 * Implementa a lógica de negócio para todos os casos de uso
 * Padrão: MVC (Model-View-Controller)
 */
public class SistemaController {
    // Repositórios em memória (simulam base de dados)
    private Map<Long, Utilizador> utilizadores;
    private Map<Long, Fornecedor> fornecedores;
    private Map<Long, Product> produtos;
    private Map<Long, Localizacao> localizacoes;
    private Map<Long, Stock> stocks;
    private Map<Long, Lote> lotes;
    private Map<Long, Reserva> reservas;
    private Map<Long, AjusteStock> ajustesStock;
    private Map<Long, Recepcao> recepcoes;
    private Map<Long, Loja> lojas;
    private Map<Long, Encomenda> encomendas;
    private Map<Long, Expedicao> expedicoes;
    private Map<Long, Transportador> transportadores;
    private Map<Long, HistoricoMovimentacao> historicoMovimentacoes;

    // Contadores de IDs
    private long nextUtilizadorId = 1;
    private long nextFornecedorId = 1;
    private long nextProductId = 1;
    private long nextLocalizacaoId = 1;
    private long nextStockId = 1;
    private long nextLoteId = 1;
    private long nextReservaId = 1;
    private long nextAjusteStockId = 1;
    private long nextRecepcaoId = 1;
    private long nextLojaId = 1;
    private long nextEncomendaId = 1;
    private long nextExpedicaoId = 1;
    private long nextTransportadorId = 1;
    private long nextHistoricoId = 1;

    // Utilizador autenticado
    private Utilizador utilizadorAutenticado;

    // Estados temporários para operações em curso
    private Utilizador utilizadorEmCriacao;
    private Fornecedor fornecedorEmCriacao;
    private Product produtoEmCriacao;
    private Localizacao localizacaoEmCriacao;
    private Recepcao recepcaoEmCurso;
    private Encomenda encomendaEmCriacao;
    private Expedicao expedicaoEmPreparacao;
    private Loja lojaEmCriacao;

    /**
     * Construtor
     */
    public SistemaController() {
        this.utilizadores = new HashMap<>();
        this.fornecedores = new HashMap<>();
        this.produtos = new HashMap<>();
        this.localizacoes = new HashMap<>();
        this.stocks = new HashMap<>();
        this.lotes = new HashMap<>();
        this.reservas = new HashMap<>();
        this.ajustesStock = new HashMap<>();
        this.recepcoes = new HashMap<>();
        this.lojas = new HashMap<>();
        this.encomendas = new HashMap<>();
        this.expedicoes = new HashMap<>();
        this.transportadores = new HashMap<>();
        this.historicoMovimentacoes = new HashMap<>();

        // Inicializa com dados básicos
        inicializarDadosBasicos();
    }

    /**
     * Inicializa dados básicos do sistema
     */
    private void inicializarDadosBasicos() {
        // Cria administrador padrão
        Administrador admin = new Administrador("Admin", "Sistema", "admin@warehouse.com",
                "admin", "admin123");
        admin.setId(nextUtilizadorId++);
        utilizadores.put(admin.getId(), admin);

        // Cria localizações padrão
        Localizacao loc1 = new Localizacao("Armazenamento", 1000, false, false);
        loc1.setId(nextLocalizacaoId++);
        loc1.setDescricao("Estante A1");
        localizacoes.put(loc1.getId(), loc1);

        Localizacao loc2 = new Localizacao("Armazenamento", 500, true, false);
        loc2.setId(nextLocalizacaoId++);
        loc2.setDescricao("Frigorífico B1");
        localizacoes.put(loc2.getId(), loc2);

        Localizacao loc3 = new Localizacao("Doca", 100, false, false);
        loc3.setId(nextLocalizacaoId++);
        loc3.setDescricao("Doca de Carga 1");
        localizacoes.put(loc3.getId(), loc3);

        // Cria transportador padrão
        Transportador trans1 = new Transportador("Transportes Rápidos Lda",
                "+351 291 123 456",
                "geral@transportesrapidos.pt");
        trans1.setId(nextTransportadorId++);
        transportadores.put(trans1.getId(), trans1);
    }

    // ========== UC01: Autenticar Utilizador ==========

    /**
     * Inicia sessão de utilizador
     */
    public boolean iniciarSessao(String nomeUtilizador, String password) {
        for (Utilizador u : utilizadores.values()) {
            if (u.validarCredenciais(nomeUtilizador, password)) {
                this.utilizadorAutenticado = u;
                return true;
            }
        }
        return false;
    }

    /**
     * Termina a sessão atual
     */
    public void fimInicioSessao() {
        this.utilizadorAutenticado = null;
    }

    /**
     * Retorna o utilizador autenticado
     */
    public Utilizador getUtilizadorAutenticado() {
        return utilizadorAutenticado;
    }

    /**
     * Verifica se há um utilizador autenticado
     */
    public boolean isAutenticado() {
        return utilizadorAutenticado != null;
    }

    // ========== UC02: Registar Utilizador ==========

    /**
     * Inicia o registo de um novo utilizador
     */
    public void iniciarRegisto() {
        if (!(utilizadorAutenticado instanceof Administrador)) {
            throw new SecurityException("Apenas administradores podem registar utilizadores!");
        }
        // Inicialização será feita em inserirInformacoes
        this.utilizadorEmCriacao = null;
    }

    /**
     * Insere as informações do novo utilizador
     */
    public boolean inserirInformacoes(String primeiroNome, String ultimoNome, String email,
                                      String nomeUtilizador, String password, String papel) {
        // Valida unicidade do nome de utilizador
        for (Utilizador u : utilizadores.values()) {
            if (u.getNomeUtilizador().equals(nomeUtilizador)) {
                return false; // Utilizador já existe
            }
        }

        // Cria o utilizador conforme o papel
        switch (papel) {
            case "Administrador":
                utilizadorEmCriacao = new Administrador(primeiroNome, ultimoNome, email,
                        nomeUtilizador, password);
                break;
            case "OperadorRecepcao":
                utilizadorEmCriacao = new OperadorRecepcao(primeiroNome, ultimoNome, email,
                        nomeUtilizador, password);
                break;
            case "OperadorArmazem":
                utilizadorEmCriacao = new OperadorArmazem(primeiroNome, ultimoNome, email,
                        nomeUtilizador, password);
                break;
            case "OperadorSelecao":
                utilizadorEmCriacao = new OperadorSelecao(primeiroNome, ultimoNome, email,
                        nomeUtilizador, password);
                break;
            case "GestorLogistico":
                utilizadorEmCriacao = new GestorLogistico(primeiroNome, ultimoNome, email,
                        nomeUtilizador, password);
                break;
            default:
                return false;
        }

        return true;
    }

    /**
     * Confirma o registo do utilizador
     */
    public Utilizador confirmarRegisto() {
        if (utilizadorEmCriacao == null) {
            throw new IllegalStateException("Nenhum registo em curso!");
        }

        utilizadorEmCriacao.setId(nextUtilizadorId++);
        utilizadores.put(utilizadorEmCriacao.getId(), utilizadorEmCriacao);

        Utilizador criado = utilizadorEmCriacao;
        utilizadorEmCriacao = null;
        return criado;
    }

    /**
     * Cancela o registo do utilizador
     */
    public void cancelarRegisto() {
        utilizadorEmCriacao = null;
    }

    // ========== UC03: Criar Fornecedor ==========

    /**
     * Inicia a criação de um fornecedor
     */
    public void criarFornecedor() {
        if (!(utilizadorAutenticado instanceof Administrador)) {
            throw new SecurityException("Apenas administradores podem criar fornecedores!");
        }
        this.fornecedorEmCriacao = new Fornecedor("", "", "");
    }

    /**
     * Fornece os dados do fornecedor
     */
    public boolean fornecerDadosFornecedor(String nome, String email, String telefone) {
        if (fornecedorEmCriacao == null) {
            throw new IllegalStateException("Nenhuma criação de fornecedor em curso!");
        }

        // Valida unicidade do nome
        for (Fornecedor f : fornecedores.values()) {
            if (f.getNome().equalsIgnoreCase(nome)) {
                return false;
            }
        }

        fornecedorEmCriacao.setNome(nome);
        fornecedorEmCriacao.setContactoLogistico(email);
        fornecedorEmCriacao.setTelefone(telefone);
        return true;
    }

    /**
     * Confirma a criação do fornecedor
     */
    public Fornecedor confirmarCriacaoFornecedor() {
        if (fornecedorEmCriacao == null) {
            throw new IllegalStateException("Nenhuma criação de fornecedor em curso!");
        }

        fornecedorEmCriacao.setId(nextFornecedorId++);
        fornecedores.put(fornecedorEmCriacao.getId(), fornecedorEmCriacao);

        Fornecedor criado = fornecedorEmCriacao;
        fornecedorEmCriacao = null;
        return criado;
    }

    /**
     * Cancela a criação do fornecedor
     */
    public void cancelarCriacaoFornecedor() {
        fornecedorEmCriacao = null;
    }

    // ========== UC04: Consultar Fornecedores ==========

    /**
     * Lista fornecedores (paginação)
     */
    public List<Fornecedor> pedirListagemFornecedores(int numFornecedores) {
        return fornecedores.values().stream()
                .sorted(Comparator.comparing(Fornecedor::getNome))
                .limit(numFornecedores)
                .collect(Collectors.toList());
    }

    /**
     * Lista todos os fornecedores
     */
    public List<Fornecedor> listarTodosFornecedores() {
        return new ArrayList<>(fornecedores.values());
    }

    // ========== UC05: Criar Produto ==========

    /**
     * Inicia a criação de um produto
     */
    public void criarProduto() {
        if (!(utilizadorAutenticado instanceof Administrador)) {
            throw new SecurityException("Apenas administradores podem criar produtos!");
        }
        this.produtoEmCriacao = new Product("", "", "", "", false);
    }

    /**
     * Fornece os dados do produto
     */
    public boolean fornecerDadosProduto(String sku, String nome, String unidadeMedida,
                                        String restricoes, boolean exigeValidade) {
        if (produtoEmCriacao == null) {
            throw new IllegalStateException("Nenhuma criação de produto em curso!");
        }

        // Valida unicidade do SKU
        for (Product p : produtos.values()) {
            if (p.getSku().equalsIgnoreCase(sku)) {
                return false;
            }
        }

        produtoEmCriacao.setSku(sku);
        produtoEmCriacao.setNome(nome);
        produtoEmCriacao.setUnidadeMedida(unidadeMedida);
        produtoEmCriacao.setRestricoes(restricoes);
        produtoEmCriacao.setExigeValidade(exigeValidade);
        produtoEmCriacao.setDataCriacao(LocalDate.now());
        return true;
    }

    /**
     * Confirma a criação do produto
     */
    public Product confirmarCriacaoProduto() {
        if (produtoEmCriacao == null) {
            throw new IllegalStateException("Nenhuma criação de produto em curso!");
        }

        produtoEmCriacao.setId(nextProductId++);
        produtos.put(produtoEmCriacao.getId(), produtoEmCriacao);

        Product criado = produtoEmCriacao;
        produtoEmCriacao = null;
        return criado;
    }

    /**
     * Cancela a criação do produto
     */
    public void cancelarCriacaoProduto() {
        produtoEmCriacao = null;
    }

    // ========== UC06: Consultar Produtos ==========

    /**
     * Lista produtos (paginação)
     */
    public List<Product> pedirListagemProdutos(int numProdutos) {
        return produtos.values().stream()
                .sorted(Comparator.comparing(Product::getNome))
                .limit(numProdutos)
                .collect(Collectors.toList());
    }

    /**
     * Lista todos os produtos
     */
    public List<Product> listarTodosProdutos() {
        return new ArrayList<>(produtos.values());
    }

    /**
     * Busca produto por SKU
     */
    public Product buscarProdutoPorSku(String sku) {
        return produtos.values().stream()
                .filter(p -> p.getSku().equalsIgnoreCase(sku))
                .findFirst()
                .orElse(null);
    }

    // ========== UC07: Registar Receção de Mercadoria ==========

    /**
     * Inicia o registo de uma receção
     */
    public void registarRecepcao() {
        if (!(utilizadorAutenticado instanceof OperadorRecepcao)) {
            throw new SecurityException("Apenas operadores de receção podem registar receções!");
        }

        if (fornecedores.isEmpty()) {
            throw new IllegalStateException("Não existem fornecedores registados!");
        }

        if (produtos.isEmpty()) {
            throw new IllegalStateException("Não existem produtos registados!");
        }

        this.recepcaoEmCurso = null;
    }

    /**
     * Seleciona o fornecedor para a receção
     */
    public void selecionarFornecedor(Long fornecedorId) {
        Fornecedor fornecedor = fornecedores.get(fornecedorId);
        if (fornecedor == null) {
            throw new IllegalArgumentException("Fornecedor não encontrado!");
        }

        this.recepcaoEmCurso = new Recepcao(fornecedor, (OperadorRecepcao) utilizadorAutenticado);
    }

    /**
     * Introduz dados de uma linha de receção
     */
    public boolean introduzirDadosRecepcao(String skuProduto, int linha, int quantidade,
                                           String lote, LocalDate validade) {
        if (recepcaoEmCurso == null) {
            throw new IllegalStateException("Nenhuma receção em curso!");
        }

        // Busca o produto
        Product produto = buscarProdutoPorSku(skuProduto);
        if (produto == null) {
            return false; // Produto não existe (alt: 6a)
        }

        // Cria a linha de receção
        LinhaRecepcao linhaRecepcao = new LinhaRecepcao(linha, produto, quantidade, lote, validade);
        linhaRecepcao.setId((long) (recepcaoEmCurso.getLinhasRecepcao().size() + 1));

        // Valida a validade se necessário
        if (produto.isExigeValidade()) {
            linhaRecepcao.validarValidade(); // alt: 6b
        }

        recepcaoEmCurso.adicionarLinhaRecepcao(linhaRecepcao);
        return true;
    }

    /**
     * Regista não conformidades manualmente
     */
    public void registarNaoConformidades(int numeroLinha, String tipo, String descricao) {
        if (recepcaoEmCurso == null || recepcaoEmCurso.getLinhasRecepcao().isEmpty()) {
            throw new IllegalStateException("Nenhuma receção em curso ou sem linhas!");
        }

        LinhaRecepcao linha = recepcaoEmCurso.getLinhasRecepcao().stream()
                .filter(l -> l.getLinha() == numeroLinha)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Linha não encontrada!"));

        linha.registarNaoConformidade(tipo, descricao);
    }

    /**
     * Confirma o registo da mercadoria
     */
    public Recepcao confirmarRegistoMercadoria() {
        if (recepcaoEmCurso == null || recepcaoEmCurso.getLinhasRecepcao().isEmpty()) {
            throw new IllegalStateException("Receção não pode ser finalizada sem linhas!");
        }

        // Finaliza a receção
        recepcaoEmCurso.finalizar();
        recepcaoEmCurso.setId(nextRecepcaoId++);

        // Atualiza o stock para cada linha
        for (LinhaRecepcao linha : recepcaoEmCurso.getLinhasRecepcao()) {
            atualizarStockRecepcao(linha);
        }

        recepcoes.put(recepcaoEmCurso.getId(), recepcaoEmCurso);

        Recepcao finalizada = recepcaoEmCurso;
        recepcaoEmCurso = null;
        return finalizada;
    }

    /**
     * Atualiza o stock após receção
     */
    private void atualizarStockRecepcao(LinhaRecepcao linha) {
        // Cria ou atualiza o lote
        Lote lote = linha.getLote();
        if (lote != null) {
            lote.setId(nextLoteId++);
            lotes.put(lote.getId(), lote);
        }

        // Busca localização apropriada
        Localizacao localizacao = encontrarLocalizacaoApropriada(linha.getProduto());

        // Cria ou atualiza stock
        Stock stock = new Stock(linha.getProduto(), localizacao, lote,
                linha.getQuantidade(), linha.getEstadoStock());
        stock.setId(nextStockId++);
        stocks.put(stock.getId(), stock);

        // Atualiza quantidade do produto
        linha.getProduto().setQuantidadeStock(
                linha.getProduto().getQuantidadeStock() + linha.getQuantidade()
        );
    }

    /**
     * Encontra localização apropriada para um produto
     */
    private Localizacao encontrarLocalizacaoApropriada(Product produto) {
        return localizacoes.values().stream()
                .filter(loc -> loc.isCompativelCom(produto))
                .filter(loc -> loc.temCapacidadeDisponivel(1))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Nenhuma localização disponível!"));
    }

    /**
     * Cancela a receção em curso
     */
    public void cancelarRecepcao() {
        if (recepcaoEmCurso != null) {
            recepcaoEmCurso.cancelar();
        }
        recepcaoEmCurso = null;
    }

    // ========== UC08: Consultar Receções ==========

    /**
     * Lista receções
     */
    public List<Recepcao> pedirListagemRecepcoes(LocalDate dataInicio, LocalDate dataFim, Long fornecedorId) {
        return recepcoes.values().stream()
                .filter(r -> r.getDataRecepcao() != null)
                .filter(r -> dataInicio == null || !r.getDataRecepcao().isBefore(dataInicio))
                .filter(r -> dataFim == null || !r.getDataRecepcao().isAfter(dataFim))
                .filter(r -> fornecedorId == null || r.getFornecedor().getId().equals(fornecedorId))
                .sorted(Comparator.comparing(Recepcao::getDataRecepcao).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Lista todas as receções
     */
    public List<Recepcao> listarTodasRecepcoes() {
        return new ArrayList<>(recepcoes.values());
    }

    // ========== UC09: Registar Encomenda de Loja ==========

    /**
     * Inicia o registo de uma encomenda
     */
    public void registarEncomenda() {
        if (!(utilizadorAutenticado instanceof GestorLogistico)) {
            throw new SecurityException("Apenas gestores logísticos podem registar encomendas!");
        }

        if (lojas.isEmpty()) {
            throw new IllegalStateException("Não existem lojas registadas!");
        }

        if (produtos.isEmpty()) {
            throw new IllegalStateException("Não existem produtos registados!");
        }

        this.encomendaEmCriacao = null;
    }

    /**
     * Fornece os dados da encomenda
     */
    public void fornecerDadosEncomenda(Long lojaId, String prioridade, String skuProduto, int quantidade) {
        Loja loja = lojas.get(lojaId);
        if (loja == null) {
            throw new IllegalArgumentException("Loja não encontrada!");
        }

        Product produto = buscarProdutoPorSku(skuProduto);
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado!");
        }

        // Cria a encomenda se ainda não existe
        if (encomendaEmCriacao == null) {
            encomendaEmCriacao = new Encomenda(loja, prioridade, (GestorLogistico) utilizadorAutenticado);
        }

        // Adiciona linha de encomenda
        LinhaEncomenda linha = new LinhaEncomenda(produto, quantidade);
        linha.setId((long) (encomendaEmCriacao.getLinhasEncomenda().size() + 1));
        encomendaEmCriacao.adicionarLinhaEncomenda(linha);
    }

    /**
     * Confirma a criação da encomenda
     */
    public Encomenda confirmarCriacaoEncomenda() {
        if (encomendaEmCriacao == null || encomendaEmCriacao.getLinhasEncomenda().isEmpty()) {
            throw new IllegalStateException("Encomenda não pode ser confirmada sem linhas!");
        }

        encomendaEmCriacao.setId(nextEncomendaId++);

        // Tenta reservar stock para cada linha
        for (LinhaEncomenda linha : encomendaEmCriacao.getLinhasEncomenda()) {
            tentarReservarStock(linha);
        }

        // Confirma a encomenda
        encomendaEmCriacao.confirmar();
        encomendas.put(encomendaEmCriacao.getId(), encomendaEmCriacao);

        Encomenda criada = encomendaEmCriacao;
        encomendaEmCriacao = null;
        return criada;
    }

    /**
     * Tenta reservar stock para uma linha de encomenda
     */
    private void tentarReservarStock(LinhaEncomenda linha) {
        int quantidadeNecessaria = linha.getQuantidade();
        int quantidadeReservada = 0;

        // Busca stocks disponíveis do produto (FIFO)
        List<Stock> stocksDisponiveis = stocks.values().stream()
                .filter(s -> s.getProduto().equals(linha.getProduto()))
                .filter(Stock::isDisponivel)
                .sorted(Comparator.comparing(s -> s.getLote().getDataFabrico()))
                .collect(Collectors.toList());

        // Tenta reservar de cada stock
        for (Stock stock : stocksDisponiveis) {
            if (quantidadeReservada >= quantidadeNecessaria) break;

            int quantidadeAReservar = Math.min(
                    stock.getQuantidadeDisponivel(),
                    quantidadeNecessaria - quantidadeReservada
            );

            if (quantidadeAReservar > 0) {
                int reservado = stock.reservarQuantidade(quantidadeAReservar);
                quantidadeReservada += reservado;

                // Cria reserva
                Reserva reserva = new Reserva(reservado, stock, linha);
                reserva.setId(nextReservaId++);
                reservas.put(reserva.getId(), reserva);
                linha.adicionarReserva(reserva);
            }
        }

        // Atualiza quantidade reservada e pendente
        linha.definirReservaParcia(quantidadeReservada);
    }

    /**
     * Cancela a encomenda em criação
     */
    public void cancelarEncomenda() {
        if (encomendaEmCriacao != null) {
            encomendaEmCriacao.cancelar();
        }
        encomendaEmCriacao = null;
    }

    /**
     * Lista encomendas por estado
     */
    public List<Encomenda> listarEncomendasPorEstado(String estado) {
        return encomendas.values().stream()
                .filter(e -> e.getEstado().equals(estado))
                .sorted(Comparator.comparing(Encomenda::getDataEncomenda))
                .collect(Collectors.toList());
    }

    // ========== UC10: Preparar Expedição ==========

    /**
     * Seleciona encomendas para preparar expedição
     */
    public void selecionarEncomendas(List<Long> idsEncomendas) {
        if (!(utilizadorAutenticado instanceof OperadorSelecao)) {
            throw new SecurityException("Apenas operadores de seleção podem preparar expedições!");
        }

        List<Encomenda> encomendasSelecionadas = idsEncomendas.stream()
                .map(encomendas::get)
                .filter(e -> e != null && "por_preparar".equals(e.getEstado()))
                .collect(Collectors.toList());

        if (encomendasSelecionadas.isEmpty()) {
            throw new IllegalArgumentException("Nenhuma encomenda válida selecionada!");
        }

        expedicaoEmPreparacao = new Expedicao(encomendasSelecionadas,
                (OperadorSelecao) utilizadorAutenticado);
    }

    /**
     * Executa as tarefas de seleção
     */
    public void executarTarefas() {
        if (expedicaoEmPreparacao == null) {
            throw new IllegalStateException("Nenhuma preparação de expedição em curso!");
        }

        // Para cada encomenda, processa as reservas
        for (Encomenda encomenda : expedicaoEmPreparacao.getEncomendas()) {
            for (LinhaEncomenda linha : encomenda.getLinhasEncomenda()) {
                for (Reserva reserva : linha.getReservas()) {
                    // Decrementa stock
                    Stock stock = reserva.getStock();
                    stock.decrementarQuantidade(reserva.getQuantidadeReservada());
                    stock.libertarReserva(reserva.getQuantidadeReservada());

                    // Finaliza reserva
                    reserva.finalizar();

                    // Cria linha de expedição
                    LinhaExpedicao linhaExp = new LinhaExpedicao(
                            linha.getProduto(),
                            stock.getLote(),
                            reserva.getQuantidadeReservada()
                    );
                    expedicaoEmPreparacao.adicionarLinhaExpedicao(linhaExp);
                }
            }
        }
    }

    /**
     * Confirma a encomenda preparada
     */
    public Expedicao confirmarEncomenda() {
        if (expedicaoEmPreparacao == null) {
            throw new IllegalStateException("Nenhuma preparação de expedição em curso!");
        }

        expedicaoEmPreparacao.setId(nextExpedicaoId++);
        expedicaoEmPreparacao.confirmarPreparacao();

        expedicoes.put(expedicaoEmPreparacao.getId(), expedicaoEmPreparacao);

        Expedicao preparada = expedicaoEmPreparacao;
        expedicaoEmPreparacao = null;
        return preparada;
    }

    // ========== UC11: Consultar Inventário por Localização ==========

    /**
     * Consulta inventário por localização
     */
    public List<Stock> consultarInventario(Long localizacaoId) {
        return stocks.values().stream()
                .filter(s -> s.getLocalizacao().getId().equals(localizacaoId))
                .sorted(Comparator.comparing(s -> s.getProduto().getNome()))
                .collect(Collectors.toList());
    }

    /**
     * Lista todas as localizações
     */
    public List<Localizacao> listarTodasLocalizacoes() {
        return new ArrayList<>(localizacoes.values());
    }

    // ========== UC12: Mover Expedição ==========

    /**
     * Inicia movimentação de expedição
     */
    public List<Expedicao> moverExpedicao() {
        if (!(utilizadorAutenticado instanceof OperadorArmazem)) {
            throw new SecurityException("Apenas operadores de armazém podem mover expedições!");
        }

        return expedicoes.values().stream()
                .filter(e -> "por_expedir".equals(e.getEstado()))
                .collect(Collectors.toList());
    }

    /**
     * Move expedição para nova localização
     */
    public void confirmarMovimentacaoExpedicao(Long expedicaoId, Long localizacaoId) {
        Expedicao expedicao = expedicoes.get(expedicaoId);
        if (expedicao == null) {
            throw new IllegalArgumentException("Expedição não encontrada!");
        }

        if (!"por_expedir".equals(expedicao.getEstado())) {
            throw new IllegalStateException("Expedição já foi expedida!"); // alt: 3a
        }

        Localizacao novaLocalizacao = localizacoes.get(localizacaoId);
        if (novaLocalizacao == null) {
            throw new IllegalArgumentException("Localização inválida!"); // alt: 5a
        }

        Localizacao localizacaoAnterior = expedicao.getLocalizacao();
        expedicao.moverPara(novaLocalizacao);

        // Cria histórico de movimentação
        HistoricoMovimentacao historico = new HistoricoMovimentacao(
                localizacaoAnterior, novaLocalizacao, utilizadorAutenticado, expedicao
        );
        historico.setId(nextHistoricoId++);
        historicoMovimentacoes.put(historico.getId(), historico);
    }

    // ========== UC13: Aprovar Ajuste de Stock ==========

    /**
     * Consulta ajustes pendentes
     */
    public List<AjusteStock> consultarAjustes() {
        if (!(utilizadorAutenticado instanceof GestorLogistico)) {
            throw new SecurityException("Apenas gestores logísticos podem aprovar ajustes!");
        }

        return ajustesStock.values().stream()
                .filter(a -> "pendente".equals(a.getEstado()))
                .sorted(Comparator.comparing(AjusteStock::getDataCriacao))
                .collect(Collectors.toList());
    }

    /**
     * Aprova ou rejeita um ajuste
     */
    public void confirmarDecisaoAjuste(Long ajusteId, boolean aprovar, String comentario) {
        AjusteStock ajuste = ajustesStock.get(ajusteId);
        if (ajuste == null) {
            throw new IllegalArgumentException("Ajuste não encontrado!");
        }

        if (aprovar) {
            // Busca o stock correspondente
            Stock stock = stocks.values().stream()
                    .filter(s -> s.getProduto().equals(ajuste.getProduto()))
                    .filter(s -> s.getLocalizacao().equals(ajuste.getLocalizacao()))
                    .findFirst()
                    .orElseThrow(() -> new IllegalStateException("Stock não encontrado!"));

            // Verifica se levaria a negativo
            if (ajuste.levariaStockNegativo(stock.getQuantidade())) {
                // Requer confirmação explícita (alt: 3a)
                // Por simplicidade, vamos permitir mas registar no comentário
                comentario += " [ATENÇÃO: Stock ficou negativo]";
            }

            // Ajusta o stock
            stock.ajustarQuantidade(ajuste.getQuantidadeAjustada());
            ajuste.aprovar((GestorLogistico) utilizadorAutenticado, comentario);
        } else {
            ajuste.rejeitar((GestorLogistico) utilizadorAutenticado, comentario);
        }
    }

    // ========== UC16: Criar Ajuste de Stock ==========

    /**
     * Cria um novo ajuste de stock
     */
    public AjusteStock criarAjuste(String skuProduto, Long localizacaoId,
                                   int quantidadeAjustada, String motivo) {
        if (!(utilizadorAutenticado instanceof OperadorArmazem)) {
            throw new SecurityException("Apenas operadores de armazém podem criar ajustes!");
        }

        Product produto = buscarProdutoPorSku(skuProduto);
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado!");
        }

        Localizacao localizacao = localizacoes.get(localizacaoId);
        if (localizacao == null) {
            throw new IllegalArgumentException("Localização não encontrada!");
        }

        AjusteStock ajuste = new AjusteStock(produto, localizacao, quantidadeAjustada,
                motivo, utilizadorAutenticado);
        ajuste.setId(nextAjusteStockId++);
        ajustesStock.put(ajuste.getId(), ajuste);

        return ajuste;
    }

    // ========== UC17: Editar Produto ==========

    /**
     * Edita os dados de um produto (UC17)
     * Apenas administrador.
     * Não altera o SKU (mantém-se como identificador).
     */
    public boolean editarProduto(Long produtoId, String novoNome, String novaUnidadeMedida,
                                 String novasRestricoes, boolean exigeValidade) {
        if (!(utilizadorAutenticado instanceof Administrador)) {
            throw new SecurityException("Apenas administradores podem editar produtos!");
        }

        Product produto = produtos.get(produtoId);
        if (produto == null) return false;

        produto.atualizarDados(novoNome, novaUnidadeMedida, novasRestricoes, exigeValidade);
        return true;
    }

    // ========== UC18: Remover Produto ==========

    /**
     * Remove um produto do sistema (UC18)
     * Só remove se não houver stock e não existirem reservas/linhas pendentes.
     * Remove também entradas "vazias" associadas (stocks/lotes/reservas) se existirem.
     */
    public boolean removerProduto(Long produtoId) {
        if (!(utilizadorAutenticado instanceof Administrador)) {
            throw new SecurityException("Apenas administradores podem remover produtos!");
        }

        Product produto = produtos.get(produtoId);
        if (produto == null) return false;

        // Regra base: não pode remover se houver stock total no produto
        if (!produto.podeSerRemovido()) {
            return false;
        }

        // Segurança extra: não remover se existir stock/reserva associada
        boolean existeStockOuReserva = stocks.values().stream()
                .anyMatch(s -> s.getProduto().equals(produto) &&
                        (s.getQuantidade() > 0 || s.getQuantidadeReservada() > 0));

        if (existeStockOuReserva) {
            return false;
        }

        boolean existeReserva = reservas.values().stream()
                .anyMatch(r -> r.getStock() != null && r.getStock().getProduto().equals(produto));

        if (existeReserva) {
            return false;
        }

        // Opcional (mas recomendado): não remover se produto estiver em encomendas ainda ativas
        boolean usadoEmEncomendasAtivas = encomendas.values().stream()
                .filter(e -> !"cancelada".equalsIgnoreCase(e.getEstado()))
                .anyMatch(e -> e.getLinhasEncomenda().stream()
                        .anyMatch(l -> l.getProduto().equals(produto)));

        if (usadoEmEncomendasAtivas) {
            return false;
        }

        // Limpeza: remover stocks “vazios” do produto, reservas associadas e lotes sem stock
        // (Como já garantimos stock=0, isto tende a ser seguro)
        stocks.entrySet().removeIf(entry -> entry.getValue().getProduto().equals(produto));
        reservas.entrySet().removeIf(entry -> entry.getValue().getStock() != null &&
                entry.getValue().getStock().getProduto().equals(produto));

        lotes.entrySet().removeIf(entry -> entry.getValue().getProduto().equals(produto));

        // Finalmente: remover o produto do mapa
        produtos.remove(produtoId);
        return true;
    }


    // ========== UC20: Remover Fornecedor ==========

    /**
     * Remove um fornecedor do sistema .
     * Regras:
     * - Só Administrador pode remover.
     * - Não remove se existir alguma receção associada ao fornecedor.
     * - Não remove se existir algum produto associado ao fornecedor.
     *
     * @return true se removeu, false se não foi possível
     */
    public boolean removerFornecedor(Long fornecedorId) {
        if (!(utilizadorAutenticado instanceof Administrador)) {
            throw new SecurityException("Apenas administradores podem remover fornecedores!");
        }

        Fornecedor fornecedor = fornecedores.get(fornecedorId);
        if (fornecedor == null) {
            return false;
        }

        // Dependência 1: Receções associadas
        boolean temRececoes = recepcoes.values().stream()
                .anyMatch(r -> r.getFornecedor() != null && r.getFornecedor().equals(fornecedor));

        if (temRececoes) {
            return false;
        }

        // Dependência 2: Produtos associados (se estiveres a usar Product.setFornecedor em algum lado)
        boolean temProdutos = produtos.values().stream()
                .anyMatch(p -> p.getFornecedor() != null && p.getFornecedor().equals(fornecedor));

        if (temProdutos) {
            return false;
        }

        fornecedores.remove(fornecedorId);
        return true;
    }

    // ========== UC21: Expedir Encomenda ==========

    /**
     * Expede uma encomenda
     */
    public void expedirEncomenda(Long expedicaoId, Long transportadorId) {
        if (!(utilizadorAutenticado instanceof OperadorArmazem)) {
            throw new SecurityException("Apenas operadores de armazém podem expedir encomendas!");
        }

        Expedicao expedicao = expedicoes.get(expedicaoId);
        if (expedicao == null) {
            throw new IllegalArgumentException("Expedição não encontrada!");
        }

        Transportador transportador = transportadores.get(transportadorId);
        if (transportador == null) {
            throw new IllegalArgumentException("Transportador não encontrado!");
        }

        expedicao.expedir(transportador);
    }

    /**
     * Lista todos os transportadores
     */
    public List<Transportador> listarTodosTransportadores() {
        return new ArrayList<>(transportadores.values());
    }

    // ========== UC22: Gerir Loja ==========

    /**
     * Cria uma nova loja
     */
    public Loja criarLoja(String codigo, String nome, String morada) {
        if (!(utilizadorAutenticado instanceof Administrador)) {
            throw new SecurityException("Apenas administradores podem gerir lojas!");
        }

        Loja loja = new Loja(codigo, nome, morada);
        loja.setId(nextLojaId++);
        lojas.put(loja.getId(), loja);
        return loja;
    }

    /**
     * Lista todas as lojas
     */
    public List<Loja> listarTodasLojas() {
        return new ArrayList<>(lojas.values());
    }

    /**
     * Edita uma loja
     */
    public void editarLoja(Long lojaId, String codigo, String nome, String morada) {
        Loja loja = lojas.get(lojaId);
        if (loja == null) {
            throw new IllegalArgumentException("Loja não encontrada!");
        }
        loja.atualizarDados(codigo, nome, morada);
    }

    /**
     * Remove uma loja
     */
    public boolean removerLoja(Long lojaId) {
        Loja loja = lojas.get(lojaId);
        if (loja == null) return false;

        // Verifica dependências (encomendas)
        boolean temEncomendas = encomendas.values().stream()
                .anyMatch(e -> e.getLoja().equals(loja));

        if (temEncomendas) {
            return false; // Não pode remover
        }

        lojas.remove(lojaId);
        return true;
    }

    // ========== UC23: Gerir Localização ==========

    /**
     * Cria uma nova localização
     */
    public Localizacao criarLocalizacao(String tipo, int capacidadeMaxima,
                                        boolean suportaFrio, boolean suportaPerigoso) {
        if (!(utilizadorAutenticado instanceof Administrador)) {
            throw new SecurityException("Apenas administradores podem gerir localizações!");
        }

        Localizacao localizacao = new Localizacao(tipo, capacidadeMaxima, suportaFrio, suportaPerigoso);
        localizacao.setId(nextLocalizacaoId++);
        localizacoes.put(localizacao.getId(), localizacao);
        return localizacao;
    }

    /**
     * Edita uma localização
     */
    public void editarLocalizacao(Long localizacaoId, String tipo, int capacidadeMaxima,
                                  boolean suportaFrio, boolean suportaPerigoso) {
        Localizacao localizacao = localizacoes.get(localizacaoId);
        if (localizacao == null) {
            throw new IllegalArgumentException("Localização não encontrada!");
        }
        localizacao.atualizarDados(tipo, capacidadeMaxima, suportaFrio, suportaPerigoso);
    }

    /**
     * Remove uma localização
     */
    public boolean removerLocalizacao(Long localizacaoId) {
        Localizacao localizacao = localizacoes.get(localizacaoId);
        if (localizacao == null) return false;

        if (!localizacao.podeSerRemovida()) {
            return false;
        }

        localizacoes.remove(localizacaoId);
        return true;
    }

    // ========== Métodos auxiliares para exportar dados (Persistência) ==========

    public Map<Long, Utilizador> getUtilizadores() { return utilizadores; }
    public Map<Long, Fornecedor> getFornecedores() { return fornecedores; }
    public Map<Long, Product> getProdutos() { return produtos; }
    public Map<Long, Localizacao> getLocalizacoes() { return localizacoes; }
    public Map<Long, Stock> getStocks() { return stocks; }
    public Map<Long, Lote> getLotes() { return lotes; }
    public Map<Long, Recepcao> getRecepcoes() { return recepcoes; }
    public Map<Long, Loja> getLojas() { return lojas; }
    public Map<Long, Encomenda> getEncomendas() { return encomendas; }
    public Map<Long, Expedicao> getExpedicoes() { return expedicoes; }
    public Map<Long, Transportador> getTransportadores() { return transportadores; }

    public void setUtilizadores(Map<Long, Utilizador> utilizadores) { this.utilizadores = utilizadores; }
    public void setFornecedores(Map<Long, Fornecedor> fornecedores) { this.fornecedores = fornecedores; }
    public void setProdutos(Map<Long, Product> produtos) { this.produtos = produtos; }
    public void setLocalizacoes(Map<Long, Localizacao> localizacoes) { this.localizacoes = localizacoes; }
    public void setStocks(Map<Long, Stock> stocks) { this.stocks = stocks; }
    public void setLotes(Map<Long, Lote> lotes) { this.lotes = lotes; }
    public void setRecepcoes(Map<Long, Recepcao> recepcoes) { this.recepcoes = recepcoes; }
    public void setLojas(Map<Long, Loja> lojas) { this.lojas = lojas; }
    public void setEncomendas(Map<Long, Encomenda> encomendas) { this.encomendas = encomendas; }
    public void setExpedicoes(Map<Long, Expedicao> expedicoes) { this.expedicoes = expedicoes; }
    public void setTransportadores(Map<Long, Transportador> transportadores) { this.transportadores = transportadores; }
}