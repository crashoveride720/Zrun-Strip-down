package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class pf1 {

    /* JADX INFO: renamed from: d */
    public static final String f54444d;

    /* JADX INFO: renamed from: e */
    public static final String f54445e;

    /* JADX INFO: renamed from: f */
    public static final String f54446f;

    /* JADX INFO: renamed from: a */
    public final int f54447a;

    /* JADX INFO: renamed from: b */
    public final int f54448b;

    /* JADX INFO: renamed from: c */
    public final int f54449c;

    static {
        String str = m93.f52494a;
        f54444d = Integer.toString(0, 36);
        f54445e = Integer.toString(1, 36);
        f54446f = Integer.toString(2, 36);
    }

    public pf1(int i10, int i11, int i12) {
        this.f54447a = i10;
        this.f54448b = i11;
        this.f54449c = i12;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m54249a() {
        Bundle bundle = new Bundle();
        bundle.putInt(f54444d, this.f54447a);
        bundle.putInt(f54445e, this.f54448b);
        bundle.putInt(f54446f, this.f54449c);
        return bundle;
    }
}
