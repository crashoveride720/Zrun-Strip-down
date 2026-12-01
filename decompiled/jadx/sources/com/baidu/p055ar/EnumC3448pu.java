package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.pu */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3448pu {
    ERROR(40, "ERROR"),
    WARN(30, "WARN"),
    INFO(20, "INFO"),
    DEBUG(10, "DEBUG"),
    TRACE(0, "TRACE");


    /* JADX INFO: renamed from: Kh */
    private int f15983Kh;

    /* JADX INFO: renamed from: Ki */
    private String f15984Ki;

    EnumC3448pu(int i10, String str) {
        this.f15983Kh = i10;
        this.f15984Ki = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f15984Ki;
    }
}
