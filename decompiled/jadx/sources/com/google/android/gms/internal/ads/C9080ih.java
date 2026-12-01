package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ih */
/* JADX INFO: loaded from: classes4.dex */
public final class C9080ih extends C9254n5 {
    public C9080ih(k63 k63Var, long j10, long j11) {
        super(new C9031h5(), new C9043hh(k63Var, null), j10, 0L, j10 + 1, 0L, j11, 188L, 1000);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m50736h(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}
