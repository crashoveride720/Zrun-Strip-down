package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.math.RoundingMode;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ji */
/* JADX INFO: loaded from: classes4.dex */
public final class C9117ji implements InterfaceC9081ii {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8919e6 f50824a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9293o7 f50825b;

    /* JADX INFO: renamed from: c */
    public final C9229mi f50826c;

    /* JADX INFO: renamed from: d */
    public final lv5 f50827d;

    /* JADX INFO: renamed from: e */
    public final int f50828e;

    /* JADX INFO: renamed from: f */
    public long f50829f;

    /* JADX INFO: renamed from: g */
    public int f50830g;

    /* JADX INFO: renamed from: h */
    public long f50831h;

    public C9117ji(InterfaceC8919e6 interfaceC8919e6, InterfaceC9293o7 interfaceC9293o7, C9229mi c9229mi, String str, int i10) throws C8896dj {
        this.f50824a = interfaceC8919e6;
        this.f50825b = interfaceC9293o7;
        this.f50826c = c9229mi;
        int i11 = c9229mi.f52623b * c9229mi.f52626e;
        int i12 = c9229mi.f52625d;
        int i13 = i11 / 8;
        if (i12 != i13) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i13).length() + 28 + String.valueOf(i12).length());
            sb2.append("Expected block size: ");
            sb2.append(i13);
            sb2.append("; got: ");
            sb2.append(i12);
            throw C8896dj.m48237b(sb2.toString(), null);
        }
        int i14 = c9229mi.f52624c * i13;
        int i15 = i14 * 8;
        int iMax = Math.max(i13, i14 / 10);
        this.f50828e = iMax;
        gt5 gt5Var = new gt5();
        gt5Var.m50020t0("audio/wav");
        gt5Var.m50022u0(str);
        gt5Var.m50010o0(i15);
        gt5Var.m50012p0(i15);
        gt5Var.m50024v0(iMax);
        gt5Var.m49995h(c9229mi.f52623b);
        gt5Var.m49997i(tg3.m56132b(c9229mi.f52628g));
        gt5Var.m49999j(c9229mi.f52624c);
        gt5Var.m50001k(i10);
        this.f50827d = gt5Var.m50013q();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9081ii
    /* JADX INFO: renamed from: a */
    public final void mo50342a(long j10) {
        this.f50829f = j10;
        this.f50830g = 0;
        this.f50831h = 0L;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9081ii
    /* JADX INFO: renamed from: b */
    public final void mo50343b(int i10, long j10) {
        C9342pi c9342pi = new C9342pi(this.f50826c, 1, i10, j10);
        this.f50824a.mo46053z(c9342pi);
        InterfaceC9293o7 interfaceC9293o7 = this.f50825b;
        interfaceC9293o7.mo47478b(this.f50827d);
        interfaceC9293o7.mo53749c(c9342pi.mo46909k());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9081ii
    /* JADX INFO: renamed from: c */
    public final boolean mo50344c(InterfaceC8845c6 interfaceC8845c6, long j10) throws IOException {
        int i10;
        int i11;
        long j11 = j10;
        while (j11 > 0 && (i10 = this.f50830g) < (i11 = this.f50828e)) {
            int iMo49522d = this.f50825b.mo49522d(interfaceC8845c6, (int) Math.min(i11 - i10, j11), true);
            if (iMo49522d == -1) {
                j11 = 0;
            } else {
                this.f50830g += iMo49522d;
                j11 -= (long) iMo49522d;
            }
        }
        C9229mi c9229mi = this.f50826c;
        int i12 = this.f50830g;
        int i13 = c9229mi.f52625d;
        int i14 = i12 / i13;
        if (i14 > 0) {
            long jM52702W = this.f50829f + m93.m52702W(this.f50831h, 1000000L, c9229mi.f52624c, RoundingMode.DOWN);
            int i15 = i14 * i13;
            int i16 = this.f50830g - i15;
            this.f50825b.mo47479e(jM52702W, 1, i15, i16, null);
            this.f50831h += (long) i14;
            this.f50830g = i16;
        }
        return j11 <= 0;
    }
}
