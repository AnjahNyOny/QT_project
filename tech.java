
import javax.mail.*;
import javax.mail.internet.*;




try {
    Message message = new MimeMessage(session);
    message.setFrom(new InternetAddress("from@example.com"));
    message.setRecipients(Message.RecipientType.TO, InternetAddress.parse("to@example.com"));
    message.setSubject("Sujet de l'email");
    message.setText("Ceci est le corps du message");

    // Envoi de l'email
    Transport.send(message);

    System.out.println("Message envoyé avec succès!");

} catch (MessagingException e) {
    throw new RuntimeException(e);
}

