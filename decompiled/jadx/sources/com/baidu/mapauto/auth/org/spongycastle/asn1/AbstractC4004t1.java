package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.InputStream;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.t1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4004t1 extends InputStream {

    /* JADX INFO: renamed from: a */
    public final InputStream f20040a;

    /* JADX INFO: renamed from: b */
    public int f20041b;

    public AbstractC4004t1(int i10, InputStream inputStream) {
        this.f20040a = inputStream;
        this.f20041b = i10;
    }

    /* JADX INFO: renamed from: a */
    public int mo17339a() {
        return this.f20041b;
    }

    /* JADX INFO: renamed from: b */
    public final void m17354b() {
        InputStream inputStream = this.f20040a;
        if (inputStream instanceof C3995q1) {
            C3995q1 c3995q1 = (C3995q1) inputStream;
            c3995q1.f20031f = true;
            c3995q1.m17348c();
        }
    }
}
