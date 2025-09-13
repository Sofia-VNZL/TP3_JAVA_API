package org.example;

import java.io.IOException;
import java.net.URISyntaxException;

public class Exercicio5e6 {
    public static void Executar() {
        System.out.println("\n------------------------");
        System.out.println("Executando exercicio 5 e 6");
        try {
            Stateless api = new Stateless();
            String resource = "/sim/entities";
            String json = "{\"name\":\"aluno\"}";

            StringBuilder resposta = api.postPost(resource, json);
            System.out.println(resposta);

            //Exercicio 6
            StringBuilder post;
            post = api.getPost("/sim/entities/11");
            System.out.println(post);

        } catch (URISyntaxException | IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
