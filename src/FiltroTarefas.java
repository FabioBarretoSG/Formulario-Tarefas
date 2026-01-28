import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class FiltroTarefas extends FormularioCadastramento {
    public void abrir() {
        JFrame frame = new JFrame("Filtro de Tarefa");
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(20, 250, 200));
        frame.setVisible(true);

        JLabel filtroPrioridade = new JLabel("Selecione o tipo de Prioridade:");
        frame.add(filtroPrioridade);
        filtroPrioridade.setBounds(40, 10, 250, 70);
        filtroPrioridade.setFont(new Font("Arial", Font.BOLD, 12));

        JLabel testandoFiltro = new JLabel("Opção do Filtro");
        frame.add(testandoFiltro);
        testandoFiltro.setBounds(40, 500, 300, 70);
        testandoFiltro.setFont(new Font("Arial", Font.BOLD, 16));
        testandoFiltro.setForeground(Color.red);
        testandoFiltro.setText("*");

        JComboBox<String> filtroTarefa = new JComboBox<>(new String[] {"Alta", "Média", "Baixa"});
        frame.add(filtroTarefa);
        filtroTarefa.setBounds(40, 60, 70, 20);
        filtroTarefa.setBackground(Color.white);
        filtroTarefa.setFont(new Font("Arial", Font.BOLD, 12));

        JButton btnFechar = new JButton("Fechar");
        btnFechar.setBounds(340, 500, 100, 35);
        ImageIcon fechar = new ImageIcon(FormularioCadastramento.class.getResource("/Icons/Fechar 16px.png"));
        btnFechar.setIcon(fechar);
        btnFechar.addActionListener((ActionEvent e) -> frame.dispose());
        frame.add(btnFechar);

        DefaultListModel<String> modeloListaFiltro = new DefaultListModel<>();
        JList<String> tarefasFiltradas = new JList<>(modeloListaFiltro);
        JScrollPane scrollLista = new JScrollPane(tarefasFiltradas);
        scrollLista.setBounds(40, 110, 400, 380);
        tarefasFiltradas.setBackground(new Color(250, 240, 230));
        frame.add(scrollLista);

        // define uma seleção inicial
        filtroTarefa.setSelectedIndex(0);

        DefaultListModel<String> modelo = MODELO_COMPARTILHADO;


        // vai imprimir mensagem no Label e filtrar as Tarefas
        filtroTarefa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                testandoFiltro.setText("Tarefas com Prioridade " + filtroTarefa.getSelectedItem().toString());
                modeloListaFiltro.clear();
                String filtro = filtroTarefa.getSelectedItem().toString();
                int i = modelo.getSize();

                for (int j = 0; j < i; j++) {
                    String item = modelo.getElementAt(j);
                    if (item != null && item.toLowerCase().contains(filtro.toLowerCase())) {
                        modeloListaFiltro.addElement(item);
                    }
                }
            }
        });
    }
}


