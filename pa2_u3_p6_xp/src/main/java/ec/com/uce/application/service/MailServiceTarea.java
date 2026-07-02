package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.inject.Inject;

//esta clase hace que se jecute un hilo en especifico
//mediante la implemetnatcion de la interface

public class MailServiceTarea implements Runnable {

    @Inject
    private MailService mailService;

    private Mail mail;

    public MailServiceTarea(Mail mail,MailService mailService){
        this.mail=mail;
        this.mailService = mailService;

    }
    @Override 
    public void run(){
        this.mailService.guardar(this.mail);

    }



}
