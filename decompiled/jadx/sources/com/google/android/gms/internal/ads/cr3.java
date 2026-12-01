package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class cr3 implements Comparable {

    /* JADX INFO: renamed from: a */
    public final Runnable f45467a;

    /* JADX INFO: renamed from: b */
    public final long f45468b;

    public cr3(Runnable runnable, long j10) {
        this.f45467a = runnable;
        this.f45468b = j10;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.compare(this.f45468b, ((cr3) obj).f45468b);
    }
}
