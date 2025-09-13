package org.example;

import java.io.IOException;
import java.net.URISyntaxException;

public class Exercicio1 {
    public static void Executar(){
        System.out.println("\n------------------------");
        System.out.println("Executando exercicio 1");
        try {
            Stateless jpc = new Stateless();
            StringBuilder post;
            post = jpc.getPost("/sim/entities");
            System.out.println(post);
        } catch (URISyntaxException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage()); }

    }
}
