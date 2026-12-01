package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.v */
/* JADX INFO: loaded from: classes4.dex */
public final class C9546v extends AbstractC8876d0 implements Comparable {

    /* JADX INFO: renamed from: e */
    public final int f58258e;

    /* JADX INFO: renamed from: f */
    public final int f58259f;

    public C9546v(int i10, C9691yw c9691yw, int i11, C9658y c9658y, int i12) {
        super(i10, c9691yw, i11);
        this.f58258e = kn5.m51867r(i12, c9658y.f60016U) ? 1 : 0;
        this.f58259f = this.f45636d.m52487c();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8876d0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo45881a(AbstractC8876d0 abstractC8876d0) {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C9546v c9546v) {
        return Integer.compare(this.f58259f, c9546v.f58259f);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8876d0
    /* JADX INFO: renamed from: k */
    public final int mo45883k() {
        return this.f58258e;
    }
}
