package warehouse.services;

import warehouse.controllers.SistemaController;
import warehouse.domain.users.*;
import warehouse.domain.products.*;
import warehouse.domain.stock.*;
import warehouse.domain.reception.*;
import warehouse.domain.orders.*;
import warehouse.domain.expedition.*;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Gestor de persistência de dados
 * Responsável por carregar e guardar dados do sistema em formato JSON simplificado
 * Casos de uso: Startup e Shutdown
 */
public class DataManager {
    private static final String DATA_FILE = "data/warehouse_data.txt";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    /**
     * Carrega dados do ficheiro para o controller (UC: Startup)
     */
    public void carregarDados(SistemaController controller) {
        File file = new File(DATA_FILE);

        if (!file.exists()) {
            System.out.println("Ficheiro de dados não encontrado. A iniciar com dados padrão...");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            System.out.println("A carregar dados do sistema...");

            String linha;
            String secaoAtual = "";

            while ((linha = reader.readLine()) != null) {
                linha = linha.trim();

                // Ignora linhas vazias e comentários
                if (linha.isEmpty() || linha.startsWith("#")) {
                    continue;
                }

                // Detecta mudança de seção
                if (linha.startsWith("[") && linha.endsWith("]")) {
                    secaoAtual = linha.substring(1, linha.length() - 1);
                    continue;
                }

                // Processa linha conforme a seção
                processarLinha(controller, secaoAtual, linha);
            }

            System.out.println("✓ Dados carregados com sucesso!");

        } catch (IOException e) {
            System.err.println("✗ Erro ao carregar dados: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("✗ Erro ao processar dados: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Processa uma linha conforme a seção
     */
    private void processarLinha(SistemaController controller, String secao, String linha) {
        String[] partes = linha.split("\\|");

        try {
            switch (secao) {
                case "UTILIZADORES":
                    carregarUtilizador(controller, partes);
                    break;
                case "FORNECEDORES":
                    carregarFornecedor(controller, partes);
                    break;
                case "PRODUTOS":
                    carregarProduto(controller, partes);
                    break;
                case "LOCALIZACOES":
                    carregarLocalizacao(controller, partes);
                    break;
                case "LOJAS":
                    carregarLoja(controller, partes);
                    break;
                case "TRANSPORTADORES":
                    carregarTransportador(controller, partes);
                    break;
                case "LOTES":
                    carregarLote(controller, partes);
                    break;
                case "STOCKS":
                    carregarStock(controller, partes);
                    break;
            }
        } catch (Exception e) {
            System.err.println("Erro ao processar linha: " + linha);
            System.err.println("Erro: " + e.getMessage());
        }
    }

    /**
     * Carrega utilizador
     */
    private void carregarUtilizador(SistemaController controller, String[] partes) {
        Long id = Long.parseLong(partes[0]);
        String papel = partes[1];
        String primeiroNome = partes[2];
        String ultimoNome = partes[3];
        String email = partes[4];
        String nomeUtilizador = partes[5];
        String password = partes[6];

        Utilizador utilizador = switch (papel) {
            case "Administrador" -> new Administrador(id, primeiroNome, ultimoNome, email, nomeUtilizador, password);
            case "OperadorRecepcao" -> new OperadorRecepcao(id, primeiroNome, ultimoNome, email, nomeUtilizador, password, true);
            case "OperadorArmazem" -> new OperadorArmazem(id, primeiroNome, ultimoNome, email, nomeUtilizador, password, false);
            case "OperadorSelecao" -> new OperadorSelecao(id, primeiroNome, ultimoNome, email, nomeUtilizador, password, 0.0);
            case "GestorLogistico" -> new GestorLogistico(id, primeiroNome, ultimoNome, email, nomeUtilizador, password, true, "Logística");
            default -> null;
        };

        if (utilizador != null) {
            controller.getUtilizadores().put(id, utilizador);
        }
    }

    /**
     * Carrega fornecedor
     */
    private void carregarFornecedor(SistemaController controller, String[] partes) {
        Long id = Long.parseLong(partes[0]);
        String nome = partes[1];
        String email = partes[2];
        String telefone = partes[3];
        boolean ativo = Boolean.parseBoolean(partes[4]);

        Fornecedor fornecedor = new Fornecedor(id, nome, email, null, telefone, 0, ativo);
        controller.getFornecedores().put(id, fornecedor);
    }

    /**
     * Carrega produto
     */
    private void carregarProduto(SistemaController controller, String[] partes) {
        Long id = Long.parseLong(partes[0]);
        String sku = partes[1];
        String nome = partes[2];
        String unidadeMedida = partes[3];
        String restricoes = partes[4].equals("NONE") ? "" : partes[4];
        boolean exigeValidade = Boolean.parseBoolean(partes[5]);
        LocalDate dataCriacao = LocalDate.parse(partes[6], DATE_FORMATTER);

        Product produto = new Product(id, sku, nome, unidadeMedida, restricoes, exigeValidade, dataCriacao);
        controller.getProdutos().put(id, produto);
    }

    /**
     * Carrega localização
     */
    private void carregarLocalizacao(SistemaController controller, String[] partes) {
        Long id = Long.parseLong(partes[0]);
        String tipo = partes[1];
        String descricao = partes[2];
        int capacidadeMaxima = Integer.parseInt(partes[3]);
        boolean suportaFrio = Boolean.parseBoolean(partes[4]);
        boolean suportaPerigoso = Boolean.parseBoolean(partes[5]);

        Localizacao localizacao = new Localizacao(id, tipo, descricao, capacidadeMaxima, suportaFrio, suportaPerigoso);
        controller.getLocalizacoes().put(id, localizacao);
    }

    /**
     * Carrega loja
     */
    private void carregarLoja(SistemaController controller, String[] partes) {
        Long id = Long.parseLong(partes[0]);
        String codigo = partes[1];
        String nome = partes[2];
        String morada = partes[3];
        boolean ativa = Boolean.parseBoolean(partes[4]);

        Loja loja = new Loja(id, codigo, nome, morada, null, null, ativa);
        controller.getLojas().put(id, loja);
    }

    /**
     * Carrega transportador
     */
    private void carregarTransportador(SistemaController controller, String[] partes) {
        Long id = Long.parseLong(partes[0]);
        String nome = partes[1];
        String contacto = partes[2];
        String email = partes[3];
        boolean ativo = Boolean.parseBoolean(partes[4]);

        Transportador transportador = new Transportador(id, nome, null, contacto, email, null, ativo);
        controller.getTransportadores().put(id, transportador);
    }

    /**
     * Carrega lote
     */
    private void carregarLote(SistemaController controller, String[] partes) {
        Long id = Long.parseLong(partes[0]);
        String codigoLote = partes[1];
        Long produtoId = Long.parseLong(partes[2]);
        LocalDate dataFabrico = LocalDate.parse(partes[3], DATE_FORMATTER);
        LocalDate dataValidade = partes[4].equals("NULL") ? null : LocalDate.parse(partes[4], DATE_FORMATTER);
        int quantidadeInicial = Integer.parseInt(partes[5]);
        int quantidadeAtual = Integer.parseInt(partes[6]);
        String estado = partes[7];

        Product produto = controller.getProdutos().get(produtoId);
        if (produto != null) {
            Lote lote = new Lote(id, codigoLote, produto, dataFabrico, dataValidade, quantidadeInicial, estado);
            lote.setQuantidadeAtual(quantidadeAtual);
            controller.getLotes().put(id, lote);
        }
    }

    /**
     * Carrega stock
     */
    private void carregarStock(SistemaController controller, String[] partes) {
        Long id = Long.parseLong(partes[0]);
        Long produtoId = Long.parseLong(partes[1]);
        Long localizacaoId = Long.parseLong(partes[2]);
        Long loteId = partes[3].equals("NULL") ? null : Long.parseLong(partes[3]);
        int quantidade = Integer.parseInt(partes[4]);
        int quantidadeReservada = Integer.parseInt(partes[5]);
        String estado = partes[6];

        Product produto = controller.getProdutos().get(produtoId);
        Localizacao localizacao = controller.getLocalizacoes().get(localizacaoId);
        Lote lote = loteId != null ? controller.getLotes().get(loteId) : null;

        if (produto != null && localizacao != null) {
            Stock stock = new Stock(id, produto, localizacao, lote, quantidade, quantidadeReservada, estado);
            controller.getStocks().put(id, stock);

            // Atualiza quantidade total do produto
            produto.setQuantidadeStock(produto.getQuantidadeStock() + quantidade);
        }
    }

    /**
     * Guarda dados do controller no ficheiro (UC: Shutdown)
     */
    public void guardarDados(SistemaController controller) {
        try {
            // Cria diretório se não existir
            File file = new File(DATA_FILE);
            file.getParentFile().mkdirs();

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                System.out.println("\nA guardar dados do sistema...");

                // Cabeçalho
                writer.write("# SISTEMA DE GESTÃO DE ARMAZÉM - DADOS PERSISTENTES\n");
                writer.write("# Gerado em: " + LocalDateTime.now().format(DATETIME_FORMATTER) + "\n");
                writer.write("# Formato: campo1|campo2|campo3|...\n");
                writer.write("\n");

                // Guarda cada seção
                guardarUtilizadores(writer, controller);
                guardarFornecedores(writer, controller);
                guardarProdutos(writer, controller);
                guardarLocalizacoes(writer, controller);
                guardarLojas(writer, controller);
                guardarTransportadores(writer, controller);
                guardarLotes(writer, controller);
                guardarStocks(writer, controller);

                System.out.println("✓ Dados guardados com sucesso em: " + DATA_FILE);

            }
        } catch (IOException e) {
            System.err.println("✗ Erro ao guardar dados: " + e.getMessage());
        }
    }

    /**
     * Guarda utilizadores
     */
    private void guardarUtilizadores(BufferedWriter writer, SistemaController controller) throws IOException {
        writer.write("[UTILIZADORES]\n");
        writer.write("# Formato: id|papel|primeiroNome|ultimoNome|email|nomeUtilizador|password\n");

        for (Utilizador u : controller.getUtilizadores().values()) {
            writer.write(String.format("%d|%s|%s|%s|%s|%s|%s\n",
                    u.getId(), u.getPapel(), u.getPrimeiroNome(), u.getUltimoNome(),
                    u.getEmail(), u.getNomeUtilizador(), u.getPassword()));
        }
        writer.write("\n");
    }

    /**
     * Guarda fornecedores
     */
    private void guardarFornecedores(BufferedWriter writer, SistemaController controller) throws IOException {
        writer.write("[FORNECEDORES]\n");
        writer.write("# Formato: id|nome|email|telefone|ativo\n");

        for (Fornecedor f : controller.getFornecedores().values()) {
            writer.write(String.format("%d|%s|%s|%s|%s\n",
                    f.getId(), f.getNome(), f.getContactoLogistico(), f.getTelefone(), f.isAtivo()));
        }
        writer.write("\n");
    }

    /**
     * Guarda produtos
     */
    private void guardarProdutos(BufferedWriter writer, SistemaController controller) throws IOException {
        writer.write("[PRODUTOS]\n");
        writer.write("# Formato: id|sku|nome|unidadeMedida|restricoes|exigeValidade|dataCriacao\n");

        for (Product p : controller.getProdutos().values()) {
            String restricoes = p.getRestricoes() == null || p.getRestricoes().isEmpty() ? "NONE" : p.getRestricoes();
            writer.write(String.format("%d|%s|%s|%s|%s|%s|%s\n",
                    p.getId(), p.getSku(), p.getNome(), p.getUnidadeMedida(),
                    restricoes, p.isExigeValidade(), p.getDataCriacao().format(DATE_FORMATTER)));
        }
        writer.write("\n");
    }

    /**
     * Guarda localizações
     */
    private void guardarLocalizacoes(BufferedWriter writer, SistemaController controller) throws IOException {
        writer.write("[LOCALIZACOES]\n");
        writer.write("# Formato: id|tipo|descricao|capacidadeMaxima|suportaFrio|suportaPerigoso\n");

        for (Localizacao loc : controller.getLocalizacoes().values()) {
            writer.write(String.format("%d|%s|%s|%d|%s|%s\n",
                    loc.getId(), loc.getTipo(), loc.getDescricao(), loc.getCapacidadeMaxima(),
                    loc.isSuportaFrio(), loc.isSuportaPerigoso()));
        }
        writer.write("\n");
    }

    /**
     * Guarda lojas
     */
    private void guardarLojas(BufferedWriter writer, SistemaController controller) throws IOException {
        writer.write("[LOJAS]\n");
        writer.write("# Formato: id|codigo|nome|morada|ativa\n");

        for (Loja l : controller.getLojas().values()) {
            writer.write(String.format("%d|%s|%s|%s|%s\n",
                    l.getId(), l.getCodigo(), l.getNome(), l.getMorada(), l.isAtiva()));
        }
        writer.write("\n");
    }

    /**
     * Guarda transportadores
     */
    private void guardarTransportadores(BufferedWriter writer, SistemaController controller) throws IOException {
        writer.write("[TRANSPORTADORES]\n");
        writer.write("# Formato: id|nome|contacto|email|ativo\n");

        for (Transportador t : controller.getTransportadores().values()) {
            writer.write(String.format("%d|%s|%s|%s|%s\n",
                    t.getId(), t.getNome(), t.getContacto(), t.getEmail(), t.isAtivo()));
        }
        writer.write("\n");
    }

    /**
     * Guarda lotes
     */
    private void guardarLotes(BufferedWriter writer, SistemaController controller) throws IOException {
        writer.write("[LOTES]\n");
        writer.write("# Formato: id|codigoLote|produtoId|dataFabrico|dataValidade|quantidadeInicial|quantidadeAtual|estado\n");

        for (Lote lote : controller.getLotes().values()) {
            String dataValidade = lote.getDataValidade() != null ?
                    lote.getDataValidade().format(DATE_FORMATTER) : "NULL";

            writer.write(String.format("%d|%s|%d|%s|%s|%d|%d|%s\n",
                    lote.getId(), lote.getCodigoLote(), lote.getProduto().getId(),
                    lote.getDataFabrico().format(DATE_FORMATTER), dataValidade,
                    lote.getQuantidadeInicial(), lote.getQuantidadeAtual(), lote.getEstado()));
        }
        writer.write("\n");
    }

    /**
     * Guarda stocks
     */
    private void guardarStocks(BufferedWriter writer, SistemaController controller) throws IOException {
        writer.write("[STOCKS]\n");
        writer.write("# Formato: id|produtoId|localizacaoId|loteId|quantidade|quantidadeReservada|estado\n");

        for (Stock s : controller.getStocks().values()) {
            String loteId = s.getLote() != null ? s.getLote().getId().toString() : "NULL";

            writer.write(String.format("%d|%d|%d|%s|%d|%d|%s\n",
                    s.getId(), s.getProduto().getId(), s.getLocalizacao().getId(),
                    loteId, s.getQuantidade(), s.getQuantidadeReservada(), s.getEstado()));
        }
        writer.write("\n");
    }
}