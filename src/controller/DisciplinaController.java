package controller;

import model.Disciplina;
import model.Estudante;
import model.Professor;

import java.util.ArrayList;
import java.util.List;

public class DisciplinaController {

    private List<Disciplina> disciplinas;

    public DisciplinaController() {
        this.disciplinas = new ArrayList<>();
    }

    public List<Disciplina> listaDeDisciplinas() {
        return this.disciplinas;
    }

    public void listarDisciplinas() {
        System.out.println("\nLista de disciplinas: \n");
        for (Disciplina disciplina : this.disciplinas) {
            System.out.println(disciplina);
        }

    }

    public boolean criarDisciplina(int id, String nome) {
        Disciplina disciplina = new Disciplina(id, nome);
        disciplina.setId(id);
        disciplina.setNome(nome);
        return this.disciplinas.add(disciplina);//Isso seria uma operação que salvaria a informação no banco.

    }

    public Disciplina buscarDisciplina(int id) {
        for (Disciplina disciplina : this.disciplinas) {
            if (disciplina.getId() == id) {
                return disciplina;
            }
        }
        return null;
    }

    public boolean matricularEstudante(int codigoDisciplina, Estudante estudante) {
        Disciplina disciMatricula = this.buscarDisciplina(codigoDisciplina);
        if(disciMatricula != null) {
            return disciMatricula.matriculaEstudante(estudante);

        }
        return false;
    }

    public boolean cancelarMatricula(int codigoDisciplina, Estudante estudante) {
        return false;
    }

    public void listarEstudantesMatriculados(int codigoDisciplina) {
        for(Disciplina disciMatricula : this.disciplinas) {
            if(disciMatricula.getId() == codigoDisciplina) {
                disciMatricula.listarEstudantesMatriculados();
            }
        }

    }

    public void atribuirProfessor(int codigoDisciplina, Professor estudante) {

    }
}
