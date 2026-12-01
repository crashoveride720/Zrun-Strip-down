package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class vy4 extends IOException {

    /* JADX INFO: renamed from: a */
    public final int f58814a;

    public vy4(int i10) {
        this.f58814a = i10;
    }

    public vy4(String str, int i10) {
        super(str);
        this.f58814a = i10;
    }

    public vy4(String str, Throwable th2, int i10) {
        super(str, th2);
        this.f58814a = i10;
    }

    public vy4(Throwable th2, int i10) {
        super(th2);
        this.f58814a = i10;
    }
}
