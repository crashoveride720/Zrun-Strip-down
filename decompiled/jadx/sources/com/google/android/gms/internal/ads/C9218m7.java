package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.m7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9218m7 {

    /* JADX INFO: renamed from: a */
    public final int f52467a;

    /* JADX INFO: renamed from: b */
    public final byte[] f52468b;

    /* JADX INFO: renamed from: c */
    public final int f52469c;

    /* JADX INFO: renamed from: d */
    public final int f52470d;

    public C9218m7(int i10, byte[] bArr, int i11, int i12) {
        this.f52467a = i10;
        this.f52468b = bArr;
        this.f52469c = i11;
        this.f52470d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9218m7.class == obj.getClass()) {
            C9218m7 c9218m7 = (C9218m7) obj;
            if (this.f52467a == c9218m7.f52467a && this.f52469c == c9218m7.f52469c && this.f52470d == c9218m7.f52470d && Arrays.equals(this.f52468b, c9218m7.f52468b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f52467a * 31) + Arrays.hashCode(this.f52468b)) * 31) + this.f52469c) * 31) + this.f52470d;
    }
}
