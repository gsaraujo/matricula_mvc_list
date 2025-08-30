package controller;

import model.Professor;

import java.util.ArrayList;
import java.util.List;

public class ProfessorController {

    private List<Professor> professores;

    private Professor professor;

    public ProfessorController() {
        this.professores = new ArrayList<>();
    }

    public List<Professor> listaDeProfessores() {
        return this.professores;
    }

    public void listarProfessores() {
        System.out.println("\nLista de Professores: \n");
        for (Professor professor : this.professores) {
            System.out.println(professor);
        }
    }

    public boolean criarProfessor(int id, String nome) {
        Professor professor = new Professor();
        professor.setId(id);
        professor.setNome(nome);
        return this.professores.add(professor);//Isso seria uma operação que salvaria a informação no banco.

    }

    public Professor buscarProfessor(int id) {
        for (Professor professor : this.professores) {
            if (professor.getId() == id) {
                return professor;
            }
        }
        return null;
    }
}
