package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ng */
/* JADX INFO: loaded from: classes4.dex */
public final class C9265ng {

    /* JADX INFO: renamed from: e */
    public static final byte[] f53322e = {0, 0, 1};

    /* JADX INFO: renamed from: a */
    public boolean f53323a;

    /* JADX INFO: renamed from: b */
    public int f53324b;

    /* JADX INFO: renamed from: c */
    public int f53325c;

    /* JADX INFO: renamed from: d */
    public byte[] f53326d = new byte[128];

    public C9265ng(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final void m53454a() {
        this.f53323a = false;
        this.f53324b = 0;
        this.f53325c = 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m53455b(int i10, int i11) {
        if (this.f53323a) {
            int i12 = this.f53324b - i11;
            this.f53324b = i12;
            if (this.f53325c != 0 || i10 != 181) {
                this.f53323a = false;
                return true;
            }
            this.f53325c = i12;
        } else if (i10 == 179) {
            this.f53323a = true;
        }
        m53456c(f53322e, 0, 3);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m53456c(byte[] bArr, int i10, int i11) {
        if (this.f53323a) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f53326d;
            int length = bArr2.length;
            int i13 = this.f53324b + i12;
            if (length < i13) {
                this.f53326d = Arrays.copyOf(bArr2, i13 + i13);
            }
            System.arraycopy(bArr, i10, this.f53326d, this.f53324b, i12);
            this.f53324b += i12;
        }
    }
}
