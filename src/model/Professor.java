package model;

public class Professor {
    private int id;
    private String nome;

    public Professor() {}

    public Professor(int id, String nome) {
        this.id = id;
        this.nome = nome;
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

    public String toString() {
        return "Professor " + this.id + "\n{id=" + this.id + ", nome=" + this.nome + "}\n";
    }
}
