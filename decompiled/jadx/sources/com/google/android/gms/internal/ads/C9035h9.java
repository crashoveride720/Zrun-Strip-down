package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.h9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9035h9 implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final String f49161a;

    /* JADX INFO: renamed from: b */
    public final String f49162b;

    /* JADX INFO: renamed from: c */
    public final long f49163c;

    /* JADX INFO: renamed from: d */
    public final long f49164d;

    /* JADX INFO: renamed from: e */
    public final byte[] f49165e;

    /* JADX INFO: renamed from: f */
    public int f49166f;

    static {
        gt5 gt5Var = new gt5();
        gt5Var.m50022u0("application/id3");
        gt5Var.m50013q();
        gt5 gt5Var2 = new gt5();
        gt5Var2.m50022u0("application/x-scte35");
        gt5Var2.m50013q();
    }

    public C9035h9(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f49161a = str;
        this.f49162b = str2;
        this.f49163c = j10;
        this.f49164d = j11;
        this.f49165e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9035h9.class == obj.getClass()) {
            C9035h9 c9035h9 = (C9035h9) obj;
            if (this.f49163c == c9035h9.f49163c && this.f49164d == c9035h9.f49164d && Objects.equals(this.f49161a, c9035h9.f49161a) && Objects.equals(this.f49162b, c9035h9.f49162b) && Arrays.equals(this.f49165e, c9035h9.f49165e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f49166f;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((this.f49161a.hashCode() + 527) * 31) + this.f49162b.hashCode();
        long j10 = this.f49163c;
        int iHashCode2 = (((((iHashCode * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + ((int) this.f49164d)) * 31) + Arrays.hashCode(this.f49165e);
        this.f49166f = iHashCode2;
        return iHashCode2;
    }

    public final String toString() {
        long j10 = this.f49164d;
        int length = String.valueOf(j10).length();
        long j11 = this.f49163c;
        int length2 = String.valueOf(j11).length();
        String str = this.f49161a;
        int length3 = str.length() + 18 + length + 13 + length2;
        String str2 = this.f49162b;
        StringBuilder sb2 = new StringBuilder(length3 + 8 + str2.length());
        sb2.append("EMSG: scheme=");
        sb2.append(str);
        sb2.append(", id=");
        sb2.append(j10);
        sb2.append(", durationMs=");
        sb2.append(j11);
        sb2.append(", value=");
        sb2.append(str2);
        return sb2.toString();
    }
}
