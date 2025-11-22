package org.recommender;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class RatingData {

    public Map<Integer, Map<Integer, Double>> userRatings = new HashMap<>();

    public RatingData(String filePath) {
        loadRatings(filePath);
    }

    private void loadRatings(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                // Skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");

                // Skip malformed lines
                if (parts.length < 3) {
                    System.out.println("Skipping bad line: " + line);
                    continue;
                }

                try {
                    int user = Integer.parseInt(parts[0].trim());
                    int item = Integer.parseInt(parts[1].trim());
                    double rating = Double.parseDouble(parts[2].trim());

                    userRatings
                            .computeIfAbsent(user, k -> new HashMap<>())
                            .put(item, rating);

                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid line: " + line);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
