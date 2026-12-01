package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class tu0 {

    /* JADX INFO: renamed from: e */
    public static final tu0 f57386e = new tu0(-1, -1, -1);

    /* JADX INFO: renamed from: a */
    public final int f57387a;

    /* JADX INFO: renamed from: b */
    public final int f57388b;

    /* JADX INFO: renamed from: c */
    public final int f57389c;

    /* JADX INFO: renamed from: d */
    public final int f57390d;

    public tu0(int i10, int i11, int i12) {
        this.f57387a = i10;
        this.f57388b = i11;
        this.f57389c = i12;
        this.f57390d = m93.m52710e(i12) ? m93.m52714i(i12) * i11 : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tu0)) {
            return false;
        }
        tu0 tu0Var = (tu0) obj;
        return this.f57387a == tu0Var.f57387a && this.f57388b == tu0Var.f57388b && this.f57389c == tu0Var.f57389c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f57387a), Integer.valueOf(this.f57388b), Integer.valueOf(this.f57389c));
    }

    public final String toString() {
        int i10 = this.f57387a;
        int length = String.valueOf(i10).length();
        int i11 = this.f57388b;
        int length2 = String.valueOf(i11).length();
        int i12 = this.f57389c;
        StringBuilder sb2 = new StringBuilder(length + 38 + length2 + 11 + String.valueOf(i12).length() + 1);
        sb2.append("AudioFormat[sampleRate=");
        sb2.append(i10);
        sb2.append(", channelCount=");
        sb2.append(i11);
        sb2.append(", encoding=");
        sb2.append(i12);
        sb2.append("]");
        return sb2.toString();
    }
}
