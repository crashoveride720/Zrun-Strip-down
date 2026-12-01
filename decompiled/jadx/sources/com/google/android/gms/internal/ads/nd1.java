package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class nd1 {

    /* JADX INFO: renamed from: c */
    public static final String f53257c;

    /* JADX INFO: renamed from: d */
    public static final String f53258d;

    /* JADX INFO: renamed from: a */
    public final String f53259a;

    /* JADX INFO: renamed from: b */
    public final int f53260b;

    static {
        String str = m93.f52494a;
        f53257c = Integer.toString(0, 36);
        f53258d = Integer.toString(1, 36);
    }

    public nd1(String str, int i10) {
        this.f53259a = str;
        this.f53260b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m53393a() {
        Bundle bundle = new Bundle();
        bundle.putString(f53257c, this.f53259a);
        bundle.putInt(f53258d, this.f53260b);
        return bundle;
    }
}
