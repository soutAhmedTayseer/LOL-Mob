package com.example.recyclerviewapp;

import java.util.List;

public class Champion {
    public String id;

    public String name;
    public String title;
    public String blurb;
    public List<String> tags;
    public ImageInfo image;

    public static class ImageInfo {
        public String full;
    }
}
