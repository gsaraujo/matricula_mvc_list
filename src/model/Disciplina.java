package model;

import java.util.ArrayList;
import java.util.List;

public class Disciplina {
    private int id;
    private String nome;
    private Professor professor;
    private List<Estudante> estudantesMatriculados;

    public Disciplina() {}

    public Disciplina(int id, String nome) {
        this.id = id;
        this.nome = nome;
        estudantesMatriculados = new ArrayList<>();
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Professor getProfessor() {
        return this.professor;
    }
    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public boolean matriculaEstudante(Estudante estudante) {
        for (Estudante est : this.estudantesMatriculados) {
            if (est.getId() == estudante.getId()) {
                return false;
            }
        }
        return this.estudantesMatriculados.add(estudante);
    }

    public boolean removeMatriculaEstudante(Estudante estudante) {
        return this.estudantesMatriculados.remove(estudante);
    }

    public List<Estudante> getEstudantesMatriculados() {
        return this.estudantesMatriculados;
    }

    public void listarEstudantesMatriculados() {
        for (Estudante est : this.estudantesMatriculados) {
            System.out.println(est);
        }
    }

    public String toString() {
        return "Disciplina " + this.id + "\n{id=" + this.id + ", nome=" + this.nome + '}';
    }
}
