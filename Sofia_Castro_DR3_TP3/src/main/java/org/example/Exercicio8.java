package org.example;

import java.io.IOException;
import java.net.URISyntaxException;

public class Exercicio8 {
    public static void Executar() {
        System.out.println("\n------------------------");
        System.out.println("Executando exercicio 8");
        try {
            Stateless api = new Stateless();
            String resource = "/sim/entities/10";
            String json = "{\"name\":\"atualizado\"}";

            StringBuilder post;
            post = api.getPost(resource);
            System.out.println("Antes: " + post);

            StringBuilder resposta = api.putPost(resource, json);//
            System.out.println("Resposta do PUT: " + resposta);


            post = api.getPost(resource);
            System.out.println(post);

        } catch (URISyntaxException | IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
