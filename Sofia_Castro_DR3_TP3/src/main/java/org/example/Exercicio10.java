package org.example;

import java.io.IOException;
import java.net.URISyntaxException;

public class Exercicio10 {
    public static void Executar() {
        System.out.println("\n------------------------");
        System.out.println("Executando exercicio 10");
        try {
            Stateless api = new Stateless();
            StringBuilder deleteResp  = api.deletarPost("/sim/entities/2");
            System.out.println("Resposta do DELETE: " + deleteResp);

        } catch (URISyntaxException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage()); }
    }
}
