package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.jt */
/* JADX INFO: loaded from: classes.dex */
public class C3251jt {

    /* JADX INFO: renamed from: AI */
    private String f15425AI;

    /* JADX INFO: renamed from: cj */
    private int f15426cj;

    /* JADX INFO: renamed from: ck */
    private int f15427ck;
    private int mCacheSize = 5;

    /* JADX INFO: renamed from: vZ */
    private int f15428vZ;

    /* JADX INFO: renamed from: wa */
    private int f15429wa;

    /* JADX INFO: renamed from: H */
    public void m14326H(int i10) {
        this.f15428vZ = i10;
    }

    /* JADX INFO: renamed from: I */
    public void m14327I(int i10) {
        this.f15429wa = i10;
    }

    /* JADX INFO: renamed from: bT */
    public void m14328bT(String str) {
        this.f15425AI = str;
    }

    /* JADX INFO: renamed from: gA */
    public int m14329gA() {
        return this.f15429wa;
    }

    public int getCacheSize() {
        return this.mCacheSize;
    }

    public int getTargetHeight() {
        return this.f15427ck;
    }

    public int getTargetWidth() {
        return this.f15426cj;
    }

    /* JADX INFO: renamed from: gp */
    public String m14330gp() {
        return this.f15425AI;
    }

    /* JADX INFO: renamed from: gz */
    public int m14331gz() {
        return this.f15428vZ;
    }

    public void setTargetHeight(int i10) {
        this.f15427ck = i10;
    }

    public void setTargetWidth(int i10) {
        this.f15426cj = i10;
    }
}
