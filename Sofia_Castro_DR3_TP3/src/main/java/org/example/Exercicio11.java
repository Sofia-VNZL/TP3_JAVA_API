package org.example;

import java.io.IOException;
import java.net.URISyntaxException;

public class Exercicio11 {
    public static void Executar() {
        System.out.println("\n------------------------");
        System.out.println("Executando exercicio 11 - OPTIONS");
        try {
            Stateless api = new Stateless();
            String resource = "/sim/entities";

            String allow = api.optionsRequest(resource);
            System.out.println("Métodos permitidos no endpoint " + resource + ": " + allow);

        } catch (URISyntaxException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage()); }
    }
}
