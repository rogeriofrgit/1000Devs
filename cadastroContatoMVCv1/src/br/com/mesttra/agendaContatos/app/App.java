package br.com.mesttra.agendaContatos.app;

import br.com.mesttra.agendaContatos.controller.ContatoController;
import br.com.mesttra.agendaContatos.view.ConsoleView;

public class App {

    public static void main(String[] args) {
        try {
            ConsoleView view = new ConsoleView();
            ContatoController controller = new ContatoController(view);

            controller.iniciar();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}