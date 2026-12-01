package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes2.dex */
public class MapCustomStyleOptions {

    /* JADX INFO: renamed from: a */
    private String f18539a;

    /* JADX INFO: renamed from: b */
    private String f18540b;

    public MapCustomStyleOptions customStyleId(String str) {
        this.f18540b = str;
        return this;
    }

    public String getCustomMapStyleId() {
        return this.f18540b;
    }

    public String getLocalCustomStyleFilePath() {
        return this.f18539a;
    }

    public MapCustomStyleOptions localCustomStylePath(String str) {
        this.f18539a = str;
        return this;
    }
}
