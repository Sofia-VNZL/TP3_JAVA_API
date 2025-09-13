package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

public class Simple {
    private String baseURL = "https://apichallenges.eviltester.com";

    Simple() throws URISyntaxException, IOException {
    }


    private HttpURLConnection gerarHttpConn(String resource, String method) throws URISyntaxException, IOException {
        String sUri = baseURL + resource;
        URI uri = new URI(sUri);
        URL url = uri.toURL();

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod(method);
        conn.setRequestProperty("Accept", "application/json");
        conn.setConnectTimeout(5000);

        return conn;
    }


    public StringBuilder getItems() throws IOException, URISyntaxException {
        HttpURLConnection conn = gerarHttpConn("/simpleapi/items", "GET");

        int responseCode = conn.getResponseCode();
        System.out.println("\n'GET /simpleapi/items': " + responseCode + "\n");

        StringBuilder response = null;
        if (responseCode == HttpURLConnection.HTTP_OK) {
            response = new StringBuilder();
            try (BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()))) {
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    response.append(line.trim());
                }
            }
        }
        conn.disconnect();
        return response;
    }

    public StringBuilder getRandomIsbn() throws IOException, URISyntaxException {
        HttpURLConnection conn = gerarHttpConn("/simpleapi/randomisbn", "GET");

        int responseCode = conn.getResponseCode();
        System.out.println("\n'GET /simpleapi/randomisbn': " + responseCode + "\n");

        StringBuilder response = null;
        if (responseCode == HttpURLConnection.HTTP_OK) {
            response = new StringBuilder();
            try (BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()))) {
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    response.append(line.trim());
                }
            }
        }
        conn.disconnect();
        return response;
    }


    public StringBuilder postCreatePost(String isbn13, double preco, int quantidade) throws IOException, URISyntaxException {
        StringBuilder response = new StringBuilder();
        HttpURLConnection conn = gerarHttpConn("/simpleapi/items", "POST");

        //dados:
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json");

        String json = String.format(
                "{\"type\":\"book\",\"isbn13\":\"%s\",\"price\":%.2f,\"numberinstock\":%d}",
                isbn13, preco, quantidade
        );

        OutputStream outStream = conn.getOutputStream();
        byte[] bPost = json.getBytes("UTF-8");

        outStream.write(bPost);

        int responseCode = conn.getResponseCode();
        System.out.println("\n''POST /simpleapi/items' : " + responseCode + "\n");

        if (responseCode == HttpURLConnection.HTTP_OK || responseCode == HttpURLConnection.HTTP_CREATED) {
            response = new StringBuilder();
            try (BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()))) {
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    response.append(line.trim());
                }
            }
        }
        conn.disconnect();
        return response;
    }

    public StringBuilder putPost(String isbn, double preco, int quantidade) throws IOException, URISyntaxException {
        StringBuilder response = new StringBuilder();
        String resource = "/simpleapi/items/" + isbn;
        HttpURLConnection conn = gerarHttpConn(resource, "PUT");

        //dados:
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json");

        String json = String.format(
                "{\"type\":\"book\",\"isbn13\":\"%s\",\"price\":%.2f,\"numberinstock\":%d}",
                isbn, preco, quantidade
        );


        OutputStream outStream = conn.getOutputStream();
        byte[] bPost = json.getBytes("UTF-8");

        outStream.write(bPost);

        int responseCode = conn.getResponseCode();
        System.out.println("\n'PUT /simpleapi/items' : " + responseCode + "\n");

        if (responseCode == HttpURLConnection.HTTP_OK) {
            response = new StringBuilder();
            try (BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()))) {
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    response.append(line.trim());
                }
            }
        }
        conn.disconnect();
        return response;
    }

    public StringBuilder deletarPost(String isbn) throws IOException, URISyntaxException {
        String resource = "/simpleapi/items/" + isbn;

        HttpURLConnection conn = gerarHttpConn(resource, "DELETE");


        int responseCode = conn.getResponseCode();
        System.out.println("\n'" + "DELETE" + " " + resource + "': " + responseCode + "\n");
        StringBuilder response = new StringBuilder();
        response.append("HTTP Code: ").append(responseCode);

        if (responseCode == HttpURLConnection.HTTP_OK) {
            try (BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()))) {
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    response.append(line.trim());
                }
            }
        }
        conn.disconnect();
        return response;
    }


}
