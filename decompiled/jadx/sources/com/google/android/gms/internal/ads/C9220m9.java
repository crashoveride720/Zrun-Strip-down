package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.m9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9220m9 extends C9594w9 {

    /* JADX INFO: renamed from: b */
    public final byte[] f52491b;

    public C9220m9(String str, byte[] bArr) {
        super(str);
        this.f52491b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9220m9.class == obj.getClass()) {
            C9220m9 c9220m9 = (C9220m9) obj;
            if (this.f58970a.equals(c9220m9.f58970a) && Arrays.equals(this.f52491b, c9220m9.f52491b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f58970a.hashCode() + 527) * 31) + Arrays.hashCode(this.f52491b);
    }
}
