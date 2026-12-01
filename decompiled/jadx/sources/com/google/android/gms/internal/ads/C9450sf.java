package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.sf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9450sf implements Comparable {

    /* JADX INFO: renamed from: a */
    public final int f56406a;

    /* JADX INFO: renamed from: b */
    public final C9264nf f56407b;

    public C9450sf(int i10, C9264nf c9264nf) {
        this.f56406a = i10;
        this.f56407b = c9264nf;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Integer.compare(this.f56406a, ((C9450sf) obj).f56406a);
    }
}
