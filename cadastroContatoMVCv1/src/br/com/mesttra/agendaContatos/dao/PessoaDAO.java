package br.com.mesttra.agendaContatos.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.com.mesttra.agendaContatos.model.PessoaModel;
import br.com.mesttra.agendaContatos.model.TelefoneModel;

public class PessoaDAO {

    private TelefoneDAO telefoneDAO = new TelefoneDAO();

    public int salvar(Connection conn, PessoaModel pessoa) throws Exception {
        String sql = "INSERT INTO pessoa(nome,email) VALUES(?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, pessoa.getNome());
            ps.setString(2, pessoa.getEmail());

            ps.executeUpdate(); // salva objeto pessoa na tabela pessoa

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next())
                return rs.getInt(1);
        }
            
        return 0;
    }

    public List<PessoaModel> listar(Connection conn) throws Exception {
        List<PessoaModel> listaPessoas = new ArrayList<>();

        String sql = "SELECT * FROM pessoa";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PessoaModel pessoa = new PessoaModel();

                pessoa.setId(rs.getInt("id"));
                pessoa.setNome(rs.getString("nome"));
                pessoa.setEmail(rs.getString("email"));

                List<TelefoneModel> tels = telefoneDAO.listarPorPessoa(conn, pessoa.getId());

                pessoa.getTelefones().addAll(tels);

                listaPessoas.add(pessoa);
            }
        }

        return listaPessoas;
    }

    public void atualizar(Connection conn, PessoaModel pessoa) throws Exception {
        String sql = "UPDATE pessoa SET nome=?, email=? WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pessoa.getNome());
            ps.setString(2, pessoa.getEmail());
            ps.setInt(3, pessoa.getId());

            ps.executeUpdate();
        }
    }

    public void excluir(Connection conn, int id) throws Exception {
        String sql = "DELETE FROM pessoa WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public PessoaModel buscarPorId(Connection conn,int id) throws Exception {
        String sql = "SELECT * FROM pessoa WHERE id=?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                PessoaModel pessoa = new PessoaModel();

                pessoa.setId(id);
                pessoa.setNome(rs.getString("nome"));
                pessoa.setEmail(rs.getString("email"));

                pessoa.getTelefones().addAll(telefoneDAO.listarPorPessoa(conn, id));

                return pessoa;
            }
        }

        return null;
    }
}
