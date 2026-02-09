package br.com.mesttra.agendaContatos.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import br.com.mesttra.agendaContatos.model.TelefoneModel;

public class TelefoneDAO {

    public void salvar(Connection conn, TelefoneModel telefone) throws Exception {
        String sql = "INSERT INTO telefone(ddd,numero,id_pessoa) VALUES(?,?,?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, telefone.getDdd());
            pstmt.setString(2, telefone.getNumero());
            pstmt.setInt(3, telefone.getPessoaId());

            pstmt.executeUpdate();
        } 
    }

    public List<TelefoneModel> listarPorPessoa(Connection conn, int pessoaId) throws Exception {
        List<TelefoneModel> listaPessoa = new ArrayList<>();

        String sql = "SELECT * FROM telefone WHERE id_pessoa = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, pessoaId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                TelefoneModel telefone = new TelefoneModel(
                    rs.getString("ddd"),
                    rs.getString("numero")
                );

                telefone.setId(rs.getInt("id"));
                telefone.setPessoaId(pessoaId);
                listaPessoa.add(telefone);
            }
        }

        return listaPessoa;
    }

    public void excluir(Connection conn, int id) throws Exception {
        String sql = "DELETE FROM telefone WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erro ao excluir telefones: " + e.getMessage());
  	    }
    }
}
