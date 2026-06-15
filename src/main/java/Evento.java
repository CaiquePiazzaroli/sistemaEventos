import java.time.LocalDate;

public class Evento {

    private String assunto;
    private LocalDate dataEvento;

    public Evento(String assunto, LocalDate dataEvento) {
        this.assunto = assunto;
        this.dataEvento = dataEvento;
    }

    public String getAssunto() {
        return assunto;
    }

    public LocalDate getDataEvento() {
        return dataEvento;
    }
}
