package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a65 {

    /* JADX INFO: renamed from: a */
    public final byte[] f42604a;

    public a65(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f42604a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i11);
    }

    /* JADX INFO: renamed from: a */
    public static a65 m46047a(byte[] bArr) {
        if (bArr != null) {
            return m46048b(bArr, 0, bArr.length);
        }
        C3582i.m15514a("data must be non-null");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static a65 m46048b(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            C3582i.m15514a("data must be non-null");
            return null;
        }
        int length = bArr.length;
        if (i11 > length) {
            i11 = length;
        }
        return new a65(bArr, 0, i11);
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m46049c() {
        byte[] bArr = this.f42604a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    public final int m46050d() {
        return this.f42604a.length;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a65) {
            return Arrays.equals(((a65) obj).f42604a, this.f42604a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f42604a);
    }

    public final String toString() {
        byte[] bArr = this.f42604a;
        int length = bArr.length;
        StringBuilder sb2 = new StringBuilder(length + length);
        for (byte b10 : bArr) {
            sb2.append("0123456789abcdef".charAt((b10 & 255) >> 4));
            sb2.append("0123456789abcdef".charAt(b10 & 15));
        }
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder(string.length() + 7);
        sb3.append("Bytes(");
        sb3.append(string);
        sb3.append(")");
        return sb3.toString();
    }
}
