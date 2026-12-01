package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.p7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9330p7 {

    /* JADX INFO: renamed from: a */
    public final byte[] f54252a = new byte[10];

    /* JADX INFO: renamed from: b */
    public boolean f54253b;

    /* JADX INFO: renamed from: c */
    public int f54254c;

    /* JADX INFO: renamed from: d */
    public long f54255d;

    /* JADX INFO: renamed from: e */
    public int f54256e;

    /* JADX INFO: renamed from: f */
    public int f54257f;

    /* JADX INFO: renamed from: g */
    public int f54258g;

    /* JADX INFO: renamed from: a */
    public final void m54125a() {
        this.f54253b = false;
        this.f54254c = 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m54126b(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        if (this.f54253b) {
            return;
        }
        byte[] bArr = this.f54252a;
        interfaceC8845c6.mo47651Y0(bArr, 0, 10);
        interfaceC8845c6.mo47642K0();
        int[] iArr = C8770a5.f42575a;
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            this.f54253b = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m54127c(InterfaceC9293o7 interfaceC9293o7, long j10, int i10, int i11, int i12, C9218m7 c9218m7) {
        g64.m49638i(this.f54258g <= i11 + i12, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f54253b) {
            int i13 = this.f54254c;
            int i14 = i13 + 1;
            this.f54254c = i14;
            if (i13 == 0) {
                this.f54255d = j10;
                this.f54256e = i10;
                this.f54257f = 0;
            }
            this.f54257f += i11;
            this.f54258g = i12;
            if (i14 >= 16) {
                m54128d(interfaceC9293o7, c9218m7);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m54128d(InterfaceC9293o7 interfaceC9293o7, C9218m7 c9218m7) {
        if (this.f54254c > 0) {
            interfaceC9293o7.mo47479e(this.f54255d, this.f54256e, this.f54257f, this.f54258g, c9218m7);
            this.f54254c = 0;
        }
    }
}
