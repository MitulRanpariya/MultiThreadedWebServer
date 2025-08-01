package src;

import java.util.HashMap;
import java.util.Map;

public class MimeTypes {
    private static final Map<String, String> types = new HashMap<>();

    static {
        types.put(".html", "text/html");
        types.put(".txt", "text/plain");
        types.put(".json", "application/json");
        types.put(".js", "application/javascript");
        types.put(".css", "text/css");
    }

    public static String getMime(String path) {
        for (String ext : types.keySet()) {
            if (path.endsWith(ext)) return types.get(ext);
        }
        return "application/octet-stream";
    }
}