package br.com.mesttra.agendaContatos.model;

public class TelefoneModel {

    private int id;
    private String ddd;
    
    private String numero;
    private int pessoaId;
    
    public TelefoneModel(){}

    public TelefoneModel(String ddd, String numero) {
        setDdd(ddd);
        setNumero(numero);
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        validarString(ddd,"DDD");

        this.ddd = ddd;
    }
    
    public String getNumero() {
        return numero;
    }
    
    public void setNumero(String numero) {
        validarString(numero, "Número do Telefone");

        // verifica se o numero tem apenas dígitos ou espaço ou traço, 
        // para permitir formatos como "12345-6789" ou "123 456 7890" 
        // sem usar regex implementado de forma mais simples para um 
        // programador iniciante entender
        for (char c : numero.toCharArray()) {
            if (!Character.isDigit(c) && c != '-' && c != ' ') {
                throw new IllegalArgumentException("Número do telefone deve conter apenas dígitos, espaços ou traços");
            }
        }

        this.numero = numero;
    }

    public int getPessoaId() {
        return pessoaId;
    }

    public void setPessoaId(int pessoaId) {
        this.pessoaId = pessoaId;
    }

    // Um pouco de repetição é melhor que a abstração errada
    // este mesmo método de validação é usado na classe TelefoneModel, 
    // mas não tem problema, pois a lógica é simples e clara
    // se transformar em uma classe utilitária, pode acabar ficando mais difícil de entender e usar
    private void validarString(String valor, String nomeCampo) {
        if (valor == null || valor.isBlank())
            throw new IllegalArgumentException(nomeCampo + " é obrigatório");
    }

    @Override
    public String toString() {
        return "ID: " + id + " (" + ddd + ") " + numero;
    }
}
