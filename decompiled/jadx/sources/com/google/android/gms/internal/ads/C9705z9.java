package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.z9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9705z9 extends C9594w9 {

    /* JADX INFO: renamed from: b */
    public final int f60916b;

    /* JADX INFO: renamed from: c */
    public final int f60917c;

    /* JADX INFO: renamed from: d */
    public final int f60918d;

    /* JADX INFO: renamed from: e */
    public final int[] f60919e;

    /* JADX INFO: renamed from: f */
    public final int[] f60920f;

    public C9705z9(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super(MlltFrame.f41883ID);
        this.f60916b = i10;
        this.f60917c = i11;
        this.f60918d = i12;
        this.f60919e = iArr;
        this.f60920f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9705z9.class == obj.getClass()) {
            C9705z9 c9705z9 = (C9705z9) obj;
            if (this.f60916b == c9705z9.f60916b && this.f60917c == c9705z9.f60917c && this.f60918d == c9705z9.f60918d && Arrays.equals(this.f60919e, c9705z9.f60919e) && Arrays.equals(this.f60920f, c9705z9.f60920f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f60916b + 527) * 31) + this.f60917c) * 31) + this.f60918d) * 31) + Arrays.hashCode(this.f60919e)) * 31) + Arrays.hashCode(this.f60920f);
    }
}
