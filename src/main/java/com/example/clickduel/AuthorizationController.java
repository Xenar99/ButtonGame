package com.example.clickduel;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.Set;

@Controller
public class AuthorizationController {

    @PostMapping("/authorize")
    public String authorize(HttpServletRequest request) {
        String ip = request.getRemoteAddr();
        Set<String> whitelistIps = IpWhitelistLoader.getAllowedIps();

        System.out.println("Tentativa de acesso pelo IP: " + ip);

        if (whitelistIps.contains(ip)) {
            HttpSession session = request.getSession();
            session.setAttribute("AUTHORIZED", true);
            System.out.println("IP autorizado: " + ip);
            return "redirect:/index.html";
        } else {
            System.out.println("IP negado: " + ip);
            return "redirect:/unauthorized.html";
        }
    }
}
