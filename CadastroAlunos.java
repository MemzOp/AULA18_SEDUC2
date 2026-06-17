import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CadastroAlunos {

    static String[] alunos = new String[10];
    static String[] idades = new String[10];
    static String[] cursos = new String[10];
    static int totalCadastrados = 0;

    static DefaultListModel<String> listModel = new DefaultListModel<>();
    static JList<String> listaAlunos = new JList<>(listModel);

    public static void main(String[] args) {
        JFrame frame = new JFrame("Sistema de Cadastro de Alunos");
        frame.setLayout(null);
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton btnCadastrar = new JButton("Cadastrar aluno");
        btnCadastrar.setBounds(20, 20, 150, 30);
        frame.add(btnCadastrar);

        JButton btnBuscar = new JButton("Buscar aluno");
        btnBuscar.setBounds(20, 60, 150, 30);
        frame.add(btnBuscar);

        JButton btnRemover = new JButton("Remover aluno");
        btnRemover.setBounds(20, 100, 150, 30);
        frame.add(btnRemover);

        JScrollPane scroll = new JScrollPane(listaAlunos);
        scroll.setBounds(190, 20, 280, 320);
        frame.add(scroll);

        btnCadastrar.addActionListener(e -> cadastrarAluno(frame));
        btnBuscar.addActionListener(e -> buscarAluno(frame));
        btnRemover.addActionListener(e -> removerAluno(frame));

        frame.setVisible(true);
    }

    static void cadastrarAluno(JFrame frame) {
        if (totalCadastrados >= alunos.length) {
            JOptionPane.showMessageDialog(frame, "Erro: limite de alunos atingido!");
            return;
        }

        String nome;
        while (true) {
            nome = JOptionPane.showInputDialog(frame, "Digite o nome do aluno:");
            if (nome == null) {
                return; // usuário cancelou
            }
            if (!nome.isBlank()) {
                break;
            }
            JOptionPane.showMessageDialog(frame, "Erro: o nome não pode estar vazio. Tente novamente.");
        }

        String idade = JOptionPane.showInputDialog(frame, "Digite a idade do aluno:");
        String curso = JOptionPane.showInputDialog(frame, "Digite o curso do aluno:");

        alunos[totalCadastrados] = nome;
        idades[totalCadastrados] = idade;
        cursos[totalCadastrados] = curso;
        totalCadastrados++;

        atualizarLista();
        JOptionPane.showMessageDialog(frame, "Aluno cadastrado com sucesso!");
    }

    static void buscarAluno(JFrame frame) {
        String busca = JOptionPane.showInputDialog(frame, "Digite o nome do aluno que deseja buscar:");
        if (busca == null) {
            return;
        }

        for (int i = 0; i < totalCadastrados; i++) {
            if (alunos[i].equalsIgnoreCase(busca)) {
                JOptionPane.showMessageDialog(frame,
                        "Nome: " + alunos[i] + "\nIdade: " + idades[i] + "\nCurso: " + cursos[i]);
                return;
            }
        }
        JOptionPane.showMessageDialog(frame, "Aluno não encontrado.");
    }

    static void removerAluno(JFrame frame) {
        String remover = JOptionPane.showInputDialog(frame, "Digite o nome do aluno que deseja remover:");
        if (remover == null) {
            return;
        }

        int indice = -1;
        for (int i = 0; i < totalCadastrados; i++) {
            if (alunos[i].equalsIgnoreCase(remover)) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            JOptionPane.showMessageDialog(frame, "Aluno não encontrado.");
            return;
        }

        for (int i = indice; i < totalCadastrados - 1; i++) {
            alunos[i] = alunos[i + 1];
            idades[i] = idades[i + 1];
            cursos[i] = cursos[i + 1];
        }
        totalCadastrados--;

        atualizarLista();
        JOptionPane.showMessageDialog(frame, "Aluno removido com sucesso!");
    }

    static void atualizarLista() {
        listModel.clear();
        for (int i = 0; i < totalCadastrados; i++) {
            listModel.addElement(alunos[i] + " | " + idades[i] + " anos | " + cursos[i]);
        }
    }
}