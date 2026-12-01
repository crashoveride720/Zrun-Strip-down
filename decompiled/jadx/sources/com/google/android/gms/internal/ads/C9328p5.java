package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.p5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9328p5 implements InterfaceC8920e7 {

    /* JADX INFO: renamed from: a */
    public final int f54216a;

    /* JADX INFO: renamed from: b */
    public final int[] f54217b;

    /* JADX INFO: renamed from: c */
    public final long[] f54218c;

    /* JADX INFO: renamed from: d */
    public final long[] f54219d;

    /* JADX INFO: renamed from: e */
    public final long[] f54220e;

    /* JADX INFO: renamed from: f */
    public final long f54221f;

    public C9328p5(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f54217b = iArr;
        this.f54218c = jArr;
        this.f54219d = jArr2;
        this.f54220e = jArr3;
        int length = iArr.length;
        this.f54216a = length;
        if (length <= 0) {
            this.f54221f = 0L;
        } else {
            int i10 = length - 1;
            this.f54221f = jArr2[i10] + jArr3[i10];
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        long[] jArr = this.f54220e;
        int iM52694O = m93.m52694O(jArr, j10, true, true);
        long j11 = jArr[iM52694O];
        long[] jArr2 = this.f54218c;
        C8958f7 c8958f7 = new C8958f7(j11, jArr2[iM52694O]);
        if (c8958f7.f47380a >= j10 || iM52694O == this.f54216a - 1) {
            return new C8846c7(c8958f7, c8958f7);
        }
        int i10 = iM52694O + 1;
        return new C8846c7(c8958f7, new C8958f7(jArr[i10], jArr2[i10]));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f54221f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return true;
    }

    public final String toString() {
        long[] jArr = this.f54219d;
        long[] jArr2 = this.f54220e;
        long[] jArr3 = this.f54218c;
        String string = Arrays.toString(this.f54217b);
        String string2 = Arrays.toString(jArr3);
        String string3 = Arrays.toString(jArr2);
        String string4 = Arrays.toString(jArr);
        int i10 = this.f54216a;
        int length = String.valueOf(i10).length();
        int length2 = String.valueOf(string).length();
        int length3 = String.valueOf(string2).length();
        StringBuilder sb2 = new StringBuilder(length + 26 + length2 + 10 + length3 + 9 + String.valueOf(string3).length() + 14 + String.valueOf(string4).length() + 1);
        sb2.append("ChunkIndex(length=");
        sb2.append(i10);
        sb2.append(", sizes=");
        sb2.append(string);
        sb2.append(", offsets=");
        sb2.append(string2);
        sb2.append(", timeUs=");
        sb2.append(string3);
        sb2.append(", durationsUs=");
        sb2.append(string4);
        sb2.append(")");
        return sb2.toString();
    }
}
