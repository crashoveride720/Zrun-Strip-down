package com.jieli.jl_rcsp.model.device;

/* JADX INFO: loaded from: classes4.dex */
public class MusicNameInfo {
    private int cluster;
    private String name;

    public MusicNameInfo(int i10, String str) {
        setCluster(i10);
        setName(str);
    }

    public int getCluster() {
        return this.cluster;
    }

    public String getName() {
        return this.name;
    }

    public void setCluster(int i10) {
        this.cluster = i10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        return "MusicNameInfo{cluster=" + this.cluster + ", name='" + this.name + "'}";
    }

    public MusicNameInfo() {
    }
}
