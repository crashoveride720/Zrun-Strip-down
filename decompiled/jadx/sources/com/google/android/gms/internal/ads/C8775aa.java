package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.aa */
/* JADX INFO: loaded from: classes4.dex */
public final class C8775aa extends C9594w9 {

    /* JADX INFO: renamed from: b */
    public final String f42645b;

    /* JADX INFO: renamed from: c */
    public final byte[] f42646c;

    public C8775aa(String str, byte[] bArr) {
        super(PrivFrame.f41884ID);
        this.f42645b = str;
        this.f42646c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8775aa.class == obj.getClass()) {
            C8775aa c8775aa = (C8775aa) obj;
            if (Objects.equals(this.f42645b, c8775aa.f42645b) && Arrays.equals(this.f42646c, c8775aa.f42646c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f42645b.hashCode() + 527) * 31) + Arrays.hashCode(this.f42646c);
    }

    @Override // com.google.android.gms.internal.ads.C9594w9
    public final String toString() {
        String str = this.f58970a;
        int length = String.valueOf(str).length();
        String str2 = this.f42645b;
        StringBuilder sb2 = new StringBuilder(length + 8 + str2.length());
        sb2.append(str);
        sb2.append(": owner=");
        sb2.append(str2);
        return sb2.toString();
    }
}
