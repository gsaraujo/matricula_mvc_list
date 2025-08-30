import controller.DisciplinaController;
import controller.EstudanteController;
import controller.ProfessorController;
import view.ConsoleView;

public class Main {
    public static void main(String[] args) {

        ProfessorController professorController = new ProfessorController();
        EstudanteController estudanteController = new EstudanteController();
        DisciplinaController disciplinaController = new DisciplinaController();

        ConsoleView console = new ConsoleView(professorController,estudanteController,disciplinaController);

        console.iniciarAplicacao();


    }
}