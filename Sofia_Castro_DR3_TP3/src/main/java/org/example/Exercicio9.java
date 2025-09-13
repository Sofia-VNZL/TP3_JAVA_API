package org.example;

import java.io.IOException;
import java.net.URISyntaxException;

public class Exercicio9 {
    public static void Executar() {
        System.out.println("\n------------------------");
        System.out.println("Executando exercicio 9");
        try {
            Stateless api = new Stateless();
            StringBuilder deleteResp  = api.deletarPost("/sim/entities/9");
            System.out.println("Resposta do DELETE: " + deleteResp);

            StringBuilder getResp = api.getPost("/sim/entities/9");
            System.out.println("Resposta do GET após DELETE: " + getResp);

        } catch (URISyntaxException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage()); }
    }
}
