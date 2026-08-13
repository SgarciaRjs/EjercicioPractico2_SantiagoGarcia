package com.medicare.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void enviarBienvenida(String destinatario, String nombre) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(destinatario);
        mensaje.setSubject("¡Bienvenido a Medicare!");
        mensaje.setText("Hola " + nombre + ",\n\n"
                + "Tu cuenta ha sido creada exitosamente en el sistema Medicare.\n\n"
                + "Saludos,\nEquipo Medicare");
        mailSender.send(mensaje);
    }
}
