package service;

import model.Evento;
import util.FileUtil;

import java.time.LocalDateTime;
import java.util.*;

public class EventoService {
    private List<Evento> eventos;

    public EventoService() {
        eventos = FileUtil.carregarEventos();
    }

    public void adicionarEvento(Evento evento) {
        eventos.add(evento);
        salvar();
    }

    public void listarEventos() {
        eventos.sort(Comparator.comparing(Evento::getHorario));

        for (Evento e : eventos) {
            if (e.getHorario().isBefore(LocalDateTime.now())) {
                System.out.println("[FINALIZADO] " + e);
            } else if (e.getHorario().isEqual(LocalDateTime.now())) {
                System.out.println("[OCORRENDO AGORA] " + e);
            } else {
                System.out.println("[FUTURO] " + e);
            }
        }
    }

    public List<Evento> getEventos() {
        return eventos;
    }

    private void salvar() {
        FileUtil.salvarEventos(eventos);
    }
}