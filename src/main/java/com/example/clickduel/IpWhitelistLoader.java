package com.example.clickduel;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class IpWhitelistLoader {

    private static final String WHITELIST_FILE = "/whitelist.txt";
    private static final Set<String> allowedIps = loadWhitelistIps();

    private static Set<String> loadWhitelistIps() {
        Set<String> ips = new HashSet<>();
        try (InputStream is = IpWhitelistLoader.class.getResourceAsStream(WHITELIST_FILE)) {
            if (is == null) {
                System.err.println("Arquivo whitelist.txt não encontrado em resources!");
                return Collections.emptySet();
            }
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (!line.isEmpty()) {
                        ips.add(line);
                    }
                }
                System.out.println("IPs carregados na whitelist: " + ips);
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler whitelist.txt: " + e.getMessage());
        }
        return ips;
    }

    public static Set<String> getAllowedIps() {
        return allowedIps;
    }
}
