package com.example.myapplication;

public class MyData {

    private String mTitle;
    private String mSubtitle;
    private int mImageResource;

    public MyData(String title, String subtitle, int imageResource) {
        mTitle = title;
        mSubtitle = subtitle;
        mImageResource = imageResource;
    }

    public String getTitle() {
        return mTitle;
    }

    public String getSubtitle() {
        return mSubtitle;
    }

    public int getImageResource() {
        return mImageResource;
    }
}
