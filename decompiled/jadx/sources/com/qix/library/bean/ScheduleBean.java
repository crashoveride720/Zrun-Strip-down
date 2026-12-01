package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class ScheduleBean {
    private long time;
    private String title;

    public long getTime() {
        return this.time;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "ScheduleBean{time=" + this.time + ", title='" + this.title + "'}";
    }
}
