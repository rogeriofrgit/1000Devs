package br.com.mesttra.agendaContatos.controller;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.mesttra.agendaContatos.view.ConsoleView;
import br.com.mesttra.agendaContatos.dao.PessoaDAO;
import br.com.mesttra.agendaContatos.dao.TelefoneDAO;
import br.com.mesttra.agendaContatos.db.Conexao;
import br.com.mesttra.agendaContatos.model.PessoaModel;
import br.com.mesttra.agendaContatos.model.TelefoneModel;

public class ContatoController {
    private ConsoleView view;
    private PessoaDAO pessoaDAO;
    private TelefoneDAO telefoneDAO;
    
    private Connection conn;

    public ContatoController(ConsoleView view) throws SQLException {
        this.view = view;
        this.pessoaDAO = new PessoaDAO();
        this.telefoneDAO = new TelefoneDAO();

        // quando se utiliza controle de transação é necessário manter 
        // a conexão aberta durante toda a operação, 
        // por isso não se pode usar try-with-resources
        this.conn = Conexao.getConnection();
    }
   
    public void iniciar()  {
        int opcao;

        do {
            opcao = view.menu();
            switch (opcao) {
                case 1 -> incluirContato();
                case 2 -> listarContatos();
                case 3 -> buscarContatoPorId();
                case 4 -> excluirContato();
                case 5 -> alterarContato();
                case 6 -> view.exibirMensagemConfirmacao("Saindo do sistema ....");
                default -> view.exibirMensagemConfirmacao("Opção inválida!");
            }
        } while (opcao != 6);
    }

    private PessoaModel buscarContatoPorId() {
        view.limparTela();
        int id = view.lerInt("Digite o ID do contato: ");

        try {
            PessoaModel pessoa = buscarContaoPorId(id);

            if (pessoa == null) {
                view.exibirMensagemConfirmacao("Contato não encontrado");
                return null;
            }

            view.exibirContato(pessoa);
            view.exibirMensagemConfirmacao("Contato encontrado!");

            return pessoa;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private PessoaModel buscarContaoPorId(int id) {
        try {
            PessoaModel pessoa = pessoaDAO.buscarPorId(conn, id);

            return pessoa;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } 
    }

    private void incluirContato()  {
        view.limparTela();
        String nome = view.lerString("Digite o nome: ");
        String email = view.lerString("Digite o email: ");

        PessoaModel pessoa = new PessoaModel(nome, email);

        List<TelefoneModel> telefones = new ArrayList<>();

        while (true) {
            String resposta =  view.lerString("Adicionar telefone [s/n]? ");

            if (!resposta.toLowerCase().equals("s"))
                break;

            String ddd = view.lerString("Digite o DDD: ");
            String numero = view.lerString("Digite o telefone: ");

            telefones.add(new TelefoneModel(ddd, numero));

        }
        
        pessoa.getTelefones().addAll(telefones); //ajustar para usar o método adicionarTelefone, garantindo a validação do telefone

        try {
            // inicia a transacao
            conn.setAutoCommit(false);
            
            int pessoaId = pessoaDAO.salvar(conn, pessoa);

            for (TelefoneModel telefone : pessoa.getTelefones()) {
                telefone.setPessoaId(pessoaId);
                telefoneDAO.salvar(conn, telefone);
            }

            // confirma as operacoes com commit
            conn.commit(); 
            // retorna o controle do commit para o banco de dados
            conn.setAutoCommit(true);

            view.exibirMensagemConfirmacao("Cadastro realizado com sucesso!");
        } catch (Exception e) {
            // rollback exige que seja tratado dentro de um bloco try-catch
            try { 
                conn.rollback();
            } catch (Exception e1) {
                e1.printStackTrace();
            } 

            e.printStackTrace();
        }
    }

    private void listarContatos()  {
        view.limparTela();

        List<PessoaModel> lista;

        try {
            lista = pessoaDAO.listar(conn);
            view.exibirContatos(lista);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void excluirContato() {
        view.limparTela();

        int id = view.lerInt("Digite o ID do contato: ");

        PessoaModel pessoa = buscarContaoPorId(id);
        
        if (pessoa == null) {
            view.exibirMensagemConfirmacao("Contato não encontrado");
            return;
        }
        
        view.exibirContato(pessoa);

        String confirmacao = view.lerString("\nTem certeza que deseja excluir o contato [s/n]? ");

        if (!confirmacao.toLowerCase().equals("s")) {
            view.exibirMensagemConfirmacao("Exclusão cancelada.");
            return;
        }

        try {
            pessoaDAO.excluir(conn, pessoa.getId());
        } catch (Exception e) {
            e.printStackTrace();
        }

        view.exibirMensagemConfirmacao("Contato excluído com sucesso!");
    }

    private void alterarContato()  {
        view.limparTela();

        int id = view.lerInt("Digite o ID do contato: ");

        PessoaModel pessoa;

        try {
            pessoa = pessoaDAO.buscarPorId(conn,id);

            if (pessoa == null) {
                view.exibirMensagemConfirmacao("Contato não encontrado");
                return;
            }

            view.exibirMensagem("Digite a nova informação ou pressione ENTER para manter a atual.\n");

            String novoNome = view.lerString("Digite o novo nome (" + pessoa.getNome() + "): ");
            String novoEmail = view.lerString("Digite o novo email (" + pessoa.getEmail() + "): ");

            if (novoNome.isBlank())
                novoNome = pessoa.getNome();
            
            pessoa.setNome(novoNome);
            
            if (novoEmail.isBlank())
                novoEmail = pessoa.getEmail();

            pessoa.setEmail(novoEmail);

            pessoaDAO.atualizar(conn, pessoa);

            view.exibirMensagemConfirmacao("Contato atualizado com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
