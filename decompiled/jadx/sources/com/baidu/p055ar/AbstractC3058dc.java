package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.dc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3058dc {

    /* JADX INFO: renamed from: aj */
    private String f14610aj;
    private long mTimestamp;

    /* JADX INFO: renamed from: oy */
    private Object f14611oy = null;

    /* JADX INFO: renamed from: oz */
    private long f14612oz = 0;

    /* JADX INFO: renamed from: Z */
    public void m13429Z(String str) {
        this.f14610aj = str;
    }

    /* JADX INFO: renamed from: cN */
    public String m13430cN() {
        return this.f14610aj;
    }

    /* JADX INFO: renamed from: cO */
    public long m13431cO() {
        return this.f14612oz;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public void setTimestamp(long j10) {
        this.mTimestamp = j10;
    }
}
