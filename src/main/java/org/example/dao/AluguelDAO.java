package org.example.dao;

import org.example.model.Aluguel;
import org.example.model.AluguelDevolucao;
import org.example.model.Filme;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AluguelDAO {

    public void cadastrarAluguel(Aluguel aluguel) {
        String sql = "INSERT INTO aluguel (cliente_id, filme_id, dataAluguel) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, aluguel.getClienteId());
            stmt.setInt(2, aluguel.getFilmeId());
            stmt.setDate(3, Date.valueOf(aluguel.getDataAluguel()));
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<AluguelDevolucao> listarAlugueisDevolucoes() {
        String sql = "SELECT a.id \n" +
                " ,f.titulo as tituloFilme \n" +
                " ,c.nome as nomeCliente\n" +
                " ,a.dataAluguel\n" +
                "FROM aluguel a\n" +
                "LEFT JOIN filme f\n" +
                "ON a.filme_id = f.id\n" +
                "LEFT JOIN cliente c\n" +
                "ON a.cliente_id = c.id\n" +
                "WHERE dataDevolucao IS NULL;";

        List<AluguelDevolucao> devolucoes = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String tituloFilme = rs.getString("tituloFilme");
                String nomeCliente = rs.getString("nomeCliente");
                LocalDate dataAluguel = rs.getDate("dataAluguel").toLocalDate();

                AluguelDevolucao devolucao = new AluguelDevolucao(id, dataAluguel, tituloFilme, nomeCliente);
                devolucoes.add(devolucao);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return devolucoes;
    }

    public void devolverFilme(int idAluguel) {
    }

    public List<Aluguel> listarAlugueis() {
        String sql = "SELECT id, cliente_id, filme_id, dataAluguel, dataDevolucao FROM aluguel";
        List<Aluguel> alugueis = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                int clienteId = rs.getInt("cliente_id");
                int filmeId = rs.getInt("filme_id");
                LocalDate dataAluguel = rs.getDate("dataAluguel").toLocalDate();

                LocalDate dataDevolucao = rs.getDate("dataDevolucao") != null ? rs.getDate("dataDevolucao").toLocalDate() : null;

                Aluguel aluguel = new Aluguel(id, clienteId, filmeId, dataAluguel, dataDevolucao);
                alugueis.add(aluguel);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return alugueis;
    }

    public List<Aluguel> alugueisNaoDevolvidos() {
        String sql = "SELECT id, cliente_id, filme_id, dataDevolucao FROM aluguel";
        List<Aluguel> alugueis = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                int clienteId = rs.getInt("cliente_id");
                int filmeId = rs.getInt("filme_id");
                LocalDate dataDevolucao = rs.getDate("dataDevolucao") != null ? rs.getDate("dataDevolucao").toLocalDate() : null;

                Aluguel aluguel = new Aluguel(id, clienteId, filmeId, dataDevolucao);
                alugueis.add(aluguel);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return alugueis;
    }

    public List<Aluguel> filmesPorCliente() {
        String sql = "SELECT filme_id, cliente_id, "
    }
}