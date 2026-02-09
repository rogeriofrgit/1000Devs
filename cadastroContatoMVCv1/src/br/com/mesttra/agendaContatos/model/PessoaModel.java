package br.com.mesttra.agendaContatos.model;

import java.util.ArrayList;
import java.util.List;

public class PessoaModel {

    private int id;
    private String nome;
    private String email;
    private List<TelefoneModel> telefones = new ArrayList<>();

    public PessoaModel() {}

    public PessoaModel(String nome, String email) {
        setNome(nome);
        setEmail(email);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        validarString(nome, "Nome");
        
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        validarString(email, "Email");
        this.email = email;
    }

    public List<TelefoneModel> getTelefones() {
        // Problema existente: Classes externas podem burlar a lógica de negócio da classe pessoa, 
        // adicionando ou removendo telefones diretamente na lista, sem passar pelos métodos de adicionarTelefone ou removerTelefone, 
        // o que pode levar a inconsistências e erros no sistema.
        // Qualquer classe pode fazer "pessoa.getTelefones().clear();" 
        // ou ainda adicionar uma lista de telefones sem passar pela validação do método adicionarTelefones, 
        // o que pode resultar em telefones nulos ou fora do padrão sendo adicionados à pessoa.
        // Desta forma estamos dando acesso direto à estrutura de dados interna da classe pessoa, o que quebra o encapsulamento
        // o correto seria retornar uma cópia da lista de telefones, ou uma lista imutável, para garantir que as alterações sejam feitas apenas através dos métodos da classe pessoa,
        // garantindo assim a integridade dos dados e a consistência do sistema.
        // usando o comando "return new ArrayList<>(telefones);" ou "return Collections.unmodifiableList(telefones);" ou ainda "return List.copyOf(telefones);" 
        // para retornar uma cópia da lista de telefones, garantindo que as alterações sejam feitas apenas através dos métodos da classe pessoa,
        return telefones;
    }

    public void adicionarTelefone(TelefoneModel telefone) {
        if (telefone == null)
            throw new IllegalArgumentException("Telefone é obrigatório");

        this.telefones.add(telefone);
    }

    public boolean temTelefones() {
        return !telefones.isEmpty();
    }

    public int quantidadeTelefones() {
        return telefones.size();
    }

    // Um pouco de repetição é melhor que a abstração errada
    // este mesmo método de validação é usado na classe TelefoneModel, 
    // mas não tem problema, pois a lógica é simples e clara
    // se transformar em uma classe utilitária, pode acabar ficando mais difícil de entender e usar
    private void validarString(String valor, String nomeCampo) {
        if (valor == null || valor.isBlank())
            throw new IllegalArgumentException(nomeCampo + " é obrigatório");

        // para garantir que a exceção seja lançada para campos em branco, mesmo que não seja nulo, como "   "
        // explicar checked vs unchecked exceptions para o aluno, 
        // throw new Exception(nomeCampo + " é obrigatório");
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Nome: " + nome + ", Email: " + email + ", Telefones: " + telefones.toString();
    }
}
