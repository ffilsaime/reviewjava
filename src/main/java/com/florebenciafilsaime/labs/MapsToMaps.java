package com.florebenciafilsaime.labs;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

/**This class is for the Collections Lab.
 * */
public class MapsToMaps {

    public static void main(String[] args) {
        mapsToMaps();
    }
    public static void mapsToMaps(){
        Map<String, Integer> channelToSubscribers    = new TreeMap<>(); // channel, numSubscribers
        Map<String, String> channelToPublisher       = new TreeMap<>(); // channel, publisher
        Map<String, Integer> publisherToSubscribers  = new TreeMap<>(); // publisher, numSubscribers

        // channel -> number of subscribers
        // K -> V1
        channelToSubscribers.put("JustForLaughs", 120_000);
        channelToSubscribers.put("JustForGags", 10_000);
        channelToSubscribers.put("ContemplationTechniques", 10_000);
        channelToSubscribers.put("A New Earth", 20_000);

        // channel -> publisher
        // K -> V2
        channelToPublisher.put("JustForLaughs", "Charlie Chaplin");
        channelToPublisher.put("JustForGags", "Charlie Chaplin");
        channelToPublisher.put("ContemplationTechniques", "Echhart Tolle");
        channelToPublisher.put("A New Earth", "Echhart Tolle");

        // 1. Setup "publisherToSubscribers"
        // publisher -> number of subscribers (total)
        // V2 -> V1
        //get all of the publisher names first
        channelToPublisher.forEach((key, value) -> {
            publisherToSubscribers.putIfAbsent(value, 0);
        });
        //map the values of subscribers to publishers
        channelToSubscribers.forEach((key, value) -> {
            String newKey = channelToPublisher.get(key);
            publisherToSubscribers.compute(newKey, (k, v) -> v + value);
        });

        // 2. Output "publisherToSubscribers"
        publisherToSubscribers.forEach((key, value) ->
                System.out.printf("Publisher %s has %d subscribers. \n", key, value));


        // 3. Who has the most/least subscribers?
        Optional<Map.Entry<String, Integer>> min = publisherToSubscribers.entrySet().stream()
                .min(Comparator.comparing(Map.Entry::getValue));
        Optional<Map.Entry<String, Integer>> max = publisherToSubscribers.entrySet().stream()
                .max(Comparator.comparing(Map.Entry::getValue));
        min.ifPresent(entry -> System.out.printf("Publisher %s has the least subscribers. ",
                entry.getKey()));
        max.ifPresent(entry -> System.out.printf("Publisher %s has the most subscribers.",
                entry.getKey()));
    }
}
