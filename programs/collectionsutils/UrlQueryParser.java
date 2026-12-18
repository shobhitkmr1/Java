package collectionsutils;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Parses URL query strings into an ordered multi-value parameter map with UTF-8 decoding.
 */
public class UrlQueryParser {

    public static Map<String, List<String>> parse(String queryOrUrl) {
        Map<String, List<String>> result = new LinkedHashMap<>();
        if (queryOrUrl == null || queryOrUrl.isBlank()) {
            return result;
        }
        String raw = queryOrUrl.trim();
        int qIdx = raw.indexOf('?');
        String query = qIdx >= 0 ? raw.substring(qIdx + 1) : raw;
        if (query.isEmpty()) {
            return result;
        }
        for (String pair : query.split("&")) {
            if (pair.isEmpty()) continue;
            int eq = pair.indexOf('=');
            String rawKey = eq >= 0 ? pair.substring(0, eq) : pair;
            String rawVal = eq >= 0 ? pair.substring(eq + 1) : "";
            String key = URLDecoder.decode(rawKey, StandardCharsets.UTF_8);
            String val = URLDecoder.decode(rawVal, StandardCharsets.UTF_8);
            result.computeIfAbsent(key, k -> new ArrayList<>()).add(val);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Parsed query: " + parse("https://example.com/search?q=pc+games&tag=a&tag=b"));
    }
}
