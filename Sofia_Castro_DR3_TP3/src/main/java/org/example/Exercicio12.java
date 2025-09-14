package org.example;

import java.io.IOException;
import java.net.URISyntaxException;

public class Exercicio12 {
    public static void Executar() {
        System.out.println("\n------------------------");
        System.out.println("Executando exercicio 12");

        try {
            Simple api = new Simple();

            /// teste 1 - GET todos os itens
            StringBuilder all = api.getItems();
            System.out.println("ALL ITEMS:\n" + all);

            /// teste 2 - GET
            StringBuilder random = api.getRandomIsbn();
            System.out.println("RANDOM ITEM:\n" + random);

            String isbn = random.toString().trim();
            System.out.println("USANDO ISBN PARA CRIAR: " + isbn);

            /// teste 3 - POST
            StringBuilder created = api.postCreatePost(isbn, 5.99, 5);
            System.out.println("CREATED ITEM:\n" + created);


            String createdJson = created.toString();

            if (createdJson.contains("\"id\":")) {
                String idStr = createdJson.replaceAll(".*\"id\":(\\d+).*", "$1");
                int newId = Integer.parseInt(idStr);
                System.out.println("ID gerado: " + newId);

                /// teste 4 - PUT
                StringBuilder updated = api.putPost(newId, isbn, 9.99, 10);
                System.out.println("UPDATED ITEM:\n" + updated);

                /// teste 5 - DELETE
                StringBuilder deleted = api.deletarPost(newId);
                System.out.println("DELETED ITEM:\n" + deleted);
            } else {
                System.out.println("Erro ao criar item: " + createdJson);
            }

        } catch (URISyntaxException e) {
            System.out.println("Erro de URI: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Erro de IO: " + e.getMessage());
        }
    }
}