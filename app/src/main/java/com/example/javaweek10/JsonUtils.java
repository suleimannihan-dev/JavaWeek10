package com.example.javaweek10;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {
    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> movieList = new ArrayList<>();
        try {
            // Opening the local JSON file
            InputStream is = context.getAssets().open("movies.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);

            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                try {
                    JSONObject obj = jsonArray.getJSONObject(i);

                    // Parsing and validating fields
                    String title = obj.isNull("title") ? null : obj.optString("title", null);

                    String yearStr = obj.optString("year", "0");
                    Integer year;
                    try {
                        // Handles integer, string, and floating point formats
                        year = (int) Double.parseDouble(yearStr);
                    } catch (NumberFormatException e) {
                        year = -1;
                    }

                    String genre = obj.isNull("genre") ? null : obj.optString("genre", null);
                    String poster = obj.isNull("poster") ? null : obj.optString("poster", null);

                    // Adding validated Movie object
                    if (obj.length() > 0) {
                        movieList.add(new Movie(title, year, genre, poster));
                    }
                } catch (Exception e) {
                    handleJsonException(e); // Handling invalid data formats
                }
            }
        } catch (Exception e) {
            handleJsonException(e); // Handling file not found or IO errors
        }
        return movieList;
    }

    private static void handleJsonException(Exception e) {
        e.printStackTrace(); // Basic error handling
    }
}