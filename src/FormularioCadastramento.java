import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static java.util.Map.entry;


public class FormularioCadastramento {

    public static DefaultListModel<String> MODELO_COMPARTILHADO = new DefaultListModel<>();

    public static void excluirPorNome(String caminhoCSV, String nomeSelecionado) throws Exception {
        List<String> linhas = Files.readAllLines(Paths.get(caminhoCSV), StandardCharsets.UTF_8);
        List<String> novas = new ArrayList<>();

        for (String linha : linhas) {
            if (linha == null || linha.isBlank()) {
                continue;
            }
            String[] dados = linha.split("\\s*,\\s*");
            String nomeCSV = (dados.length >= 1) ? dados[0] : "";

            if (!nomeCSV.trim().equalsIgnoreCase(nomeSelecionado.trim())) {
                novas.add(linha);
            }
        }

        Files.write(Paths.get(caminhoCSV), novas, StandardCharsets.UTF_8);
    }

    private static final List<Tarefa> tarefas = new ArrayList<>();


    public static void main(String[] args) {
        JFrame frame = new JFrame("Cadastro de Tarefa");
        frame.setSize(540, 730);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(20, 200, 220));

        // Nome
        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(50, 20, 100, 25);
        frame.add(lblNome);

        JTextField txtNome = new JTextField();
        txtNome.setBounds(160, 20, 300, 25);
        txtNome.setBackground(new Color(180, 230, 210));
        frame.add(txtNome);

        // Descrição
        JLabel lblDescricao = new JLabel("Descrição:");
        lblDescricao.setBounds(50, 60, 100, 25);
        frame.add(lblDescricao);

        JTextField txtDescricao = new JTextField();
        txtDescricao.setBounds(160, 60, 300, 25);
        txtDescricao.setBackground(new Color(180, 230, 210));
        frame.add(txtDescricao);

        // Prioridade
        JLabel lblPrioridade = new JLabel("Prioridade:");
        lblPrioridade.setBounds(50, 100, 100, 25);
        frame.add(lblPrioridade);

        String[] prioridades = {"Alta", "Média", "Baixa"};
        JComboBox<String> cbPrioridade = new JComboBox<>(prioridades);
        cbPrioridade.setBounds(160, 100, 80, 25);
        cbPrioridade.setBackground(new Color(190, 255, 240));
        frame.add(cbPrioridade);

        // Data de Entrega
        JLabel lblData = new JLabel("Data de Entrega:");
        lblData.setBounds(50, 140, 120, 25);
        frame.add(lblData);

        JTextField txtData = new JTextField("dd/MM/yyyy");
        txtData.setBounds(160, 140, 300, 25);
        txtData.setBackground(new Color(180, 230, 210));
        frame.add(txtData);

        // Status da tarefa
        JLabel lblStatus = new JLabel("Status da Tarefa:");
        lblStatus.setBounds(50, 180, 120, 25);
        frame.add(lblStatus);

        String[] status = {"Pendente", "Em Andamento", "Concluída"};
        JComboBox<String> cbStatus = new JComboBox<>(status);
        cbStatus.setBounds(160, 180, 115, 25);
        cbStatus.setBackground(new Color(180, 250, 240));
        frame.add(cbStatus);

        // Botão Cadastrar
        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBounds(65, 240, 100, 35);
        btnCadastrar.setBorder(new BevelBorder(BevelBorder.RAISED));
        btnCadastrar.setIcon(new ImageIcon(FormularioCadastramento.class.getResource("/Icons/Adicionar.png")));
        frame.add(btnCadastrar);

        // Botão Excluir
        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.setBounds(205, 240, 100, 35);
        btnExcluir.setBorder(new BevelBorder(BevelBorder.RAISED));
        btnExcluir.setIcon(new ImageIcon(FormularioCadastramento.class.getResource("/Icons/Delete Melhor.png")));
        frame.add(btnExcluir);

        // Botão Filtrar
        JButton btnFiltrar = new JButton("Filtrar");
        btnFiltrar.setBounds(345, 240, 100, 35);
        btnFiltrar.setBorder(new BevelBorder(BevelBorder.RAISED));
        btnFiltrar.setIcon(new ImageIcon(FormularioCadastramento.class.getResource("/Icons/Filtrar.png")));
        frame.add(btnFiltrar);

        // Botão Fechar
        JButton btnFechar = new JButton("Fechar");
        btnFechar.setBounds(210, 620, 100, 40);
        btnFechar.setFont(new Font("Courier New", Font.BOLD, 16));
        btnFechar.setBackground(new Color(210, 160, 90));
        frame.add(btnFechar);

        // Lista de tarefas
        DefaultListModel<String> modeloLista = new DefaultListModel<>();
        JList<String> listaTarefas = new JList<>(modeloLista);
        JScrollPane scrollLista = new JScrollPane(listaTarefas);
        scrollLista.setBounds(50, 290, 410, 310);
        listaTarefas.setBackground(new Color(190, 230, 255));
        frame.add(scrollLista);

        MODELO_COMPARTILHADO = modeloLista;

        // Carregar tarefas do CSV ao abrir

        DateTimeFormatter formatadorData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalDate hoje = LocalDate.now();


        //Lista que será montada pela leitura das linhas do CSV, pulando o cabecalho
        List<String[]> tarefasRegistradas = new ArrayList<>();

        File arquivo = new File("tarefas.csv");
        if (arquivo.exists()) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {
                DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                String linha;
                boolean primeiraLinha = true;

                //pra pular o cabecalho
                while ((linha = reader.readLine()) != null) {
                    if (primeiraLinha) {
                        primeiraLinha = false;
                        continue;
                    }


                    //varios espacos virgula varios espacos
                    //regex101.com
                    String[] dados = linha.split("\\s*,\\s*");
                    if (dados.length >= 4) {
                        String nome = dados[0];
                        String prioridade = dados[2];
                        String dataEntregaStr = dados[3];
                        modeloLista.addElement(nome + " | " + prioridade + " | " + dataEntregaStr);

                        LocalDate dataEntrega = LocalDate.parse(dataEntregaStr, formatoData);
                        Tarefa t = new Tarefa(nome, prioridade, dataEntrega);
                        tarefas.add(t);


                        //preparando a Lista para usar Stream
                        tarefasRegistradas.add(dados);
                    }
                }

                tarefas.sort(Comparator.comparing(Tarefa::getDataEntrega)); // mais antigas primeiro

                modeloLista.clear();
                for (Tarefa t : tarefas){
                    modeloLista.addElement(t.getNome() + "  |  " + t.getPrioridade() + "  |  " + t.getDataEntrega().format(formatoData));
                }

                //aviso de proximidade de Tarefas
                List<String> avisosDataProxima = tarefasRegistradas.stream().map(d -> entry(d[0].trim(), d[3].trim()))
                        .filter(filtro -> {
                                try {
                                    LocalDate data = LocalDate.parse(filtro.getValue(), formatoData);
                                    long dias = ChronoUnit.DAYS.between(hoje, data );
                                    return dias >= 0 && dias <= 3;
                                } catch (DateTimeException ex) {
                                    return false;
                                }
                        }).map(e -> e.getKey() + " - " + e.getValue()).toList();

                if (!avisosDataProxima.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Atenção - Tarefas com prazo vencendo em 3 dias:\n\n" + String.join("\n\n", avisosDataProxima),
                            "Atenção aos prazos", JOptionPane.WARNING_MESSAGE);
                }

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Erro ao carregar tarefas: " + ex.getMessage());
            }
        }

        // Ação do botão Cadastrar
        btnCadastrar.addActionListener((ActionEvent e) -> {
            try {
                String nome = txtNome.getText();
                String descricao = txtDescricao.getText();
                String prioridade = (String) cbPrioridade.getSelectedItem();

                //validação da entrada Data
                String dataTexto = txtData.getText().trim(); // pegar a data como String para comparar com o REGEX

                //qualquer digito duas vezes, barra, novamente barra, qualquer digito quatro vezes
                String regex = "\\d{2}/\\d{2}/\\d{4}";

                if (!dataTexto.matches(regex)) {
                    JOptionPane.showMessageDialog(null, "Data inválida! \nDigite a data no formato dd/MM/yyyy", "Atenção", JOptionPane.WARNING_MESSAGE);
                }

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate dataEntrega = LocalDate.parse(txtData.getText(), formatter);
                String dataEntregaFor = dataEntrega.format(formatter);
                String statusTarefa = (String) cbStatus.getSelectedItem();


                if (statusTarefa != null && statusTarefa.trim().equalsIgnoreCase("Concluída")) {
                    int opcao = JOptionPane.showConfirmDialog(null, "Atenção - A Tarefa será cadastrada com Status de Concluída",
                            "Confirmar Status", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                    if (opcao != JOptionPane.YES_OPTION) {
                        return;
                    }

                }

                //validar entrada Nome da Tarefa
                if (nome == null || nome.trim().length() < 5) {
                    JOptionPane.showMessageDialog(null, "O nome da tarefa deve ter pelo menos 5 letras.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                //Validar Data como futura
                if (dataEntrega.isBefore(hoje)) {JOptionPane.showMessageDialog(null, "A data de entrega não pode ser anterior à data atual.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                    return;
                }


                int nivelPrioridade;
                if (prioridade.equals("Alta")) {
                    nivelPrioridade = 6;
                } else if (prioridade.equals("Média")) {
                    nivelPrioridade = 4;
                } else {
                    nivelPrioridade = 2;
                }


                Tarefa novaTarefa = new Tarefa(nome, descricao, prioridade, dataEntrega, nivelPrioridade, statusTarefa);
                novaTarefa.exibirResumo();
                novaTarefa.analisarTarefa();

                try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("tarefas.csv", true), StandardCharsets.UTF_8))) {

                    //verificar se o arquivo está vazio para colocar o cabecalho
                    if (arquivo.length() == 0) {
                        writer.write("Nome , Descrição , Prioridade , DataEntrega");
                        writer.newLine();
                    }

                    //grava a tarefa - escreve no CSV
                    writer.write(nome + " , " + descricao + " , " + prioridade + " , " + dataEntregaFor);
                    writer.newLine();

                    JOptionPane.showMessageDialog(frame, "Tarefa cadastrada com sucesso!");

                    //ordenando e reescrevendo o Painel
                    tarefas.add(novaTarefa);
                    tarefas.sort(Comparator.comparing(Tarefa::getDataEntrega));

                    modeloLista.clear();
                    for (Tarefa t : tarefas) {
                        modeloLista.addElement(t.getNome() + "  |  " + t.getPrioridade() + "  |  " + t.getDataEntrega().format(formatter));
                    }
                }

                //Limpar os campos após o cadastro
                txtNome.setText("");
                txtDescricao.setText("");
                cbPrioridade.setSelectedIndex(0);
                txtData.setText("dd/MM/yyyy");

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Erro ao salvar a tarefa: " + ex.getMessage());
            }
        });

        // Ação do botão Excluir
        btnExcluir.addActionListener((ActionEvent e) -> {
            String item = listaTarefas.getSelectedValue();
            //separando a linha pelo delimitador Barra e peqando a posição zero
            String nomeSelecionado = item.split("\\|")[0].trim();

            try {
                excluirPorNome("tarefas.csv", nomeSelecionado);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }

            int tarefaSelecionada = listaTarefas.getSelectedIndex();

            if (tarefaSelecionada != -1) {
                modeloLista.remove(tarefaSelecionada);
                JOptionPane.showMessageDialog(null, "Tarefa excluída com sucesso!");
            } else {
                JOptionPane.showMessageDialog(null, "Selecione uma tarefa para excluir.");
                    }
        });

        // Ação do botão Filtrar
        btnFiltrar.addActionListener((ActionEvent e) -> {
            new FiltroTarefas().abrir();
        });

        // Ação do botão Fechar
        btnFechar.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });

        frame.setVisible(true);
    }
}
