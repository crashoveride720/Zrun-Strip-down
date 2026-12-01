package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class th1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final WeakReference f57019a;

    @Override // java.lang.Runnable
    public final void run() {
        vh1 vh1Var = (vh1) this.f57019a.get();
        if (vh1Var != null) {
            vh1Var.m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.sh1
                @Override // com.google.android.gms.internal.ads.tk1
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46264a(Object obj) {
                    ((ph1) obj).mo54266r();
                }
            });
        }
    }
}
