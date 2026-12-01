package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class gz5 implements InterfaceC9287o1, wx5 {

    /* JADX INFO: renamed from: a */
    public final long f48897a;

    /* JADX INFO: renamed from: b */
    public final Uri f48898b;

    /* JADX INFO: renamed from: c */
    public final mi5 f48899c;

    /* JADX INFO: renamed from: d */
    public final dz5 f48900d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8919e6 f48901e;

    /* JADX INFO: renamed from: f */
    public final du1 f48902f;

    /* JADX INFO: renamed from: g */
    public final C8810b7 f48903g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f48904h;

    /* JADX INFO: renamed from: i */
    public boolean f48905i;

    /* JADX INFO: renamed from: j */
    public long f48906j;

    /* JADX INFO: renamed from: k */
    public z15 f48907k;

    /* JADX INFO: renamed from: l */
    public InterfaceC9293o7 f48908l;

    /* JADX INFO: renamed from: m */
    public boolean f48909m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ rz5 f48910n;

    public gz5(rz5 rz5Var, Uri uri, ux4 ux4Var, dz5 dz5Var, InterfaceC8919e6 interfaceC8919e6, du1 du1Var) {
        Objects.requireNonNull(rz5Var);
        this.f48910n = rz5Var;
        this.f48898b = uri;
        this.f48899c = new mi5(ux4Var);
        this.f48900d = dz5Var;
        this.f48901e = interfaceC8919e6;
        this.f48902f = du1Var;
        this.f48903g = new C8810b7();
        this.f48905i = true;
        this.f48897a = zx5.m58829a();
        this.f48907k = m50127g(0L, null);
    }

    @Override // com.google.android.gms.internal.ads.wx5
    /* JADX INFO: renamed from: a */
    public final void mo50121a(rq2 rq2Var) {
        long jMax = !this.f48909m ? this.f48906j : Math.max(this.f48910n.m55385x(true), this.f48906j);
        int iM55234C = rq2Var.m55234C();
        InterfaceC9293o7 interfaceC9293o7 = this.f48908l;
        interfaceC9293o7.getClass();
        interfaceC9293o7.mo49521a(rq2Var, iM55234C);
        interfaceC9293o7.mo47479e(jMax, 1, iM55234C, 0, null);
        this.f48909m = true;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m50122b(long j10, long j11) {
        this.f48903g.f44327a = j10;
        this.f48906j = j11;
        this.f48905i = true;
        this.f48909m = false;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long m50123c() {
        return this.f48897a;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ mi5 m50124d() {
        return this.f48899c;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long m50125e() {
        return this.f48906j;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ z15 m50126f() {
        return this.f48907k;
    }

    /* JADX INFO: renamed from: g */
    public final z15 m50127g(long j10, String str) {
        Map mapM53770d = rz5.f55916I;
        if (str != null && !str.startsWith("W/")) {
            o94 o94Var = new o94();
            o94Var.m53768b(mapM53770d.entrySet());
            o94Var.m53767a("If-Range", str);
            mapM53770d = o94Var.m53770d();
        }
        x05 x05Var = new x05();
        x05Var.m57670a(this.f48898b);
        x05Var.m57672c(j10);
        x05Var.m57673d(6);
        x05Var.m57671b(mapM53770d);
        return x05Var.m57674e();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9287o1
    /* JADX INFO: renamed from: p */
    public final void mo50128p() {
        this.f48904h = true;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x022e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0238  */
    @Override // com.google.android.gms.internal.ads.InterfaceC9287o1
    public final void zzc() throws Throwable {
        int i10;
        long j10;
        int i11;
        dz5 dz5Var;
        int i12;
        int i13;
        boolean z10;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i14;
        ti5 ti5Var;
        int iMo48450c;
        int i15;
        int i16 = 0;
        String str4 = null;
        for (int i17 = 0; i17 == 0 && !this.f48904h; i17 = iMo48450c) {
            try {
                long j11 = this.f48903g.f44327a;
                z15 z15VarM50127g = m50127g(j11, str4);
                this.f48907k = z15VarM50127g;
                mi5 mi5Var = this.f48899c;
                long jMo46823b = mi5Var.mo46823b(z15VarM50127g);
                if (this.f48904h) {
                    dz5 dz5Var2 = this.f48900d;
                    if (dz5Var2.mo48451j() != -1) {
                        this.f48903g.f44327a = dz5Var2.mo48451j();
                    }
                    wz4.m57651a(this.f48899c);
                    return;
                }
                List list = (List) mi5Var.mo46820I0().get("ETag");
                str4 = (list == null || list.isEmpty()) ? null : (String) list.get(i16);
                if (jMo46823b != -1) {
                    jMo46823b += j11;
                    this.f48910n.m55384v();
                }
                long j12 = jMo46823b;
                rz5 rz5Var = this.f48910n;
                Map mapMo46820I0 = mi5Var.mo46820I0();
                List list2 = (List) mapMo46820I0.get("icy-br");
                j10 = -1;
                if (list2 != null) {
                    try {
                        String str5 = (String) list2.get(i16);
                        try {
                            i12 = Integer.parseInt(str5) * 1000;
                            if (i12 > 0) {
                                i13 = i12;
                                z10 = true;
                            } else {
                                try {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 17);
                                    sb2.append("Invalid bitrate: ");
                                    sb2.append(str5);
                                    t82.m56035c("IcyHeaders", sb2.toString());
                                    z10 = false;
                                    i13 = -1;
                                } catch (NumberFormatException unused) {
                                    t82.m56035c("IcyHeaders", "Invalid bitrate header: ".concat(String.valueOf(str5)));
                                    i13 = i12;
                                    z10 = false;
                                }
                            }
                        } catch (NumberFormatException unused2) {
                            i12 = -1;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i10 = 0;
                        i11 = i10;
                        if (i11 != 1) {
                            dz5Var = this.f48900d;
                            if (dz5Var.mo48451j() != j10) {
                                this.f48903g.f44327a = dz5Var.mo48451j();
                            }
                        }
                        wz4.m57651a(this.f48899c);
                        throw th;
                    }
                } else {
                    z10 = false;
                    i13 = -1;
                }
                List list3 = (List) mapMo46820I0.get("icy-genre");
                if (list3 != null) {
                    str = (String) list3.get(0);
                    z10 = true;
                } else {
                    str = null;
                }
                List list4 = (List) mapMo46820I0.get("icy-name");
                if (list4 != null) {
                    str2 = (String) list4.get(0);
                    z10 = true;
                } else {
                    str2 = null;
                }
                List list5 = (List) mapMo46820I0.get("icy-url");
                if (list5 != null) {
                    str3 = (String) list5.get(0);
                    z10 = true;
                } else {
                    str3 = null;
                }
                List list6 = (List) mapMo46820I0.get("icy-pub");
                if (list6 != null) {
                    zEquals = ((String) list6.get(0)).equals("1");
                    z10 = true;
                } else {
                    zEquals = false;
                }
                List list7 = (List) mapMo46820I0.get("icy-metaint");
                if (list7 != null) {
                    String str6 = (String) list7.get(0);
                    try {
                        i15 = Integer.parseInt(str6);
                        if (i15 > 0) {
                            i14 = i15;
                            z10 = true;
                        } else {
                            try {
                                StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 27);
                                sb3.append("Invalid metadata interval: ");
                                sb3.append(str6);
                                t82.m56035c("IcyHeaders", sb3.toString());
                                i14 = -1;
                            } catch (NumberFormatException unused3) {
                                t82.m56035c("IcyHeaders", "Invalid metadata interval: ".concat(String.valueOf(str6)));
                                i14 = i15;
                            }
                        }
                    } catch (NumberFormatException unused4) {
                        i15 = -1;
                    }
                } else {
                    i14 = -1;
                }
                rz5Var.m55364G(z10 ? new C9145k9(i13, str, str2, str3, zEquals, i14) : null);
                mi5 mi5Var2 = this.f48899c;
                rz5 rz5Var2 = this.f48910n;
                if (rz5Var2.m55363F() == null || rz5Var2.m55363F().f51239f == -1) {
                    ti5Var = mi5Var2;
                } else {
                    xx5 xx5Var = new xx5(mi5Var2, rz5Var2.m55363F().f51239f, this);
                    InterfaceC9293o7 interfaceC9293o7M55379X = rz5Var2.m55379X();
                    this.f48908l = interfaceC9293o7M55379X;
                    interfaceC9293o7M55379X.mo47478b(rz5.f55917J);
                    ti5Var = xx5Var;
                }
                dz5 dz5Var3 = this.f48900d;
                dz5Var3.mo48449b(ti5Var, this.f48898b, mi5Var2.mo46820I0(), j11, j12, this.f48901e);
                if (rz5Var2.m55363F() != null) {
                    dz5Var3.zzc();
                }
                if (this.f48905i) {
                    dz5Var3.mo48448a(j11, this.f48906j);
                    i10 = 0;
                    try {
                        this.f48905i = false;
                    } catch (Throwable th3) {
                        th = th3;
                        i11 = i10;
                        if (i11 != 1) {
                            dz5Var = this.f48900d;
                            if (dz5Var.mo48451j() != j10) {
                                this.f48903g.f44327a = dz5Var.mo48451j();
                            }
                        }
                        wz4.m57651a(this.f48899c);
                        throw th;
                    }
                } else {
                    i10 = 0;
                }
                iMo48450c = i10;
                while (iMo48450c == 0) {
                    try {
                        if (this.f48904h) {
                            iMo48450c = i10;
                            break;
                        }
                        try {
                            du1 du1Var = this.f48902f;
                            du1Var.m48365c();
                            iMo48450c = dz5Var3.mo48450c(this.f48903g);
                            long jMo48451j = dz5Var3.mo48451j();
                            if (jMo48451j > rz5Var2.m55360C() + j11) {
                                du1Var.m48364b();
                                rz5Var2.m55362E().post(rz5Var2.m55361D());
                                j11 = jMo48451j;
                            }
                        } catch (InterruptedException unused5) {
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        i11 = iMo48450c;
                        if (i11 != 1) {
                            dz5Var = this.f48900d;
                            if (dz5Var.mo48451j() != j10) {
                                this.f48903g.f44327a = dz5Var.mo48451j();
                            }
                        }
                        wz4.m57651a(this.f48899c);
                        throw th;
                    }
                }
                if (iMo48450c == 1) {
                    iMo48450c = i10;
                } else if (dz5Var3.mo48451j() != -1) {
                    this.f48903g.f44327a = dz5Var3.mo48451j();
                }
                wz4.m57651a(mi5Var2);
                i16 = i10;
            } catch (Throwable th5) {
                th = th5;
                i10 = i16;
                j10 = -1;
            }
        }
    }
}
