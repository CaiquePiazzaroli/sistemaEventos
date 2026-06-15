import javax.sound.midi.MidiEvent;
import java.sql.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class BancoDados {

    private Connection conexao = null;

    public BancoDados(String url, String usuario, String senha, boolean autoCommit) {
        try {
            this.conexao = DriverManager.getConnection(url, usuario, senha);
            conexao.setAutoCommit(autoCommit);
            System.out.println("Banco de dados conectado com sucesso!");
        }catch (SQLException e) {
            System.out.println("Não foi possível estabelecer uma conexao com o banco de dados");
        }
    }

    public Connection getConexao() {
        return conexao;
    }

    public void fecharConexao() {
        try {
            this.conexao.close();
            System.out.println("Conexao com o db fechada com sucesso!");
        } catch (SQLException e) {
            System.err.println(e);
        }
    }

    // CRUD DE EVENTOS
    public Optional<Evento> salvarEvento(Evento evento) {

        String sql = """
                INSERT INTO eventos (assunto, dataEvento) VALUES (?,?);
                """;

        try(PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, evento.getAssunto());
            ps.setString(2, evento.getDataEvento().toString());
            ps.executeUpdate();
            conexao.commit();
            return Optional.of(evento);
        } catch (SQLException e) {
            System.err.println("Não foi possível salvar o evento na base de dados");
            try {
                conexao.rollback();
                return Optional.empty();
            } catch (SQLException ex) {
                System.err.println("Não foi possível realizar o rollback na base de dados;");
                return Optional.empty();
            }
        }
    }

    public Optional<Evento> atualizarEvento(Evento evento, Integer id) {

        String sql = """
                UPDATE eventos SET assunto = ?, dataEvento = ? WHERE id = ?;
                """;

        try{
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, evento.getAssunto());
            ps.setString(2, evento.getDataEvento().toString());
            ps.setString(3, id.toString());
            ps.executeUpdate();
            ps.close();
            conexao.commit();
            return Optional.of(evento);
        } catch (SQLException e) {
            System.err.println("Não foi possível atualizar o evento na base de dados");
            try {
                conexao.rollback();
                return Optional.empty();
            } catch (SQLException ex) {
                System.err.println("Não foi possível realizar o rollback na base de dados;");
                return Optional.empty();
            }
        }
    }

    public boolean deletarEvento( Integer id) {
        String sql = """
                DELETE FROM eventos WHERE eventos.id = ?;
                """;
        try{
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, id.toString());
            ps.executeUpdate();
            ps.close();
            conexao.commit();
            return true;
        } catch (SQLException e) {
            System.err.println("Não foi possível deletar o evento na base de dados");
            try {
                conexao.rollback();
                return false;
            } catch (SQLException ex) {
                System.err.println("Não foi possível realizar o rollback na base de dados;");
                return false;
            }
        }
    }

    public Optional<Set<Evento>> buscarEventos() {
        Set<Evento> listaEventos = new HashSet<>();
        try {
            String sql = """
                        SELECT * FROM eventos;
                    """;
            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listaEventos.add(
                        new Evento(
                                rs.getString("assunto"),
                                LocalDate.parse(rs.getDate("dataEvento").toString()))
                        );
            }

            return  Optional.of(listaEventos);
        } catch (SQLException e) {
            System.out.println(e);
        }

        return Optional.empty();
    }

    // CRUD DE PARTICIPANTES
    public Optional<Participante> salvarParticipante(Participante pt) {
        try {
            String sql = "INSERT INTO participantes (nome, dataNascimento, email, telefone, idEvento) VALUES (?,?,?,?,?);";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, pt.getNome());
            ps.setString(2, pt.getDataNascimento().toString());
            ps.setString(3, pt.getEmail());
            ps.setString(4, pt.getTelefone());
            ps.setString(5, pt.getIdEvento().toString());

            ps.executeUpdate();

            conexao.commit();
            System.out.println("O participante " + pt.getNome() + " foi salvado corretamente no banco de dados");

            return Optional.of(pt);
        } catch (SQLException e) {
            System.err.println(e);
            try {
                conexao.rollback();
                return Optional.empty();
            } catch (SQLException ex) {
                System.out.println("Não foi possivel realizar o rollback");
                return Optional.empty();
            }
        }
    }

    public Optional<Participante> atualizarParticipante(Participante pt, Integer id) {
        try {
            String sql = "UPDATE participantes SET nome = ?, dataNascimento = ?, email = ?, telefone = ?, idEvento = ? WHERE id = ?;";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, pt.getNome());
            ps.setString(2, pt.getDataNascimento().toString());
            ps.setString(3, pt.getEmail());
            ps.setString(4, pt.getTelefone());
            ps.setString(5, pt.getIdEvento().toString());
            ps.setString(6, id.toString());
            ps.executeUpdate();

            conexao.commit();
            System.out.println("O participante " + pt.getNome() + " foi salvado corretamente no banco de dados");

            return Optional.of(pt);
        } catch (SQLException e) {
            System.err.println(e);
            try {
                conexao.rollback();
                return Optional.empty();
            } catch (SQLException ex) {
                System.out.println("Não foi possivel realizar o rollback");
                return Optional.empty();
            }
        }
    }

    public boolean deletarParticipante(Integer id) {
        try {
            String sql = "DELETE FROM participantes WHERE id = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, id.toString());
            ps.executeUpdate();
            conexao.commit();
            System.out.println("Participante de id " + id + " foi deletado com sucesso!");
            return true;
        } catch (SQLException e) {
            System.err.println(e);
            try {
                conexao.rollback();
                return false;
            } catch (SQLException ex) {
                System.out.println("Não foi possivel realizar o roolback da base de dados");
                return false;
            }
        }
    }

    public Optional<Set<Participante>> buscarParticipantes() {
        Set<Participante> listaParticipantes = new HashSet<>();

        try {
            String sql = "Select * from participantes";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Participante pt = new Participante(
                        rs.getString("nome"),
                        LocalDate.parse(rs.getDate("dataNascimento").toString()), rs.getString("email"),
                        rs.getString("telefone"),
                        rs.getInt("idEvento"));

                listaParticipantes.add(pt);
            }

            return Optional.of(listaParticipantes);

        } catch (SQLException e) {
            System.err.println(e);
            try {
                conexao.rollback();
                return Optional.empty();
            } catch (SQLException ex) {
                System.out.println("Não foi possivel realizar um rollback da base de dados!");
                return Optional.empty();
            }
        }
    }

    public Optional<Set<Participante>> buscarParticipantesPorEvento(Integer idEvento) {
        Set<Participante> listaParticipantes = new HashSet<>();

        try {
            String sql = "Select * from participantes as p inner join eventos as e on p.idEvento = e.id WHERE e.id = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, idEvento.toString());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Participante pt = new Participante(
                        rs.getString("nome"),
                        LocalDate.parse(rs.getDate("dataNascimento").toString()), rs.getString("email"),
                        rs.getString("telefone"),
                        rs.getInt("idEvento"));

                listaParticipantes.add(pt);
            }

            return Optional.of(listaParticipantes);

        } catch (SQLException e) {
            System.err.println(e);
            try {
                conexao.rollback();
                return Optional.empty();
            } catch (SQLException ex) {
                System.out.println("Não foi possivel realizar um rollback da base de dados!");
                return Optional.empty();
            }
        }
    }
}
