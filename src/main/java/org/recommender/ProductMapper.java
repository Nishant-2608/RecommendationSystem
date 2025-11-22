package org.recommender;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

@SuppressWarnings("unused")
public class ProductMapper {

    private static final Logger logger = Logger.getLogger(ProductMapper.class.getName());
    private final Map<Integer, String> productMap = new HashMap<>();

    public ProductMapper(String filePath) {
        loadProducts(filePath);
    }

    private void loadProducts(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int itemId = Integer.parseInt(parts[0]);
                String productName = parts[1];
                productMap.put(itemId, productName);
            }

        } catch (IOException e) {
            logger.severe("Failed to load product file: " + e.getMessage());
        }
    }

    public String getName(int itemId) {
        return productMap.getOrDefault(itemId, "Unknown Product");
    }
}
