package com.dac.chargemanager.infra;

import com.dac.chargemanager.business.model.Cliente;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ClienteRepository {

    private static final String INSERT_SQL = "INSERT INTO clientes (nome, email, cpf) VALUES (?, ?, ?) RETURNING id";

    private static final String SELECT_ALL_SQL = "SELECT id, nome, email, cpf FROM clientes ORDER BY id";

    private final DataSource dataSource;

    public Cliente salvar(Cliente cliente) {
        Connection conn = null;
        try {
            conn = dataSource.getConnection();
            conn.setAutoCommit(false);

            Long idGerado;
            try (PreparedStatement stmt = conn.prepareStatement(INSERT_SQL)) {
                stmt.setString(1, cliente.getNome());
                stmt.setString(2, cliente.getEmail());
                stmt.setString(3, cliente.getCpf());

                try (ResultSet rs = stmt.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Falha ao obter ID gerado para o cliente");
                    }
                    idGerado = rs.getLong("id");
                }
            }

            conn.commit();
            return new Cliente(idGerado, cliente.getNome(), cliente.getEmail(), cliente.getCpf());
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackEx) {
                    e.addSuppressed(rollbackEx);
                }
            }
            throw new IllegalStateException("Erro ao persistir cliente no banco de dados", e);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
                try {
                    conn.close();
                } catch (SQLException ignored) {
                }
            }
        }
    }

    public List<Cliente> listarTodos() {
        List<Cliente> clientes = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                clientes.add(new Cliente(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("cpf")
                ));
            }
            return clientes;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar clientes do banco de dados", e);
        }
    }
}
