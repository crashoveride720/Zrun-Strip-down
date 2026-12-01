package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class m60 {

    /* JADX INFO: renamed from: a */
    public final int f52458a;

    /* JADX INFO: renamed from: b */
    public final C9691yw f52459b;

    /* JADX INFO: renamed from: c */
    public final boolean f52460c;

    /* JADX INFO: renamed from: d */
    public final int[] f52461d;

    /* JADX INFO: renamed from: e */
    public final boolean[] f52462e;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public m60(C9691yw c9691yw, boolean z10, int[] iArr, boolean[] zArr) {
        int i10 = c9691yw.f60523a;
        this.f52458a = i10;
        g64.m49630a(i10 == iArr.length && i10 == zArr.length);
        this.f52459b = c9691yw;
        this.f52460c = z10 && i10 > 1;
        this.f52461d = (int[]) iArr.clone();
        this.f52462e = (boolean[]) zArr.clone();
    }

    /* JADX INFO: renamed from: a */
    public final lv5 m52655a(int i10) {
        return this.f52459b.m58391a(i10);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m52656b() {
        for (boolean z10 : this.f52462e) {
            if (z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m52657c(int i10) {
        return this.f52462e[i10];
    }

    /* JADX INFO: renamed from: d */
    public final int m52658d() {
        return this.f52459b.f60525c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m60.class == obj.getClass()) {
            m60 m60Var = (m60) obj;
            if (this.f52460c == m60Var.f52460c && this.f52459b.equals(m60Var.f52459b) && Arrays.equals(this.f52461d, m60Var.f52461d) && Arrays.equals(this.f52462e, m60Var.f52462e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f52459b.hashCode() * 31) + (this.f52460c ? 1 : 0)) * 31) + Arrays.hashCode(this.f52461d)) * 31) + Arrays.hashCode(this.f52462e);
    }
}
