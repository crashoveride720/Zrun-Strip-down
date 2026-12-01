package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ck */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC8859ck implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f45384a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f45385b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC8971fk f45386c;

    public RunnableC8859ck(AbstractC8971fk abstractC8971fk, String str, long j10) {
        this.f45384a = str;
        this.f45385b = j10;
        Objects.requireNonNull(abstractC8971fk);
        this.f45386c = abstractC8971fk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC8971fk abstractC8971fk = this.f45386c;
        abstractC8971fk.m49300A().m54718a(this.f45384a, this.f45385b);
        abstractC8971fk.m49300A().m54719b(abstractC8971fk.toString());
    }
}
