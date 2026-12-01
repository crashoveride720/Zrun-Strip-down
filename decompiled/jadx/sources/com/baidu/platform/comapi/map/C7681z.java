package com.baidu.platform.comapi.map;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.z */
/* JADX INFO: loaded from: classes3.dex */
public class C7681z {

    /* JADX INFO: renamed from: a */
    private int f37212a;

    /* JADX INFO: renamed from: b */
    private int f37213b;

    /* JADX INFO: renamed from: c */
    private int f37214c;

    /* JADX INFO: renamed from: d */
    private int f37215d;

    /* JADX INFO: renamed from: c */
    public static int m40930c(int i10) {
        return ((i10 & 16711680) >> 16) | ((-16777216) & i10) | ((i10 & 255) << 16) | (65280 & i10);
    }

    /* JADX INFO: renamed from: a */
    public C7681z m40932a(int i10) {
        this.f37212a = i10;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C7681z m40934b(int i10) {
        this.f37213b = i10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public int m40936d() {
        return this.f37213b;
    }

    public String toString() {
        return "Style: color:" + Integer.toHexString(this.f37212a) + " width:" + this.f37213b + " fillcolor:" + Integer.toHexString(this.f37214c);
    }

    /* JADX INFO: renamed from: a */
    public int m40931a() {
        return this.f37212a;
    }

    /* JADX INFO: renamed from: b */
    public int m40933b() {
        return this.f37214c;
    }

    /* JADX INFO: renamed from: c */
    public int m40935c() {
        return this.f37215d;
    }
}
