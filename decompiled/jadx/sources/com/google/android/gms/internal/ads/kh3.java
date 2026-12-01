package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.view.View;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class kh3 extends nh3 {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    public static final kh3 f51416d = new kh3();

    /* JADX INFO: renamed from: j */
    public static kh3 m51806j() {
        return f51416d;
    }

    @Override // com.google.android.gms.internal.ads.nh3
    /* JADX INFO: renamed from: b */
    public final boolean mo51807b() {
        Iterator it = lh3.m52285a().m52290f().iterator();
        while (it.hasNext()) {
            View viewM48210i = ((dg3) it.next()).m48210i();
            if (viewM48210i != null && viewM48210i.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.nh3
    /* JADX INFO: renamed from: c */
    public final void mo51808c(boolean z10) {
        Iterator it = lh3.m52285a().m52289e().iterator();
        while (it.hasNext()) {
            ((dg3) it.next()).m48208g().m49274f(z10);
        }
    }
}
