package org.recommender;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        RatingData ratings = new RatingData("src/main/resources/ratings.csv");
        ProductMapper mapper = new ProductMapper("src/main/resources/products.csv");
        RecommenderEngine engine = new RecommenderEngine(ratings);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter User ID to get recommendations: ");
        int userId = sc.nextInt();

        List<Integer> recs = engine.recommend(userId, 5);

        System.out.println("\nTop Recommendations for User " + userId + ":");

        for (int itemId : recs) {
            System.out.println(itemId + " | " + mapper.getName(itemId));
        }
    }
}
