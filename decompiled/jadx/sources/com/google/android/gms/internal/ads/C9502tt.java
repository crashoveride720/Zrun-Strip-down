package com.google.android.gms.internal.ads;

import android.app.AppOpsManager$OnOpActiveChangedListener;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.tt */
/* JADX INFO: loaded from: classes4.dex */
public final class C9502tt implements AppOpsManager$OnOpActiveChangedListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9614wt f57370a;

    public C9502tt(C9614wt c9614wt) {
        Objects.requireNonNull(c9614wt);
        this.f57370a = c9614wt;
    }

    public final void onOpActiveChanged(String str, int i10, String str2, boolean z10) {
        C9614wt c9614wt = this.f57370a;
        if (z10) {
            c9614wt.m57587e(System.currentTimeMillis());
            c9614wt.m57590h(true);
            return;
        }
        long jM57588f = c9614wt.m57588f();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jM57588f > 0 && jCurrentTimeMillis >= c9614wt.m57588f()) {
            c9614wt.m57589g(jCurrentTimeMillis - c9614wt.m57588f());
        }
        c9614wt.m57590h(false);
    }
}
