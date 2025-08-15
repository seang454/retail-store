package kh.edu.rupp.retailstore.util;

public class GenerateSlugWithName {
    public static String generateSlug(String name) {
        return name.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "") // Remove special chars
                .trim()
                .replaceAll("\\s+", "-")        // Replace spaces with hyphen
                .replaceAll("-{2,}", "-");      // Normalize multiple hyphens
    }      // Remove multiple hyphens

    // Getters and setters
}
