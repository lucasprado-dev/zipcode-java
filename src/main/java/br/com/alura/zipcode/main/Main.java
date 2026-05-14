package br.com.alura.zipcode.main;

import br.com.alura.zipcode.apiConfig.ApiConfig;
import br.com.alura.zipcode.data.ZipCode;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        System.out.println("Digite seu CEP: ");
        String cep = sc.nextLine();
        ZipCode zipCode = new ZipCode(cep);
        sc.close();

        String urlFinal = ApiConfig.url + zipCode.getZipCode() + "/json/";

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlFinal))
                    .build();
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            String json = response.body();
            System.out.println(json);

            FileWriter fw = new FileWriter("Dados.json");
            fw.write(json);
            fw.close();
        } catch (Exception e) {

        }
    }
}