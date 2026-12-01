package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class qg1 {

    /* JADX INFO: renamed from: b */
    public static final String f54974b;

    /* JADX INFO: renamed from: a */
    public final String f54975a;

    static {
        String str = m93.f52494a;
        f54974b = Integer.toString(0, 36);
    }

    public qg1(String str) {
        this.f54975a = str;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m54693a() {
        Bundle bundle = new Bundle();
        bundle.putString(f54974b, this.f54975a);
        return bundle;
    }
}
