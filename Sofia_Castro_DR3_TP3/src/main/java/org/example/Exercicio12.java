package org.example;

import java.io.IOException;
import java.net.URISyntaxException;

public class Exercicio12 {
    public static void Executar() {
        System.out.println("\n------------------------");
        System.out.println("Executando exercicio 12");

        try {
            /// teste 1
            Simple api = new Simple();

            StringBuilder all = api.getItems();
            System.out.println("ALL ITEMS:\n" + all);

            /// teste 2
            StringBuilder random = api.getRandomIsbn();
            System.out.println("RANDOM ITEM:\n" + random);

            /// teste 3
            String isbn = random.toString().trim();
            System.out.println("USANDO ISBN PARA CRIAR: " + isbn);

            StringBuilder created = api.postCreatePost(isbn, 5.99, 5);
            System.out.println("CREATED ITEM:\n" + created);

            /// teste 4
            StringBuilder updated = api.putPost(isbn, 9.99, 10);
            System.out.println("UPDATED ITEM:\n" + updated);

            /// teste 5
            StringBuilder deleted = api.deletarPost(isbn);
            System.out.println("DELETED ITEM:\n" + deleted);


        } catch (URISyntaxException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage()); }
    }
}
