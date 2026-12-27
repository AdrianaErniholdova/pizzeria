package sk.ukf.pizzeria.util;

import java.text.Normalizer;
import java.util.Locale;
import java.util.function.Predicate;

public class SlugUtil {

    private SlugUtil() {
    }

    public static String slugify(String text) {
        String normalized = Normalizer.normalize(text, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "");

        String slug = normalized.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-+|-+$)", "");

        return slug.isEmpty() ? "polozka" : slug;
    }

    public static String uniqueSlug(String text, Predicate<String> exists) {
        String base = slugify(text);
        String candidate = base;
        int counter = 2;

        while (exists.test(candidate)) {
            candidate = base + "-" + counter;
            counter++;
        }

        return candidate;
    }
}
