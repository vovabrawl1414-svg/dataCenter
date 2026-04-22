package com.vovan.data;

public class Report {
    private int id;
    private String name;
    private String text;
    private String time;

    public Report(int id, String name, String text, String time) {
        this.id = id;
        this.name = name;
        this.text = text;
        this.time = time;
    }

    // Геттеры (обязательно!)
    public int getId() { return id; }
    public String getName() { return name; }
    public String getText() { return text; }
    public String getTime() { return time; }
}