package com.example.javaweek10;

public class Movie {
    private String title;
    private Integer year;
    private String genre;
    private String posterResource;

    public Movie(String title, Integer year, String genre, String posterResource) {
        this.title = (title == null || title.isEmpty()) ? "Unknown Title" : title;
        this.year = (year == null) ? 0 : year;
        this.genre = (genre == null || genre.isEmpty()) ? "Unknown Genre" : genre;
        this.posterResource = (posterResource == null) ? "placeholder" : posterResource;
    }

    public String getTitle() { return title; }
    public Integer getYear() { return year; }
    public String getGenre() { return genre; }
    public String getPosterResource() { return posterResource; }
}
