package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.mq */
/* JADX INFO: loaded from: classes4.dex */
public final class C9237mq {

    /* JADX INFO: renamed from: a */
    public final Object f52786a;

    /* JADX INFO: renamed from: b */
    public final int f52787b;

    /* JADX INFO: renamed from: c */
    public final C9332p9 f52788c;

    /* JADX INFO: renamed from: d */
    public final Object f52789d;

    /* JADX INFO: renamed from: e */
    public final int f52790e;

    /* JADX INFO: renamed from: f */
    public final long f52791f;

    /* JADX INFO: renamed from: g */
    public final long f52792g;

    /* JADX INFO: renamed from: h */
    public final int f52793h;

    /* JADX INFO: renamed from: i */
    public final int f52794i;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
    }

    public C9237mq(Object obj, int i10, C9332p9 c9332p9, Object obj2, int i11, long j10, long j11, int i12, int i13) {
        g64.m49630a(i10 >= 0);
        g64.m49630a(i11 >= 0);
        this.f52786a = obj;
        this.f52787b = i10;
        this.f52788c = c9332p9;
        this.f52789d = obj2;
        this.f52790e = i11;
        this.f52791f = j10;
        this.f52792g = j11;
        this.f52793h = i12;
        this.f52794i = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9237mq.class == obj.getClass()) {
            C9237mq c9237mq = (C9237mq) obj;
            if (this.f52787b == c9237mq.f52787b && this.f52790e == c9237mq.f52790e && this.f52791f == c9237mq.f52791f && this.f52792g == c9237mq.f52792g && this.f52793h == c9237mq.f52793h && this.f52794i == c9237mq.f52794i && Objects.equals(this.f52788c, c9237mq.f52788c) && Objects.equals(this.f52786a, c9237mq.f52786a) && Objects.equals(this.f52789d, c9237mq.f52789d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f52786a, Integer.valueOf(this.f52787b), this.f52788c, this.f52789d, Integer.valueOf(this.f52790e), Long.valueOf(this.f52791f), Long.valueOf(this.f52792g), Integer.valueOf(this.f52793h), Integer.valueOf(this.f52794i));
    }

    public final String toString() {
        int i10 = this.f52787b;
        int length = String.valueOf(i10).length();
        int i11 = this.f52790e;
        int length2 = String.valueOf(i11).length();
        long j10 = this.f52791f;
        StringBuilder sb2 = new StringBuilder(length + 19 + length2 + 6 + String.valueOf(j10).length());
        sb2.append("mediaItem=");
        sb2.append(i10);
        sb2.append(", period=");
        sb2.append(i11);
        sb2.append(", pos=");
        sb2.append(j10);
        String string = sb2.toString();
        int i12 = this.f52793h;
        if (i12 == -1) {
            return string;
        }
        long j11 = this.f52792g;
        int i13 = this.f52794i;
        int length3 = string.length();
        StringBuilder sb3 = new StringBuilder(length3 + 13 + String.valueOf(j11).length() + 10 + String.valueOf(i12).length() + 5 + String.valueOf(i13).length());
        sb3.append(string);
        sb3.append(", contentPos=");
        sb3.append(j11);
        sb3.append(", adGroup=");
        sb3.append(i12);
        sb3.append(", ad=");
        sb3.append(i13);
        return sb3.toString();
    }
}
