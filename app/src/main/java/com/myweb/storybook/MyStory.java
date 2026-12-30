package com.myweb.storybook;

public class MyStory {

    private int imageRes;
    private String title;
    private String author;
    private Class<?> activityClass;

    public MyStory(int imageRes, String title, String author, Class<?> activityClass) {
        this.imageRes = imageRes;
        this.title = title;
        this.author = author;
        this.activityClass = activityClass;
    }

    public int getImageRes() { return imageRes; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public Class<?> getActivityClass() { return activityClass; }

}
