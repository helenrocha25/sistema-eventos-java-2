package model;

import java.time.LocalDateTime;

public class Evento {
    private String nome;
    private String endereco;
    private Categoria categoria;
    private LocalDateTime horario;
    private String descricao;

    public Evento(String nome, String endereco, Categoria categoria, LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public String toFileString() {
        return nome + ";" + endereco + ";" + categoria + ";" + horario + ";" + descricao;
    }

    public static Evento fromFileString(String linha) {
        String[] partes = linha.split(";");
        return new Evento(
                partes[0],
                partes[1],
                Categoria.valueOf(partes[2]),
                LocalDateTime.parse(partes[3]),
                partes[4]
        );
    }

    @Override
    public String toString() {
        return nome + " | " + categoria + " | " + horario + " | " + endereco;
    }
}
