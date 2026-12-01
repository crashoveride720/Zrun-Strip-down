package com.google.android.gms.internal.ads;

import com.artillery.ctc.uitls.MemoryConstants;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cc */
/* JADX INFO: loaded from: classes4.dex */
public final class C8851cc {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9293o7 f45235a;

    /* JADX INFO: renamed from: d */
    public C8778ad f45238d;

    /* JADX INFO: renamed from: e */
    public C9596wb f45239e;

    /* JADX INFO: renamed from: f */
    public int f45240f;

    /* JADX INFO: renamed from: g */
    public int f45241g;

    /* JADX INFO: renamed from: h */
    public int f45242h;

    /* JADX INFO: renamed from: i */
    public int f45243i;

    /* JADX INFO: renamed from: l */
    public lv5 f45246l;

    /* JADX INFO: renamed from: m */
    public lv5 f45247m;

    /* JADX INFO: renamed from: n */
    public boolean f45248n;

    /* JADX INFO: renamed from: b */
    public final C9708zc f45236b = new C9708zc();

    /* JADX INFO: renamed from: c */
    public final rq2 f45237c = new rq2();

    /* JADX INFO: renamed from: j */
    public final rq2 f45244j = new rq2(1);

    /* JADX INFO: renamed from: k */
    public final rq2 f45245k = new rq2();

    public C8851cc(InterfaceC9293o7 interfaceC9293o7, C8778ad c8778ad, C9596wb c9596wb, lv5 lv5Var) {
        this.f45235a = interfaceC9293o7;
        this.f45238d = c8778ad;
        this.f45239e = c9596wb;
        this.f45247m = lv5Var;
        if (C8771a6.m46028a(lv5Var.f52281p)) {
            this.f45246l = lv5Var;
        }
        m47715a(c8778ad, c9596wb);
    }

    /* JADX INFO: renamed from: a */
    public final void m47715a(C8778ad c8778ad, C9596wb c9596wb) {
        this.f45238d = c8778ad;
        this.f45239e = c9596wb;
        if (this.f45246l == null) {
            this.f45235a.mo47478b(this.f45247m);
        }
        m47717c();
    }

    /* JADX INFO: renamed from: b */
    public final void m47716b(zzq zzqVar) {
        C9634xc c9634xc = this.f45238d.f42694a;
        C9596wb c9596wb = this.f45236b.f60981a;
        String str = m93.f52494a;
        C9671yc c9671ycM57801a = c9634xc.m57801a(c9596wb.f58991a);
        zzq zzqVarZzb = zzqVar.zzb(c9671ycM57801a != null ? c9671ycM57801a.f60185b : null);
        gt5 gt5VarM52485a = this.f45247m.m52485a();
        gt5VarM52485a.m50030y0(zzqVarZzb);
        lv5 lv5VarM50013q = gt5VarM52485a.m50013q();
        if (this.f45246l != null) {
            this.f45246l = lv5VarM50013q;
        } else {
            this.f45235a.mo47478b(lv5VarM50013q);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m47717c() {
        C9708zc c9708zc = this.f45236b;
        c9708zc.f60984d = 0;
        c9708zc.f60996p = 0L;
        c9708zc.f60997q = false;
        c9708zc.f60991k = false;
        c9708zc.f60995o = false;
        c9708zc.f60993m = null;
        this.f45240f = 0;
        this.f45242h = 0;
        this.f45241g = 0;
        this.f45243i = 0;
        this.f45248n = false;
    }

    /* JADX INFO: renamed from: d */
    public final long m47718d() {
        if (!this.f45248n) {
            return this.f45238d.f42699f[this.f45240f];
        }
        C9708zc c9708zc = this.f45236b;
        return c9708zc.f60989i[this.f45240f];
    }

    /* JADX INFO: renamed from: e */
    public final long m47719e() {
        return !this.f45248n ? this.f45238d.f42696c[this.f45240f] : this.f45236b.f60986f[this.f45242h];
    }

    /* JADX INFO: renamed from: f */
    public final int m47720f() {
        return !this.f45248n ? this.f45238d.f42697d[this.f45240f] : this.f45236b.f60988h[this.f45240f];
    }

    /* JADX INFO: renamed from: g */
    public final int m47721g() {
        int i10;
        if (this.f45248n) {
            i10 = this.f45236b.f60990j[this.f45240f] ? 1 : 0;
        } else {
            i10 = this.f45238d.f42700g[this.f45240f];
        }
        return m47724j() != null ? i10 | MemoryConstants.f12967GB : i10;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m47722h() {
        this.f45240f++;
        if (!this.f45248n) {
            return false;
        }
        int i10 = this.f45241g + 1;
        this.f45241g = i10;
        int[] iArr = this.f45236b.f60987g;
        int i11 = this.f45242h;
        if (i10 != iArr[i11]) {
            return true;
        }
        this.f45242h = i11 + 1;
        this.f45241g = 0;
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final int m47723i(int i10, int i11) {
        rq2 rq2Var;
        C9671yc c9671ycM47724j = m47724j();
        if (c9671ycM47724j == null) {
            return 0;
        }
        int i12 = c9671ycM47724j.f60187d;
        if (i12 != 0) {
            rq2Var = this.f45236b.f60994n;
        } else {
            byte[] bArr = c9671ycM47724j.f60188e;
            String str = m93.f52494a;
            rq2 rq2Var2 = this.f45245k;
            int length = bArr.length;
            rq2Var2.m55232A(bArr, length);
            rq2Var = rq2Var2;
            i12 = length;
        }
        C9708zc c9708zc = this.f45236b;
        boolean zM58614b = c9708zc.m58614b(this.f45240f);
        boolean z10 = zM58614b || i11 != 0;
        rq2 rq2Var3 = this.f45244j;
        rq2Var3.m55239H()[0] = (byte) ((true != z10 ? 0 : 128) | i12);
        rq2Var3.m55238G(0);
        InterfaceC9293o7 interfaceC9293o7 = this.f45235a;
        interfaceC9293o7.mo47480f(rq2Var3, 1, 1);
        interfaceC9293o7.mo47480f(rq2Var, i12, 1);
        if (!z10) {
            return i12 + 1;
        }
        if (!zM58614b) {
            rq2 rq2Var4 = this.f45237c;
            rq2Var4.m55279z(8);
            byte[] bArrM55239H = rq2Var4.m55239H();
            bArrM55239H[0] = 0;
            bArrM55239H[1] = 1;
            bArrM55239H[2] = 0;
            bArrM55239H[3] = (byte) i11;
            bArrM55239H[4] = (byte) ((i10 >> 24) & 255);
            bArrM55239H[5] = (byte) ((i10 >> 16) & 255);
            bArrM55239H[6] = (byte) ((i10 >> 8) & 255);
            bArrM55239H[7] = (byte) (i10 & 255);
            interfaceC9293o7.mo47480f(rq2Var4, 8, 1);
            return i12 + 9;
        }
        int i13 = i12 + 1;
        rq2 rq2Var5 = c9708zc.f60994n;
        int iM55250S = rq2Var5.m55250S();
        rq2Var5.m55241J(-2);
        int i14 = (iM55250S * 6) + 2;
        if (i11 != 0) {
            rq2 rq2Var6 = this.f45237c;
            rq2Var6.m55279z(i14);
            byte[] bArrM55239H2 = rq2Var6.m55239H();
            rq2Var5.m55243L(bArrM55239H2, 0, i14);
            int i15 = (((bArrM55239H2[2] & 255) << 8) | (bArrM55239H2[3] & 255)) + i11;
            bArrM55239H2[2] = (byte) ((i15 >> 8) & 255);
            bArrM55239H2[3] = (byte) (i15 & 255);
            rq2Var5 = rq2Var6;
        }
        interfaceC9293o7.mo47480f(rq2Var5, i14, 1);
        return i13 + i14;
    }

    /* JADX INFO: renamed from: j */
    public final C9671yc m47724j() {
        if (!this.f45248n) {
            return null;
        }
        C9708zc c9708zc = this.f45236b;
        C9596wb c9596wb = c9708zc.f60981a;
        String str = m93.f52494a;
        int i10 = c9596wb.f58991a;
        C9671yc c9671ycM57801a = c9708zc.f60993m;
        if (c9671ycM57801a == null) {
            c9671ycM57801a = this.f45238d.f42694a.m57801a(i10);
        }
        if (c9671ycM57801a == null || !c9671ycM57801a.f60184a) {
            return null;
        }
        return c9671ycM57801a;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lv5 m47725k() {
        return this.f45246l;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m47726l(lv5 lv5Var) {
        this.f45246l = null;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ lv5 m47727m() {
        return this.f45247m;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m47728n(lv5 lv5Var) {
        this.f45247m = lv5Var;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean m47729o() {
        return this.f45248n;
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m47730p(boolean z10) {
        this.f45248n = true;
    }
}
