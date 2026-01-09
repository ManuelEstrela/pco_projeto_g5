package warehouse.services;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Simple JSON service for reading and writing JSON files without external dependencies
 */
public class JsonService {
    
    /**
     * Write an object to a JSON file
     * @param object The object to write
     * @param filePath The path to the JSON file
     * @throws IOException if writing fails
     */
    public <T> void writeToFile(T object, String filePath) throws IOException {
        File file = new File(filePath);
        // Create parent directories if they don't exist
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }
        
        String json = toJson(object);
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(json);
        }
    }
    
    /**
     * Read an object from a JSON file
     * @param filePath The path to the JSON file
     * @param clazz The class type to deserialize to
     * @return The deserialized object
     * @throws IOException if reading fails
     */
    public <T> T readFromFile(String filePath, Class<T> clazz) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new IOException("File not found: " + filePath);
        }
        
        String content = new String(Files.readAllBytes(Paths.get(filePath)));
        return fromJson(content, clazz);
    }
    
    /**
     * Read a list of objects from a JSON file
     * @param filePath The path to the JSON file
     * @param clazz The class type of list elements
     * @return The deserialized list
     * @throws IOException if reading fails
     */
    public <T> List<T> readListFromFile(String filePath, Class<T> clazz) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new IOException("File not found: " + filePath);
        }
        
        String content = new String(Files.readAllBytes(Paths.get(filePath)));
        return fromJsonList(content, clazz);
    }
    
    /**
     * Check if a JSON file exists
     * @param filePath The path to check
     * @return true if file exists, false otherwise
     */
    public boolean fileExists(String filePath) {
        return new File(filePath).exists();
    }
    
    /**
     * Delete a JSON file
     * @param filePath The path to the file to delete
     * @return true if deletion was successful, false otherwise
     */
    public boolean deleteFile(String filePath) {
        File file = new File(filePath);
        return file.exists() && file.delete();
    }
    
    // Simple JSON serialization (works for basic objects)
    private String toJson(Object obj) {
        if (obj instanceof List) {
            List<?> list = (List<?>) obj;
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) sb.append(",");
                sb.append(toJson(list.get(i)));
            }
            sb.append("]");
            return sb.toString();
        }
        
        return objectToJson(obj);
    }
    
    private String objectToJson(Object obj) {
        if (obj == null) return "null";
        if (obj instanceof String) return "\"" + escapeJson((String) obj) + "\"";
        if (obj instanceof Number) return obj.toString();
        if (obj instanceof Boolean) return obj.toString();
        
        // For custom objects, use reflection (simplified)
        StringBuilder sb = new StringBuilder("{");
        try {
            java.lang.reflect.Field[] fields = obj.getClass().getDeclaredFields();
            boolean first = true;
            for (java.lang.reflect.Field field : fields) {
                field.setAccessible(true);
                if (!first) sb.append(",");
                sb.append("\"").append(field.getName()).append("\":");
                Object value = field.get(obj);
                sb.append(objectToJson(value));
                first = false;
            }
        } catch (Exception e) {
            throw new RuntimeException("Error serializing object", e);
        }
        sb.append("}");
        return sb.toString();
    }
    
    private String escapeJson(String str) {
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
    
    // Simple JSON deserialization (basic implementation)
    @SuppressWarnings("unchecked")
    private <T> T fromJson(String json, Class<T> clazz) {
        try {
            if (clazz == String.class) {
                return (T) json.substring(1, json.length() - 1); // Remove quotes
            }
            
            T instance = clazz.getDeclaredConstructor().newInstance();
            
            // Parse JSON object
            json = json.trim();
            if (json.startsWith("{") && json.endsWith("}")) {
                json = json.substring(1, json.length() - 1);
                
                Pattern pattern = Pattern.compile("\"([^\"]+)\"\\s*:\\s*([^,}]+)");
                Matcher matcher = pattern.matcher(json);
                
                while (matcher.find()) {
                    String fieldName = matcher.group(1);
                    String fieldValue = matcher.group(2).trim();
                    
                    try {
                        java.lang.reflect.Field field = clazz.getDeclaredField(fieldName);
                        field.setAccessible(true);
                        
                        Object value = parseValue(fieldValue, field.getType());
                        field.set(instance, value);
                    } catch (NoSuchFieldException e) {
                        // Field not found, skip
                    }
                }
            }
            
            return instance;
        } catch (Exception e) {
            throw new RuntimeException("Error deserializing JSON", e);
        }
    }
    
    @SuppressWarnings("unchecked")
    private <T> List<T> fromJsonList(String json, Class<T> clazz) {
        List<T> list = new ArrayList<>();
        
        json = json.trim();
        if (json.startsWith("[") && json.endsWith("]")) {
            json = json.substring(1, json.length() - 1);
            
            // Simple array parsing - split by objects
            int braceCount = 0;
            StringBuilder current = new StringBuilder();
            
            for (char c : json.toCharArray()) {
                if (c == '{') braceCount++;
                else if (c == '}') braceCount--;
                
                if (c == ',' && braceCount == 0) {
                    if (current.length() > 0) {
                        list.add(fromJson(current.toString().trim(), clazz));
                        current = new StringBuilder();
                    }
                } else {
                    current.append(c);
                }
            }
            
            if (current.length() > 0) {
                list.add(fromJson(current.toString().trim(), clazz));
            }
        }
        
        return list;
    }
    
    private Object parseValue(String value, Class<?> type) {
        value = value.trim();
        
        if (value.equals("null")) return null;
        
        if (type == String.class) {
            if (value.startsWith("\"") && value.endsWith("\"")) {
                return value.substring(1, value.length() - 1);
            }
            return value;
        }
        
        if (type == int.class || type == Integer.class) {
            return Integer.parseInt(value);
        }
        
        if (type == double.class || type == Double.class) {
            return Double.parseDouble(value);
        }
        
        if (type == boolean.class || type == Boolean.class) {
            return Boolean.parseBoolean(value);
        }
        
        return value;
    }
}