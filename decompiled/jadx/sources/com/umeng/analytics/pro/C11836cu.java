package com.umeng.analytics.pro;

import java.io.Serializable;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cu */
/* JADX INFO: loaded from: classes3.dex */
public class C11836cu implements Serializable {

    /* JADX INFO: renamed from: a */
    private final boolean f67256a;

    /* JADX INFO: renamed from: b */
    public final byte f67257b;

    /* JADX INFO: renamed from: c */
    private final String f67258c;

    /* JADX INFO: renamed from: d */
    private final boolean f67259d;

    public C11836cu(byte b10, boolean z10) {
        this.f67257b = b10;
        this.f67256a = false;
        this.f67258c = null;
        this.f67259d = z10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m64936a() {
        return this.f67256a;
    }

    /* JADX INFO: renamed from: b */
    public String m64937b() {
        return this.f67258c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m64938c() {
        return this.f67257b == 12;
    }

    /* JADX INFO: renamed from: d */
    public boolean m64939d() {
        byte b10 = this.f67257b;
        return b10 == 15 || b10 == 13 || b10 == 14;
    }

    /* JADX INFO: renamed from: e */
    public boolean m64940e() {
        return this.f67259d;
    }

    public C11836cu(byte b10) {
        this(b10, false);
    }

    public C11836cu(byte b10, String str) {
        this.f67257b = b10;
        this.f67256a = true;
        this.f67258c = str;
        this.f67259d = false;
    }
}
