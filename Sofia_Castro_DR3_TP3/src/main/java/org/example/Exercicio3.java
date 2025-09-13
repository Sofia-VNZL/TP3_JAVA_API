package org.example;

import java.io.IOException;
import java.net.URISyntaxException;

public class Exercicio3 {
    public static void Executar() {
        System.out.println("\n------------------------");
        System.out.println("Executando exercicio 3");
        try {
            Stateless api = new Stateless();

            String recurso = "/sim/entities/13";
            StringBuilder resposta = api.getPost(recurso);
            System.out.println(resposta);

        } catch (URISyntaxException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage()); }
    }
}
