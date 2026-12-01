package br.com.academia.observer;

import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

import br.com.academia.model.CheckIn;
@Component
public class NotificacaoPersonal implements ObservadorCheckIn {

    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm");

    @Override
    public void aoRegistrarCheckIn(CheckIn checkIn) {
        if (!checkIn.getAluno().getPlano().isPersonalIncluso()) {
            return;
        }
        System.out.println("[Personal] " + checkIn.getAluno().getNome()
                + " (Plano " + checkIn.getAluno().getPlano().getNome() + ") chegou às "
                + checkIn.getDataHora().format(HORA) + ". Prepare o treino!");
    }
}