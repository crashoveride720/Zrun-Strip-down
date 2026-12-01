package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class w84 extends y84 {
    public w84() {
        super(null);
    }

    /* JADX INFO: renamed from: j */
    public static final y84 m57281j(int i10) {
        if (i10 < 0) {
            return y84.f60153b;
        }
        return i10 > 0 ? y84.f60154c : y84.f60152a;
    }

    @Override // com.google.android.gms.internal.ads.y84
    /* JADX INFO: renamed from: a */
    public final y84 mo57282a(Object obj, Object obj2, Comparator comparator) {
        return m57281j(comparator.compare(obj, obj2));
    }

    @Override // com.google.android.gms.internal.ads.y84
    /* JADX INFO: renamed from: b */
    public final y84 mo57283b(int i10, int i11) {
        return m57281j(Integer.compare(i10, i11));
    }

    @Override // com.google.android.gms.internal.ads.y84
    /* JADX INFO: renamed from: c */
    public final y84 mo57284c(boolean z10, boolean z11) {
        return m57281j(Boolean.compare(z11, z10));
    }

    @Override // com.google.android.gms.internal.ads.y84
    /* JADX INFO: renamed from: d */
    public final y84 mo57285d(boolean z10, boolean z11) {
        return m57281j(Boolean.compare(z10, z11));
    }

    @Override // com.google.android.gms.internal.ads.y84
    /* JADX INFO: renamed from: e */
    public final int mo57286e() {
        return 0;
    }
}
