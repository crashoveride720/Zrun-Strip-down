package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.x7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9629x7 implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: a */
    public final rq2 f59610a;

    /* JADX INFO: renamed from: b */
    public final C9592w7 f59611b;

    /* JADX INFO: renamed from: c */
    public final boolean f59612c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC9709zd f59613d;

    /* JADX INFO: renamed from: e */
    public int f59614e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8919e6 f59615f;

    /* JADX INFO: renamed from: g */
    public C9666y7 f59616g;

    /* JADX INFO: renamed from: h */
    public long f59617h;

    /* JADX INFO: renamed from: i */
    public C8773a8[] f59618i;

    /* JADX INFO: renamed from: j */
    public long f59619j;

    /* JADX INFO: renamed from: k */
    public C8773a8 f59620k;

    /* JADX INFO: renamed from: l */
    public int f59621l;

    /* JADX INFO: renamed from: m */
    public long f59622m;

    /* JADX INFO: renamed from: n */
    public long f59623n;

    /* JADX INFO: renamed from: o */
    public int f59624o;

    /* JADX INFO: renamed from: p */
    public boolean f59625p;

    public C9629x7(int i10, InterfaceC9709zd interfaceC9709zd) {
        this.f59613d = interfaceC9709zd;
        this.f59612c = 1 == (i10 ^ 1);
        this.f59610a = new rq2(12);
        this.f59611b = new C9592w7(null);
        this.f59615f = new C8772a7();
        this.f59618i = new C8773a8[0];
        this.f59622m = -1L;
        this.f59623n = -1L;
        this.f59621l = -1;
        this.f59617h = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        this.f59619j = -1L;
        this.f59620k = null;
        for (C8773a8 c8773a8 : this.f59618i) {
            c8773a8.m46062f(j10);
        }
        if (j10 == 0) {
            this.f59614e = this.f59618i.length != 0 ? 3 : 0;
        } else {
            this.f59614e = 6;
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8773a8[] m57745b() {
        return this.f59618i;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        rq2 rq2Var = this.f59610a;
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 12);
        rq2Var.m55238G(0);
        if (rq2Var.m55259c() != 1179011410) {
            return false;
        }
        rq2Var.m55241J(4);
        return rq2Var.m55259c() == 541677121;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        boolean z10;
        long j10;
        long j11 = this.f59619j;
        if (j11 != -1) {
            long jMo47644O0 = interfaceC8845c6.mo47644O0();
            if (j11 < jMo47644O0 || j11 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE + jMo47644O0) {
                c8810b7.f44327a = j11;
                z10 = true;
            } else {
                interfaceC8845c6.mo47654c((int) (j11 - jMo47644O0));
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f59619j = -1L;
        if (z10) {
            return 1;
        }
        int i10 = this.f59614e;
        C8773a8 c8773a8 = null;
        if (i10 == 0) {
            if (!mo46838c(interfaceC8845c6)) {
                throw C8896dj.m48237b("AVI Header List not found", null);
            }
            interfaceC8845c6.mo47654c(12);
            this.f59614e = 1;
            return 0;
        }
        if (i10 == 1) {
            rq2 rq2Var = this.f59610a;
            interfaceC8845c6.mo47650X0(rq2Var.m55239H(), 0, 12);
            rq2Var.m55238G(0);
            C9592w7 c9592w7 = this.f59611b;
            c9592w7.m57273a(rq2Var);
            int i11 = c9592w7.f58949a;
            if (i11 != 1414744396) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 22);
                sb2.append("LIST expected, found: ");
                sb2.append(i11);
                throw C8896dj.m48237b(sb2.toString(), null);
            }
            int iM55259c = rq2Var.m55259c();
            if (iM55259c == 1819436136) {
                this.f59621l = c9592w7.f58950b;
                this.f59614e = 2;
                return 0;
            }
            StringBuilder sb3 = new StringBuilder(String.valueOf(iM55259c).length() + 22);
            sb3.append("hdrl expected, found: ");
            sb3.append(iM55259c);
            throw C8896dj.m48237b(sb3.toString(), null);
        }
        if (i10 == 2) {
            int i12 = this.f59621l - 4;
            rq2 rq2Var2 = new rq2(i12);
            interfaceC8845c6.mo47650X0(rq2Var2.m55239H(), 0, i12);
            C8811b8 c8811b8M46863a = C8811b8.m46863a(1819436136, rq2Var2);
            if (c8811b8M46863a.mo46865k() != 1819436136) {
                int iMo46865k = c8811b8M46863a.mo46865k();
                StringBuilder sb4 = new StringBuilder(String.valueOf(iMo46865k).length() + 28);
                sb4.append("Unexpected header list type ");
                sb4.append(iMo46865k);
                throw C8896dj.m48237b(sb4.toString(), null);
            }
            C9666y7 c9666y7 = (C9666y7) c8811b8M46863a.m46864b(C9666y7.class);
            if (c9666y7 == null) {
                throw C8896dj.m48237b("AviHeader not found", null);
            }
            this.f59616g = c9666y7;
            this.f59617h = ((long) c9666y7.f60127c) * ((long) c9666y7.f60125a);
            ArrayList arrayList = new ArrayList();
            m94 m94Var = c8811b8M46863a.f44353a;
            int size = m94Var.size();
            int i13 = 0;
            int i14 = 0;
            while (i13 < size) {
                InterfaceC9517u7 interfaceC9517u7 = (InterfaceC9517u7) m94Var.get(i13);
                if (interfaceC9517u7.mo46865k() == 1819440243) {
                    C8811b8 c8811b8 = (C8811b8) interfaceC9517u7;
                    int i15 = i14 + 1;
                    C9703z7 c9703z7 = (C9703z7) c8811b8.m46864b(C9703z7.class);
                    C8847c8 c8847c8 = (C8847c8) c8811b8.m46864b(C8847c8.class);
                    if (c9703z7 == null) {
                        t82.m56035c("AviExtractor", "Missing Stream Header");
                    } else if (c8847c8 == null) {
                        t82.m56035c("AviExtractor", "Missing Stream Format");
                    } else {
                        long jM58552c = c9703z7.m58552c();
                        lv5 lv5Var = c8847c8.f45177a;
                        gt5 gt5VarM52485a = lv5Var.m52485a();
                        gt5VarM52485a.m49996h0(i14);
                        int i16 = c9703z7.f60849e;
                        if (i16 != 0) {
                            gt5VarM52485a.m50024v0(i16);
                        }
                        C8885d8 c8885d8 = (C8885d8) c8811b8.m46864b(C8885d8.class);
                        if (c8885d8 != null) {
                            gt5VarM52485a.m49998i0(c8885d8.f45770a);
                        }
                        int iM58228f = C9676yh.m58228f(lv5Var.f52281p);
                        if (iM58228f == 1) {
                            InterfaceC9293o7 interfaceC9293o7Mo46052y = this.f59615f.mo46052y(i14, iM58228f);
                            lv5 lv5VarM50013q = gt5VarM52485a.m50013q();
                            interfaceC9293o7Mo46052y.mo47478b(lv5VarM50013q);
                            interfaceC9293o7Mo46052y.mo53749c(jM58552c);
                            this.f59617h = Math.max(this.f59617h, jM58552c);
                            c8773a8 = new C8773a8(i14, c9703z7, interfaceC9293o7Mo46052y, C9676yh.m58226d(lv5VarM50013q.f52281p, lv5VarM50013q.f52276k));
                        } else if (iM58228f == 2) {
                            iM58228f = 2;
                            InterfaceC9293o7 interfaceC9293o7Mo46052y2 = this.f59615f.mo46052y(i14, iM58228f);
                            lv5 lv5VarM50013q2 = gt5VarM52485a.m50013q();
                            interfaceC9293o7Mo46052y2.mo47478b(lv5VarM50013q2);
                            interfaceC9293o7Mo46052y2.mo53749c(jM58552c);
                            this.f59617h = Math.max(this.f59617h, jM58552c);
                            c8773a8 = new C8773a8(i14, c9703z7, interfaceC9293o7Mo46052y2, C9676yh.m58226d(lv5VarM50013q2.f52281p, lv5VarM50013q2.f52276k));
                        } else {
                            c8773a8 = null;
                        }
                    }
                    if (c8773a8 != null) {
                        arrayList.add(c8773a8);
                    }
                    i14 = i15;
                }
                i13++;
                c8773a8 = null;
            }
            this.f59618i = (C8773a8[]) arrayList.toArray(new C8773a8[0]);
            this.f59615f.mo46051w();
            this.f59614e = 3;
            return 0;
        }
        if (i10 == 3) {
            long j12 = this.f59622m;
            if (j12 != -1 && interfaceC8845c6.mo47644O0() != j12) {
                this.f59619j = j12;
                return 0;
            }
            rq2 rq2Var3 = this.f59610a;
            interfaceC8845c6.mo47651Y0(rq2Var3.m55239H(), 0, 12);
            interfaceC8845c6.mo47642K0();
            rq2Var3.m55238G(0);
            C9592w7 c9592w8 = this.f59611b;
            c9592w8.m57273a(rq2Var3);
            int iM55259c2 = rq2Var3.m55259c();
            int i17 = c9592w8.f58949a;
            if (i17 == 1179011410) {
                interfaceC8845c6.mo47654c(12);
                return 0;
            }
            if (i17 != 1414744396 || iM55259c2 != 1769369453) {
                this.f59619j = interfaceC8845c6.mo47644O0() + ((long) c9592w8.f58950b) + 8;
                return 0;
            }
            long jMo47644O1 = interfaceC8845c6.mo47644O0();
            this.f59622m = jMo47644O1;
            long j13 = jMo47644O1 + ((long) c9592w8.f58950b) + 8;
            this.f59623n = j13;
            if (!this.f59625p) {
                C9666y7 c9666y8 = this.f59616g;
                c9666y8.getClass();
                if ((c9666y8.f60126b & 16) == 16) {
                    this.f59614e = 4;
                    this.f59619j = j13;
                    return 0;
                }
                this.f59615f.mo46053z(new C8884d7(this.f59617h, 0L));
                this.f59625p = true;
            }
            this.f59619j = interfaceC8845c6.mo47644O0() + 12;
            this.f59614e = 6;
            return 0;
        }
        if (i10 == 4) {
            rq2 rq2Var4 = this.f59610a;
            interfaceC8845c6.mo47650X0(rq2Var4.m55239H(), 0, 8);
            rq2Var4.m55238G(0);
            int iM55259c3 = rq2Var4.m55259c();
            int iM55259c4 = rq2Var4.m55259c();
            if (iM55259c3 == 829973609) {
                this.f59614e = 5;
                this.f59624o = iM55259c4;
            } else {
                this.f59619j = interfaceC8845c6.mo47644O0() + ((long) iM55259c4);
            }
            return 0;
        }
        if (i10 != 5) {
            if (interfaceC8845c6.mo47644O0() >= this.f59623n) {
                return -1;
            }
            C8773a8 c8773a9 = this.f59620k;
            if (c8773a9 != null) {
                if (!c8773a9.m46061e(interfaceC8845c6)) {
                    return 0;
                }
                this.f59620k = null;
                return 0;
            }
            if ((interfaceC8845c6.mo47644O0() & 1) == 1) {
                interfaceC8845c6.mo47654c(1);
            }
            rq2 rq2Var5 = this.f59610a;
            interfaceC8845c6.mo47651Y0(rq2Var5.m55239H(), 0, 12);
            rq2Var5.m55238G(0);
            int iM55259c5 = rq2Var5.m55259c();
            if (iM55259c5 == 1414744396) {
                rq2Var5.m55238G(8);
                interfaceC8845c6.mo47654c(rq2Var5.m55259c() != 1769369453 ? 8 : 12);
                interfaceC8845c6.mo47642K0();
                return 0;
            }
            int iM55259c6 = rq2Var5.m55259c();
            if (iM55259c5 == 1263424842) {
                this.f59619j = interfaceC8845c6.mo47644O0() + ((long) iM55259c6) + 8;
                return 0;
            }
            interfaceC8845c6.mo47654c(8);
            interfaceC8845c6.mo47642K0();
            C8773a8 c8773a8M57746g = m57746g(iM55259c5);
            if (c8773a8M57746g == null) {
                this.f59619j = interfaceC8845c6.mo47644O0() + ((long) iM55259c6);
                return 0;
            }
            c8773a8M57746g.m46060d(iM55259c6);
            this.f59620k = c8773a8M57746g;
            return 0;
        }
        rq2 rq2Var6 = new rq2(this.f59624o);
        interfaceC8845c6.mo47650X0(rq2Var6.m55239H(), 0, this.f59624o);
        if (rq2Var6.m55234C() < 16) {
            j10 = 0;
        } else {
            int iM55237F = rq2Var6.m55237F();
            rq2Var6.m55241J(8);
            long jM55259c = rq2Var6.m55259c();
            long j14 = this.f59622m;
            j10 = jM55259c > j14 ? 0L : j14 + 8;
            rq2Var6.m55238G(iM55237F);
        }
        while (rq2Var6.m55234C() >= 16) {
            int iM55259c7 = rq2Var6.m55259c();
            int iM55259c8 = rq2Var6.m55259c();
            long jM55259c2 = ((long) rq2Var6.m55259c()) + j10;
            rq2Var6.m55241J(4);
            C8773a8 c8773a8M57746g2 = m57746g(iM55259c7);
            if (c8773a8M57746g2 != null) {
                c8773a8M57746g2.m46057a(jM55259c2, (iM55259c8 & 16) == 16);
            }
        }
        for (C8773a8 c8773a10 : this.f59618i) {
            c8773a10.m46058b();
        }
        this.f59625p = true;
        int length = this.f59618i.length;
        InterfaceC8919e6 interfaceC8919e6 = this.f59615f;
        if (length == 0) {
            interfaceC8919e6.mo46053z(new C8884d7(this.f59617h, 0L));
        } else {
            interfaceC8919e6.mo46053z(new C9554v7(this, this.f59617h));
        }
        this.f59614e = 6;
        this.f59619j = this.f59622m;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f59614e = 0;
        if (this.f59612c) {
            interfaceC8919e6 = new C8853ce(interfaceC8919e6, this.f59613d);
        }
        this.f59615f = interfaceC8919e6;
        this.f59619j = -1L;
    }

    /* JADX INFO: renamed from: g */
    public final C8773a8 m57746g(int i10) {
        for (C8773a8 c8773a8 : this.f59618i) {
            if (c8773a8.m46059c(i10)) {
                return c8773a8;
            }
        }
        return null;
    }
}
