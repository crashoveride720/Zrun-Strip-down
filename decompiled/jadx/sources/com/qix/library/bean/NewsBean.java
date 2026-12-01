package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class NewsBean {
    private String content;
    private String title;
    private int type;

    public String getContent() {
        return this.content;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    public String toString() {
        return "NewsBean{type=" + this.type + ", title='" + this.title + "', content='" + this.content + "'}";
    }
}
