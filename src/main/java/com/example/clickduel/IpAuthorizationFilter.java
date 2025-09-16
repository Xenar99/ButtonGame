package com.example.clickduel;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Set;

@WebFilter(urlPatterns = {"/index.html"})
public class IpAuthorizationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String clientIp = request.getRemoteAddr();
        Set<String> whitelistIps = IpWhitelistLoader.getAllowedIps();

        System.out.println("Verificando acesso ao index.html por IP: " + clientIp);

        boolean authorized = false;

        if (session != null) {
            Boolean isAuthorized = (Boolean) session.getAttribute("AUTHORIZED");
            authorized = Boolean.TRUE.equals(isAuthorized);
        }

        if (!authorized && whitelistIps.contains(clientIp)) {
            authorized = true;
            System.out.println("Acesso ao index.html autorizado via whitelist para IP: " + clientIp);
        }

        if (authorized) {
            chain.doFilter(request, response);
        } else {
            String contextPath = req.getContextPath();
            res.sendRedirect(contextPath + "/unauthorized.html");
        }
    }
}
