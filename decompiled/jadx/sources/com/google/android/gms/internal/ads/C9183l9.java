package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.l9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9183l9 extends C9594w9 {

    /* JADX INFO: renamed from: b */
    public final String f51889b;

    /* JADX INFO: renamed from: c */
    public final String f51890c;

    /* JADX INFO: renamed from: d */
    public final int f51891d;

    /* JADX INFO: renamed from: e */
    public final byte[] f51892e;

    public C9183l9(String str, String str2, int i10, byte[] bArr) {
        super(ApicFrame.f41876ID);
        this.f51889b = str;
        this.f51890c = str2;
        this.f51891d = i10;
        this.f51892e = bArr;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9486td
    /* JADX INFO: renamed from: a */
    public final void mo46891a(C9409rb c9409rb) {
        c9409rb.m55035E(this.f51892e, this.f51891d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9183l9.class == obj.getClass()) {
            C9183l9 c9183l9 = (C9183l9) obj;
            if (this.f51891d == c9183l9.f51891d && Objects.equals(this.f51889b, c9183l9.f51889b) && Objects.equals(this.f51890c, c9183l9.f51890c) && Arrays.equals(this.f51892e, c9183l9.f51892e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f51889b;
        int iHashCode = str != null ? str.hashCode() : 0;
        int i10 = this.f51891d;
        String str2 = this.f51890c;
        return ((((((i10 + 527) * 31) + iHashCode) * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f51892e);
    }

    @Override // com.google.android.gms.internal.ads.C9594w9
    public final String toString() {
        String str = this.f58970a;
        int length = String.valueOf(str).length();
        String str2 = this.f51889b;
        int length2 = String.valueOf(str2).length();
        String str3 = this.f51890c;
        StringBuilder sb2 = new StringBuilder(length + 11 + length2 + 14 + String.valueOf(str3).length());
        sb2.append(str);
        sb2.append(": mimeType=");
        sb2.append(str2);
        sb2.append(", description=");
        sb2.append(str3);
        return sb2.toString();
    }
}
