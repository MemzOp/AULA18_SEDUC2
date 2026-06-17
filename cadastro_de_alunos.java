import javax.swing.*;

import static java.lang.IO.*;
import java.util.ArrayList;

void main() {


    String[] alunos = new String[10];
    String[] idades = new String[10];
    String[] cursos = new String[10];
    int totalCadastrados = 0;

    boolean executando = true;

    while (executando) {
        println("\n===== SISTEMA DE CADASTRO DE ALUNOS =====\n");
        println("1 - Cadastrar aluno");
        println("2 - Listar alunos");
        println("3 - Buscar aluno pelo nome");
        println("4 - Remover aluno");
        println("5 - Sair");
        println("\nEscolha uma opção:");

        int escolha = Integer.parseInt(readln());

        switch (escolha) {
            case 1 -> {
                if (totalCadastrados >= alunos.length) {
                    println("Erro: limite de alunos atingido!");
                } else {
                    String nome;
                    while (true) {
                        nome = readln("Digite o nome do aluno: ");
                        if (!nome.isBlank()) {
                            break;
                        }
                        println("Erro: o nome não pode estar vazio. Tente novamente.");
                    }
                    alunos[totalCadastrados] = nome;
                    idades[totalCadastrados] = readln("Digite a idade do aluno: ");
                    cursos[totalCadastrados] = readln("Digite o curso do aluno: ");
                    totalCadastrados++;
                    println("Aluno cadastrado com sucesso!");
                }
            }
            case 2 -> {
                println("\n===== ALUNOS CADASTRADOS =====\n");
                if (totalCadastrados == 0) {
                    println("Nenhum aluno cadastrado.");
                } else {
                    for (int i = 0; i < totalCadastrados; i++) {
                        println("Nome: " + alunos[i]);
                        println("Idade: " + idades[i]);
                        println("Curso: " + cursos[i]);
                        println("---------------");
                    }
                }
            }
            case 3 -> {
                String busca = readln("Digite o nome do aluno que deseja buscar: ");
                boolean encontrou = false;
                for (int i = 0; i < totalCadastrados; i++) {
                    if (alunos[i].equalsIgnoreCase(busca)) {
                        println("Nome: " + alunos[i]);
                        println("Idade: " + idades[i]);
                        println("Curso: " + cursos[i]);
                        encontrou = true;
                        break;
                    }
                }
                if (!encontrou) {
                    println("Aluno não encontrado.");
                }
            }
            case 4 -> {
                String remover = readln("Digite o nome do aluno que deseja remover: ");
                int indice = -1;
                for (int i = 0; i < totalCadastrados; i++) {
                    if (alunos[i].equalsIgnoreCase(remover)) {
                        indice = i;
                        break;
                    }
                }
                if (indice == -1) {
                    println("Aluno não encontrado.");
                } else {
                    for (int i = indice; i < totalCadastrados - 1; i++) {
                        alunos[i] = alunos[i + 1];
                        idades[i] = idades[i + 1];
                        cursos[i] = cursos[i + 1];
                    }
                    totalCadastrados--;
                    println("Aluno removido com sucesso!");
                }
            }
            case 5 -> {
                println("Saindo...");
                executando = false;
            }
            default -> println("Opção Inválida!");
        }
    }
}
























