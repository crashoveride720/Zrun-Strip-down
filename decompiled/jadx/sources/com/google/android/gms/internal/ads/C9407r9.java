package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.r9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9407r9 extends C9594w9 {

    /* JADX INFO: renamed from: b */
    public final String f55398b;

    /* JADX INFO: renamed from: c */
    public final String f55399c;

    /* JADX INFO: renamed from: d */
    public final String f55400d;

    /* JADX INFO: renamed from: e */
    public final byte[] f55401e;

    public C9407r9(String str, String str2, String str3, byte[] bArr) {
        super(GeobFrame.f41880ID);
        this.f55398b = str;
        this.f55399c = str2;
        this.f55400d = str3;
        this.f55401e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9407r9.class == obj.getClass()) {
            C9407r9 c9407r9 = (C9407r9) obj;
            if (Objects.equals(this.f55398b, c9407r9.f55398b) && Objects.equals(this.f55399c, c9407r9.f55399c) && Objects.equals(this.f55400d, c9407r9.f55400d) && Arrays.equals(this.f55401e, c9407r9.f55401e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f55398b;
        return (((((((str != null ? str.hashCode() : 0) + 527) * 31) + this.f55399c.hashCode()) * 31) + this.f55400d.hashCode()) * 31) + Arrays.hashCode(this.f55401e);
    }

    @Override // com.google.android.gms.internal.ads.C9594w9
    public final String toString() {
        String str = this.f58970a;
        int length = String.valueOf(str).length();
        String str2 = this.f55398b;
        int length2 = String.valueOf(str2).length();
        String str3 = this.f55399c;
        int length3 = length + 11 + length2 + 11 + str3.length();
        String str4 = this.f55400d;
        StringBuilder sb2 = new StringBuilder(length3 + 14 + str4.length());
        sb2.append(str);
        sb2.append(": mimeType=");
        sb2.append(str2);
        sb2.append(", filename=");
        sb2.append(str3);
        sb2.append(", description=");
        sb2.append(str4);
        return sb2.toString();
    }
}
