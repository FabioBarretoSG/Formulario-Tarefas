import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class FormularioCadastramento {

    public static DefaultListModel<String> MODELO_COMPARTILHADO = new DefaultListModel<>();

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

        // Carregar tarefas do CSV
        File arquivo = new File("tarefas.csv");
        if (arquivo.exists()) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {
                String linha;
                boolean primeiraLinha = true;
                while ((linha = reader.readLine()) != null) {
                    if (primeiraLinha) {
                        primeiraLinha = false;
                        continue;
                    }
                    String[] dados = linha.split(",");
                    if (dados.length >= 4) {
                        String nome = dados[0];
                        String prioridade = dados[2];
                        String dataEntrega = dados[3];
                        modeloLista.addElement(nome + " | " + prioridade + " | " + dataEntrega);
                    }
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
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate dataEntrega = LocalDate.parse(txtData.getText(), formatter);
                String statusTarefa = (String) cbStatus.getSelectedItem();

                if (nome == null || nome.trim().length() < 5) {
                    JOptionPane.showMessageDialog(
                            null,
                            "O nome da tarefa deve ter pelo menos 5 letras.",
                            "Erro de Validação",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                LocalDate hoje = LocalDate.now();
                if (dataEntrega.isBefore(hoje)) {
                    JOptionPane.showMessageDialog(
                            null,
                            "A data de entrega não pode ser anterior à data atual.",
                            "Erro de Validação",
                            JOptionPane.ERROR_MESSAGE
                    );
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
                    if (arquivo.length() == 0) {
                        writer.write("Nome,Descrição,Prioridade,DataEntrega");
                        writer.newLine();
                    }
                    writer.write(nome + "," + descricao + "," + prioridade + "," + dataEntrega);
                    writer.newLine();
                    JOptionPane.showMessageDialog(frame, "Tarefa cadastrada com sucesso!");
                    modeloLista.addElement(novaTarefa.getNome() + "  |  " + novaTarefa.getPrioridade() + "  |  " + novaTarefa.getDataEntrega());
                }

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
