package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bc */
/* JADX INFO: loaded from: classes4.dex */
public final class C8815bc implements InterfaceC8920e7 {

    /* JADX INFO: renamed from: a */
    public final SparseArray f44390a;

    /* JADX INFO: renamed from: b */
    public final SparseArray f44391b;

    /* JADX INFO: renamed from: c */
    public final long f44392c;

    /* JADX INFO: renamed from: d */
    public final long f44393d;

    /* JADX INFO: renamed from: e */
    public final int f44394e;

    public /* synthetic */ C8815bc(SparseArray sparseArray, SparseArray sparseArray2, long j10, long j11, int i10, byte[] bArr) {
        this.f44390a = sparseArray;
        this.f44391b = sparseArray2;
        this.f44392c = j10;
        this.f44393d = j11;
        this.f44394e = i10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        SparseArray sparseArray = this.f44390a;
        int i10 = this.f44394e;
        long[] jArr = (long[]) sparseArray.get(i10);
        SparseArray sparseArray2 = this.f44391b;
        long[] jArr2 = (long[]) sparseArray2.get(i10);
        if (jArr == null || jArr2 == null) {
            jArr = (long[]) sparseArray.get(i10);
            jArr2 = (long[]) sparseArray2.get(i10);
            if (jArr == null || jArr2 == null) {
                jArr = (long[]) sparseArray.valueAt(0);
                jArr2 = (long[]) sparseArray2.valueAt(0);
            }
        }
        if (jArr.length == 0 || j10 < jArr[0]) {
            C8958f7 c8958f7 = new C8958f7(0L, this.f44393d);
            return new C8846c7(c8958f7, c8958f7);
        }
        int iM52694O = m93.m52694O(jArr, j10, true, true);
        C8958f7 c8958f8 = new C8958f7(jArr[iM52694O], jArr2[iM52694O]);
        return new C8846c7(c8958f8, c8958f8);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f44392c;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return true;
    }
}
