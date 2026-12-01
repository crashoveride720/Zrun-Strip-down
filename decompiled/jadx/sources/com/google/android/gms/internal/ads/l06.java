package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class l06 extends vx5 {

    /* JADX INFO: renamed from: c */
    public final C9332p9 f51775c;

    public l06(AbstractC9653xv abstractC9653xv, C9332p9 c9332p9) {
        super(abstractC9653xv);
        this.f51775c = c9332p9;
    }

    /* JADX INFO: renamed from: p */
    public static l06 m52112p(AbstractC9653xv abstractC9653xv, C9332p9 c9332p9) {
        return abstractC9653xv instanceof l06 ? new l06(((l06) abstractC9653xv).f58804b, c9332p9) : new l06(abstractC9653xv, c9332p9);
    }

    @Override // com.google.android.gms.internal.ads.vx5, com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: b */
    public final C9615wu mo47403b(int i10, C9615wu c9615wu, long j10) {
        this.f58804b.mo47403b(i10, c9615wu, j10);
        C9332p9 c9332p9 = this.f51775c;
        c9615wu.f59355c = c9332p9;
        C9216m5 c9216m5 = c9332p9.f54286b;
        c9615wu.f59354b = null;
        return c9615wu;
    }
}
