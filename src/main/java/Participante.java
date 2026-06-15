//id int not null primary key auto_increment,
//nome varchar(100) not null,
//dataNascimento date not null,
//email varchar(254) not null,
//telefone varchar(11) not null,
//idEvento int not null,

import java.time.LocalDate;

public class Participante {

    private String nome;
    private LocalDate dataNascimento;
    private String email;
    private String telefone;
    private Integer idEvento;

    public Participante(String nome, LocalDate dataNascimento, String email, String telefone, Integer idEvento) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;
        this.idEvento = idEvento;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public Integer getIdEvento() {
        return idEvento;
    }

    @Override
    public String toString() {
        return this.getNome();
    }
}
