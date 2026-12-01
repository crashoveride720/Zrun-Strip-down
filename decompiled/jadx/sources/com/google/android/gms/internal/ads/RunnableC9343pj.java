package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.pj */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9343pj implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC8971fk f54524a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9380qj f54525b;

    public RunnableC9343pj(C9380qj c9380qj, AbstractC8971fk abstractC8971fk) {
        this.f54524a = abstractC8971fk;
        Objects.requireNonNull(c9380qj);
        this.f54525b = c9380qj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f54525b.m54715b().put(this.f54524a);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
