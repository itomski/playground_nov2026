package de.lubowiecki.http;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.type.CollectionType;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class DataReader {

    public static void main(String[] args) {

        String URL = "https://microsoftedge.github.io/Demos/json-dummy-data/64KB.json";

        // Client
        HttpClient client = HttpClient.newHttpClient();

        // Request (Anfrage)
        HttpRequest request = HttpRequest.newBuilder()
                                .uri(URI.create(URL))
                                .build();

        try {
            client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .thenApply(DataReader::parsJson)
                    .join();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String parsJson(String json) {
        ObjectMapper mapper = new ObjectMapper();
        // Das JSON soll in eine Liste von Entry-Objekten geparst werden
        CollectionType type = mapper.getTypeFactory().constructCollectionType(List.class, Entry.class);

        List<Entry> entries = mapper.readValue(json, type);
        //System.out.println(entries);
        for(Entry e : entries) {
            System.out.println(e.getName());
        }

        return null;
    }
}
