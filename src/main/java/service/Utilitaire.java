package main.java.service;

import main.JavaFrame.java.modele.*;
import com.rabbitmq.client.*;
import java.nio.charset.StandardCharsets;

public class Utilitaire {
    public void getErreur(MySession mySession, ModelAndView modelAndView){
        Object erreur = mySession.getAttribute("erreur");

        mySession.removeAttribute("erreur");
        modelAndView.addObject("erreur",erreur);
    }

    public String genererMatricule(String prefixe, int id){
        return String.format(prefixe+"%03d",id);
    }

    public void creerQrcode(String nomQueue, int id) throws Exception{
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            // durable=true, exclusive=false, autoDelete=false, arguments=null
            channel.queueDeclare(nomQueue, true, false, false, null);

            byte[] bytes = String.valueOf(id).getBytes(StandardCharsets.UTF_8);

            channel.basicPublish("", nomQueue, MessageProperties.PERSISTENT_TEXT_PLAIN, bytes);

            System.out.println("Envoyé : " + id);
        }
    }
}
