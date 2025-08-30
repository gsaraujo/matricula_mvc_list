package controller;

import model.Estudante;

import java.util.ArrayList;
import java.util.List;

public class EstudanteController {

    private List<Estudante> estudantes;

    public EstudanteController() {
        this.estudantes = new ArrayList<>();
    }

    public List<Estudante> listaDeEstudantes() {
        return this.estudantes;
    }

    public void listarEstudantes() {
        System.out.println("\nLista de Estudantes: \n");
        for (Estudante estudante : this.estudantes) {
            System.out.println(estudante);
        }

    }

    public boolean criarEstudante(int id, String nome) {
        Estudante estudante = new Estudante();
        estudante.setId(id);
        estudante.setNome(nome);
        return this.estudantes.add(estudante);//Isso seria uma operação que salvaria a informação no banco e será um método do model

    }

    public Estudante buscarEstudante(int id) {
        for (Estudante estudante : this.estudantes) {
            if (estudante.getId() == id) {
                return estudante;
            }
        }
        return null;
    }
}
