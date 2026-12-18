package collectionsutils;

import java.util.ArrayList;
import java.util.List;

/**
 * Parses single-line RFC 4180 CSV records supporting quoted fields and escaped quotes ("").
 */
public class CsvLineParser {

    public static List<String> parseLine(String line) {
        if (line == null) {
            throw new IllegalArgumentException("CSV line cannot be null.");
        }
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (inQuotes) {
                if (ch == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        current.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    current.append(ch);
                }
            } else {
                if (ch == '"') {
                    inQuotes = true;
                } else if (ch == ',') {
                    fields.add(current.toString());
                    current.setLength(0);
                } else {
                    current.append(ch);
                }
            }
        }
        if (inQuotes) {
            throw new IllegalArgumentException("Unterminated quoted CSV field.");
        }
        fields.add(current.toString());
        return fields;
    }

    public static void main(String[] args) {
        String sample = "1,\"Kumar, \"\"Shobhit\"\"\",Java,21";
        System.out.println("Parsed CSV: " + parseLine(sample));
    }
}
