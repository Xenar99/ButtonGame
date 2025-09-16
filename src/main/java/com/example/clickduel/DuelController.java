package com.example.clickduel;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.Arrays;
import java.util.List;

@Controller
public class DuelController {

    private final SimpMessagingTemplate messagingTemplate;
    private boolean someoneClicked = false;

    // Lista de IPs permitidos para resetar
    private static final List<String> ALLOWED_IPS = Arrays.asList(
            "192.168.90.190",
            "127.0.0.1",
            "0:0:0:0:0:0:0:1"
    );

    public DuelController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/click")
    public void handleClick(String playerId) {
        if (!someoneClicked) {
            someoneClicked = true;
            messagingTemplate.convertAndSend("/topic/winner", "🏆 Vencedor: " + playerId);
        }
    }

    @MessageMapping("/reset")
    public void handleReset(SimpMessageHeaderAccessor headerAccessor) {
        String ip = (String) headerAccessor.getSessionAttributes().get("IP_ADDRESS");
        System.out.println("Reset solicitado por IP: " + ip);

        if (ip != null && ALLOWED_IPS.contains(ip)) {
            someoneClicked = false;
            messagingTemplate.convertAndSend("/topic/reset", "Partida resetada. Prontos para novo duelo!");
            System.out.println("Reset autorizado para IP: " + ip);
        } else {
            System.out.println("Reset NEGADO para IP: " + ip);
        }
    }
}
