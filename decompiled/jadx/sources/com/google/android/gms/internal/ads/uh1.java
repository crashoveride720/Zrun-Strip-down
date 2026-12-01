package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public final class uh1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final WeakReference f57949a;

    @Override // java.lang.Runnable
    public final void run() {
        vh1 vh1Var = (vh1) this.f57949a.get();
        if (vh1Var != null) {
            vh1Var.m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.qh1
                @Override // com.google.android.gms.internal.ads.tk1
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46264a(Object obj) throws ExecutionException, InterruptedException {
                    ((ph1) obj).mo54265P();
                }
            });
        }
    }
}
