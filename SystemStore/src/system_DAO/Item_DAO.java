package system_DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import system_connection.Connection_banco;
import system_model.Item;
import system_model.Produto; 
import system_model.Servico;

public class Item_DAO {

    // 1. CADASTRAR
    public void cadastrar(Item item) {
        String sql = "INSERT INTO itens (nome, preco, tipo, detalhe_extra) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = Connection_banco.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, item.getNome());
            stmt.setDouble(2, item.getPreco());

            if (item instanceof Produto) {
                stmt.setString(3, "PRODUTO");
                stmt.setString(4, ((Produto) item).getMarca()); 
            } else if (item instanceof Servico) {
                stmt.setString(3, "SERVICO");
                stmt.setString(4, ((Servico) item).getTipoServico());
            }

            stmt.execute();
            System.out.println("Cadastrado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // 2. LISTAR
    public List<Item> listarTodos() {
        List<Item> lista = new ArrayList<>();
        String sql = "SELECT * FROM itens";

        try (Connection conn = Connection_banco.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String tipo = rs.getString("tipo");
                Item item = null;

                if ("PRODUTO".equals(tipo)) {
                    item = new Produto();
                    ((Produto) item).setMarca(rs.getString("detalhe_extra"));
                } else {
                    item = new Servico();
                    ((Servico) item).setTipoServico(rs.getString("detalhe_extra"));
                }

                item.setId(rs.getInt("id"));
                item.setNome(rs.getString("nome"));
                item.setPreco(rs.getDouble("preco"));

                lista.add(item); 
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // 3. ALTERAR
    public void atualizar(Item item) {
        String sql = "UPDATE itens SET nome=?, preco=? WHERE id=?";
        
        try (Connection conn = Connection_banco.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, item.getNome());
            stmt.setDouble(2, item.getPreco());
            stmt.setInt(3, item.getId());
            
            stmt.execute();
            System.out.println("Atualizado com sucesso!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. DELETAR
    public void deletar(int id) {
        String sql = "DELETE FROM itens WHERE id=?";
        try (Connection conn = Connection_banco.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.execute();
            System.out.println("Deletado com sucesso!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}