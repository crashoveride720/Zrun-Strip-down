package com.baidu.p055ar;

import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.ar.do */
/* JADX INFO: loaded from: classes.dex */
public class C3073do {

    /* JADX INFO: renamed from: pA */
    private HashMap<String, Double> f14676pA;

    /* JADX INFO: renamed from: px */
    private boolean f14677px;

    /* JADX INFO: renamed from: py */
    private byte[] f14678py;

    /* JADX INFO: renamed from: pz */
    private String f14679pz;

    public C3073do(byte[] bArr, HashMap<String, Double> map, boolean z10) {
        this.f14678py = bArr;
        this.f14676pA = map;
        this.f14677px = z10;
    }

    /* JADX INFO: renamed from: ac */
    public void m13508ac(String str) {
        this.f14679pz = str;
    }

    /* JADX INFO: renamed from: cV */
    public byte[] m13509cV() {
        return this.f14678py;
    }

    /* JADX INFO: renamed from: cW */
    public String m13510cW() {
        return this.f14679pz;
    }

    /* JADX INFO: renamed from: cX */
    public HashMap<String, Double> m13511cX() {
        return this.f14676pA;
    }

    public boolean isLast() {
        return this.f14677px;
    }

    public C3073do() {
    }
}
