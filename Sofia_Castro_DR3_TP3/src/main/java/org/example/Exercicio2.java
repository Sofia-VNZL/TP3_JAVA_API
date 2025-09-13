package org.example;

import java.io.IOException;
import java.net.URISyntaxException;

public class Exercicio2 {
    public static void Executar() {
        System.out.println("\n------------------------");
        System.out.println("Executando exercicio 2");
        try {
            Stateless api = new Stateless();


            for (int i = 2; i < 9; i++) {
                String recurso = "/sim/entities/" + i;
                StringBuilder resposta = api.getPost(recurso);
                System.out.println(resposta);
            }

        } catch (URISyntaxException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
