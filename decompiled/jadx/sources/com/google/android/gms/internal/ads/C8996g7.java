package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.g7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8996g7 implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: a */
    public final int f48176a;

    /* JADX INFO: renamed from: b */
    public final int f48177b;

    /* JADX INFO: renamed from: c */
    public final String f48178c;

    /* JADX INFO: renamed from: d */
    public int f48179d;

    /* JADX INFO: renamed from: e */
    public int f48180e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8919e6 f48181f;

    /* JADX INFO: renamed from: g */
    public InterfaceC9293o7 f48182g;

    public C8996g7(int i10, int i11, String str) {
        this.f48176a = i10;
        this.f48177b = i11;
        this.f48178c = str;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        if (j10 == 0 || this.f48180e == 1) {
            this.f48180e = 1;
            this.f48179d = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        int i10 = this.f48176a;
        g64.m49637h((i10 == -1 || this.f48177b == -1) ? false : true);
        int i11 = this.f48177b;
        rq2 rq2Var = new rq2(i11);
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, i11);
        return rq2Var.m55250S() == i10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        int i10 = this.f48180e;
        if (i10 != 1) {
            if (i10 == 2) {
                return -1;
            }
            C11759a0.m64510a();
            return 0;
        }
        InterfaceC9293o7 interfaceC9293o7 = this.f48182g;
        interfaceC9293o7.getClass();
        int iMo49522d = interfaceC9293o7.mo49522d(interfaceC8845c6, 1024, true);
        if (iMo49522d == -1) {
            this.f48180e = 2;
            this.f48182g.mo47479e(0L, 1, this.f48179d, 0, null);
            this.f48179d = 0;
        } else {
            this.f48179d += iMo49522d;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f48181f = interfaceC8919e6;
        InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(1024, 4);
        this.f48182g = interfaceC9293o7Mo46052y;
        gt5 gt5Var = new gt5();
        String str = this.f48178c;
        gt5Var.m50020t0(str);
        gt5Var.m50022u0(str);
        interfaceC9293o7Mo46052y.mo47478b(gt5Var.m50013q());
        this.f48181f.mo46051w();
        this.f48181f.mo46053z(new C9033h7(-9223372036854775807L, 0L));
        this.f48180e = 1;
    }
}
