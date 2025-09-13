package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

public class Stateless {
    private String baseURL = "https://apichallenges.eviltester.com";

    Stateless() throws URISyntaxException, IOException {
    }


    private HttpURLConnection gerarHttpConn(String resource) throws URISyntaxException, IOException {
        String sUri = baseURL + resource;
        URI uri = new URI(sUri);
        URL url = uri.toURL();

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        //conn.setRequestMethod(method);
        conn.setRequestProperty("Accept", "application/json");
        conn.setConnectTimeout(5000);

        return conn;
    }


    public StringBuilder getPost(String resource) throws IOException, URISyntaxException {
        HttpURLConnection conn = gerarHttpConn(resource);

        int responseCode = conn.getResponseCode();
        System.out.println("\n'" + "GET" + resource + "': " + responseCode + "\n");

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


    public StringBuilder postPost(String resource, String post) throws IOException, URISyntaxException {
        StringBuilder response = new StringBuilder();
        HttpURLConnection conn = gerarHttpConn(resource);

        //dados:
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json");


        OutputStream outStream = conn.getOutputStream();
        byte[] bPost = post.getBytes("UTF-8");

        outStream.write(bPost);

        int responseCode = conn.getResponseCode();
        System.out.println("\n'" + "POST" + resource + "': " + responseCode + "\n");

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

    public StringBuilder putPost(String resource, String post) throws IOException, URISyntaxException {
        StringBuilder response = new StringBuilder();
        HttpURLConnection conn = gerarHttpConn(resource);

        //dados:
        conn.setRequestMethod("PUT");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json");


        OutputStream outStream = conn.getOutputStream();
        byte[] bPost = post.getBytes("UTF-8");

        outStream.write(bPost);

        int responseCode = conn.getResponseCode();
        System.out.println("\n'" + "PUT" + resource + "': " + responseCode + "\n");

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

    public StringBuilder deletarPost(String resource) throws IOException, URISyntaxException {
        HttpURLConnection conn = gerarHttpConn(resource);
        conn.setRequestMethod("DELETE");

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

    public String optionsRequest(String resource) throws IOException, URISyntaxException {
        HttpURLConnection conn = gerarHttpConn(resource);

        conn.setRequestMethod("OPTIONS");
        conn.setDoOutput(false);

        int responseCode = conn.getResponseCode();
        System.out.println("\n'OPTIONS " + resource + "': " + responseCode + "\n");

        String allowHeader = conn.getHeaderField("Allow");
        conn.disconnect();

        return allowHeader;
    }
}
