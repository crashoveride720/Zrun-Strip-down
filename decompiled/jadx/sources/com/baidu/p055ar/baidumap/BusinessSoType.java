package com.baidu.p055ar.baidumap;

/* JADX INFO: loaded from: classes.dex */
public enum BusinessSoType {
    engine("main"),
    eglCore("egl_core"),
    localRecognize("local_recognize"),
    cloudRecognize("cloud_recognize");


    /* JADX INFO: renamed from: lu */
    private final String f14187lu;

    BusinessSoType(String str) {
        this.f14187lu = str;
    }

    public String getBusiness() {
        String str = this.f14187lu;
        return str == null ? "" : str;
    }
}
