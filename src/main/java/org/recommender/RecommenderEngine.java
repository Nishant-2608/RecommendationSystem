package org.recommender;

import java.util.*;

public class RecommenderEngine {

    private final RatingData data;

    public RecommenderEngine(RatingData data) {
        this.data = data;
    }

    // Pearson similarity
    private double similarity(int userA, int userB) {
        Map<Integer, Double> aRatings = data.userRatings.get(userA);
        Map<Integer, Double> bRatings = data.userRatings.get(userB);

        List<Integer> common = new ArrayList<>();
        for (int item : aRatings.keySet()) {
            if (bRatings.containsKey(item)) common.add(item);
        }
        if (common.size() == 0) return 0;

        double sumA = 0, sumB = 0;
        for (int item : common) {
            sumA += aRatings.get(item);
            sumB += bRatings.get(item);
        }
        double avgA = sumA / common.size();
        double avgB = sumB / common.size();

        double num = 0, denA = 0, denB = 0;

        for (int item : common) {
            double da = aRatings.get(item) - avgA;
            double db = bRatings.get(item) - avgB;
            num += da * db;
            denA += da * da;
            denB += db * db;
        }

        return denA == 0 || denB == 0 ? 0 : num / Math.sqrt(denA * denB);
    }

    public List<Integer> recommend(int userId, int topN) {
        Map<Integer, Double> scores = new HashMap<>();

        for (int otherUser : data.userRatings.keySet()) {
            if (otherUser == userId) continue;

            double sim = similarity(userId, otherUser);
            if (sim <= 0) continue;

            for (var entry : data.userRatings.get(otherUser).entrySet()) {
                int item = entry.getKey();
                double rating = entry.getValue();

                if (!data.userRatings.get(userId).containsKey(item)) {
                    scores.put(item, scores.getOrDefault(item, 0.0) + sim * rating);
                }
            }
        }

        return scores.entrySet().stream()
                .sorted(Map.Entry.<Integer, Double>comparingByValue().reversed())
                .limit(topN)
                .map(Map.Entry::getKey)
                .toList();
    }
}
