package org.example;

import java.io.IOException;
import java.net.URISyntaxException;

public class Exercicio4 {
    public static void Executar() {
        System.out.println("\n------------------------");
        System.out.println("Executando exercicio 4");
        try {
            Stateless jpc = new Stateless();
            StringBuilder post;
            post = jpc.getPost("/sim/entities?categoria=teste&limite=5");
            System.out.println(post);
        } catch (URISyntaxException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage()); }
    }
}
