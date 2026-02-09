package br.com.mesttra.agendaContatos.view;

import java.util.List;
import java.util.Scanner;

import br.com.mesttra.agendaContatos.model.PessoaModel;
import br.com.mesttra.agendaContatos.model.TelefoneModel;

public class ConsoleView {
    private static Scanner teclado = new Scanner(System.in);

    public void exibirMensagem(String mensagem){
        System.out.println(mensagem);
    }

    public void exibirMensagemConfirmacao(String mensagem){
        System.out.println("\n" + mensagem);
        pausa();
    }

    public void limparTela() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                // Comando para limpar o console no Windows
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // Comando para limpar o console em sistemas Unix/Linux/Mac
                new ProcessBuilder("clear").inheritIO().start().waitFor();

            }
        } catch (Exception e) {
            System.out.println("Erro ao tentar limpar a tela: " + e.getMessage());
        }
    }

    public int lerInt(String mensagem){
        int valorInt;

        System.out.print(mensagem);
        valorInt = teclado.nextInt();

        teclado.nextLine(); //limpar buffer

        return valorInt;
    }

    public String lerString(String mensagem){
        String str;

        System.out.print(mensagem);
        str = teclado.nextLine();
        
        return str;
    }

    public int menu() {
        limparTela();
        System.out.println("============= MENU =============\n");
        System.out.println("1 - Incluir");
        System.out.println("2 - Listar");
        System.out.println("3 - Buscar por ID");
        System.out.println("4 - Excluir");
        System.out.println("5 - Alterar");
        System.out.println("6 - Sair");

        System.out.print("\nDigite a opção: ");
    
        int opcao = teclado.nextInt();
        teclado.nextLine(); // consumir a quebra de linha

        return opcao;
    }

    public void exibirContato(PessoaModel pessoa) {
        System.out.println("\nID: " + pessoa.getId());
        System.out.println("Nome: " + pessoa.getNome());
        System.out.println("Email: " + pessoa.getEmail());

        if (pessoa.temTelefones()) {
            System.out.println("\nTelefones:");
            for (TelefoneModel telefone : pessoa.getTelefones()) {
                System.out.println("- " + telefone);
            }
        } else {
            System.out.println("Nenhum telefone cadastrado.");
        }
    }

    public void exibirContatos(List<PessoaModel> pessoas) {
        // escreva um codigo para imprimir os dados da pessoa e seus telefones em um formato de tabela alinhada
        System.out.printf("%-5s %-20s %-30s %-20s%n", "ID", "Nome", "Email", "Telefones");

        // imprimir uma linha de separação com 160 caracteres de traço
        System.out.println("-".repeat(160));

        for (PessoaModel pessoa : pessoas) {
            System.out.printf("%-5d %-20s %-30s ", pessoa.getId(), pessoa.getNome(), pessoa.getEmail());
            for (TelefoneModel telefone : pessoa.getTelefones()) {
                System.out.printf("%-30s ", telefone.toString());
            }

            System.out.println(); // quebra de linha separar os contatos
        }

        pausa();
        limparTela();
    }

    private void pausa() {
        System.out.println("\nPressione Enter para continuar...");
        teclado.nextLine();
    }
}
