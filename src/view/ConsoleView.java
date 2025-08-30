package view;

import controller.DisciplinaController;
import controller.EstudanteController;
import controller.ProfessorController;
import model.Estudante;

import java.util.Scanner;

public class ConsoleView {

    private ProfessorController professorController;
    private EstudanteController estudanteController;
    private DisciplinaController disciplinaController;
    private Scanner scanner;

    public ConsoleView(ProfessorController pc,EstudanteController ec,DisciplinaController dc) {
        this.professorController = pc;
        this.estudanteController = ec;
        this.disciplinaController = dc;
        this.scanner = new Scanner(System.in);
    }

    public void menuPrincipal() {
        System.out.println(
                "Menu Principal: \n" +
                "1 - Menu Professor\n"+
                "2 - Menu Estudante\n"+
                "3 - Menu Disciplina\n" +
                "0 - Sair\n");
    }

    public void menuProfessor() {
        boolean voltar = false;
        while(!voltar){
            System.out.println(
                    "Menu Professor: \n" +
                    "1 - Cadastrar professor \n" +
                    "2 - Listar professores\n" +
                    "0 - Voltar\n"
            );
            System.out.println("Opção: ");
            int opcao = this.scanner.nextInt();
            switch(opcao){
                case 1:
                    this.criarProfessor();
                    break;
                case 2:
                    this.listarProfessores();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("Opção incorreta!\n");
                    break;
            }

        }


    }

    public void criarProfessor() {
        System.out.println("-- Cadastrar Professor --");
        System.out.println("ID do professor: ");
        int id = this.scanner.nextInt();
        this.scanner.nextLine();//limpar o buffer(\n)
        System.out.println("Nome: ");
        String nome = this.scanner.nextLine();
        if(this.professorController.criarProfessor(id, nome)) {
            System.out.println("Professor Cadastrado com sucesso!\n");
        } else {
            System.out.println("Erro ao cadastrar professor!\nTente novamente.\n");
        }


    }

    public void listarProfessores() {
        this.professorController.listarProfessores();

    }

    public void menuEstudante() {
        boolean voltar = false;
        while(!voltar){
            System.out.println(
                    "Menu Estudante: \n" +
                    "1 - Cadastrar Estudante \n" +
                    "2 - Listar estudantes\n" +
                    "0 - Voltar\n"
            );
            System.out.println("Opção: ");
            int opcao = this.scanner.nextInt();
            switch(opcao){
                case 1:
                    this.criarEstudante();
                    break;
                case 2:
                    this.listarEstudantes();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("Opção incorreta!\n");
                    break;
            }

        }

    }

    public void criarEstudante() {
        System.out.println("-- Cadastrar Estudante --");
        System.out.println("ID do estudante: ");
        int id = this.scanner.nextInt();
        this.scanner.nextLine();//limpar buffer(\n)
        System.out.println("Nome: ");
        String nome = this.scanner.nextLine();
        if(this.estudanteController.criarEstudante(id, nome)) {
            System.out.println("Estudante Cadastrado com sucesso!\n");
        } else {
            System.out.println("Erro ao cadastrar estudante!\n");
        }
    }

    public void listarEstudantes() {
        this.estudanteController.listarEstudantes();
    }

    public void menuDisciplina() {
        boolean voltar = false;
        while(!voltar){
            System.out.println(
                    "Menu Disciplina: \n" +
                    "1 - Cadastrar Disciplina \n" +
                    "2 - Listar Disciplinas\n" +
                    "3 - Matricular Estudante\n" +
                    "4 - Cancelar Matrícula\n" +
                    "5 - Listar estudantes matriculados em uma disciplina\n" +
                    "0 - Voltar\n"
            );
            System.out.println("Opção: ");
            int opcao = this.scanner.nextInt();
            switch(opcao){
                case 1:
                    this.criarDisciplina();
                    break;
                case 2:
                    this.listarDisciplinas();
                    break;
                case 3:
                    this.matricularEstudante();
                    break;
                case 4:
                    this.cancelarMatricula();
                    break;
                case 5:
                    this.listarEstudantesDisciplina();
                    break;
                case 6:
                    this.vincularProfessorADisciplina();
                    break;
                case 0:
                    voltar = true;
                    break;
                default:
                    System.out.println("Opção incorreta!\n");
                    break;
            }

        }

    }

    public void criarDisciplina() {
        System.out.println("-- Cadastrar Disciplina --");
        System.out.println("ID da disciplina: ");
        int id = this.scanner.nextInt();
        this.scanner.nextLine();//limpar buffer(\n)
        System.out.println("Nome: ");
        String nome = this.scanner.nextLine();
        if(this.disciplinaController.criarDisciplina(id, nome)) {
            System.out.println("Disciplina Cadastrada com sucesso!\n");
        } else {
            System.out.println("Erro ao cadastrar disciplina!\n");
        }
    }

    public void listarDisciplinas() {
        this.disciplinaController.listarDisciplinas();
    }

    public void matricularEstudante() {
        System.out.println("-- Matricular Estudante --");
        System.out.println("ID do estudante: "); // aqui a gente poderiar exibir a lista de estudantes
        int codigoAluno = this.scanner.nextInt();
        this.scanner.nextLine(); //limpar buffer(\n)
        Estudante estudante = this.estudanteController.buscarEstudante(codigoAluno);
        if(estudante != null) {
            System.out.println("Id da disciplina: ");
            int codigoDisciplina = this.scanner.nextInt();
            this.scanner.nextLine();//limpar buffer(\n)
            if(this.disciplinaController.matricularEstudante(codigoDisciplina,estudante)) {
                System.out.println("Estudante Matriculado com sucesso!\n");
            } else {
                System.out.println("Erro ao matricular estudante!\n");
            }
        } else  {
            System.out.println("Erro ao matricular estudante!\n");
        }

    }

    public void cancelarMatricula() {

    }

    public void listarEstudantesDisciplina() {
        System.out.println("-- Listar Estudantes Disciplina --");
        System.out.println("ID do estudante: ");
        int id = this.scanner.nextInt();
        this.scanner.nextLine();//limpar buffer(\n)
        this.disciplinaController.listarEstudantesMatriculados(id);

    }

    public void vincularProfessorADisciplina() {

    }




    public void iniciarAplicacao() {
        while (true) {
            menuPrincipal();
            System.out.println("Opção: ");
            int opcao = this.scanner.nextInt();
            switch (opcao) {
                case 1:
                    menuProfessor();
                    break;
                case 2:
                    menuEstudante();
                    break;
                case 3:
                    menuDisciplina();
                    break;
                case 0:
                    System.out.println("Obrigado por utilizar o Matriculator 2.0");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opção inválida! Escolha outra opção\n");
                    break;
            }
        }

    }


}
