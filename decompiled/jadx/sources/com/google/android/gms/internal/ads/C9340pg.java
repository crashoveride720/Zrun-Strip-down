package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.pg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9340pg {

    /* JADX INFO: renamed from: f */
    public static final byte[] f54470f = {0, 0, 1};

    /* JADX INFO: renamed from: a */
    public boolean f54471a;

    /* JADX INFO: renamed from: b */
    public int f54472b;

    /* JADX INFO: renamed from: c */
    public int f54473c;

    /* JADX INFO: renamed from: d */
    public int f54474d;

    /* JADX INFO: renamed from: e */
    public byte[] f54475e = new byte[128];

    public C9340pg(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final void m54254a() {
        this.f54471a = false;
        this.f54473c = 0;
        this.f54472b = 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m54255b(int i10, int i11) {
        int i12 = this.f54472b;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i10 == 179 || i10 == 181) {
                            this.f54473c -= i11;
                            this.f54471a = false;
                            return true;
                        }
                    } else if ((i10 & 240) != 32) {
                        t82.m56035c("H263Reader", "Unexpected start code value");
                        m54254a();
                    } else {
                        this.f54474d = this.f54473c;
                        this.f54472b = 4;
                    }
                } else if (i10 > 31) {
                    t82.m56035c("H263Reader", "Unexpected start code value");
                    m54254a();
                } else {
                    this.f54472b = 3;
                }
            } else if (i10 != 181) {
                t82.m56035c("H263Reader", "Unexpected start code value");
                m54254a();
            } else {
                this.f54472b = 2;
            }
        } else if (i10 == 176) {
            this.f54472b = 1;
            this.f54471a = true;
        }
        m54256c(f54470f, 0, 3);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m54256c(byte[] bArr, int i10, int i11) {
        if (this.f54471a) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f54475e;
            int length = bArr2.length;
            int i13 = this.f54473c + i12;
            if (length < i13) {
                this.f54475e = Arrays.copyOf(bArr2, i13 + i13);
            }
            System.arraycopy(bArr, i10, this.f54475e, this.f54473c, i12);
            this.f54473c += i12;
        }
    }
}
