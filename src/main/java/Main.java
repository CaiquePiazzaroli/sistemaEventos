import java.time.LocalDate;
import java.util.Optional;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        BancoDados db = new BancoDados(DadosBanco.url, DadosBanco.usuario, DadosBanco.senha, false);
        Evento ev = new Evento("Criação de jogos com Unity", LocalDate.of(2026, 9, 16));
        Participante pt = new Participante("Leandro do Prado", LocalDate.of(1999,8,25), "lele@hotmail.com", "11912345678", 7);

        Optional<Set<Participante>> participantes = db.buscarParticipantesPorEvento(2);
        participantes.ifPresent(participanteSet -> participanteSet.forEach(System.out::println));

        db.fecharConexao();
    }
}
