package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class av0 extends zr0 implements ni5, xn5 {

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ int f43042w = 0;

    /* JADX INFO: renamed from: c */
    public final Context f43043c;

    /* JADX INFO: renamed from: d */
    public final ju0 f43044d;

    /* JADX INFO: renamed from: e */
    public final C9173l0 f43045e;

    /* JADX INFO: renamed from: f */
    public final hs0 f43046f;

    /* JADX INFO: renamed from: g */
    public final WeakReference f43047g;

    /* JADX INFO: renamed from: h */
    public final uz5 f43048h;

    /* JADX INFO: renamed from: i */
    public xj5 f43049i;

    /* JADX INFO: renamed from: j */
    public ByteBuffer f43050j;

    /* JADX INFO: renamed from: k */
    public boolean f43051k;

    /* JADX INFO: renamed from: l */
    public yr0 f43052l;

    /* JADX INFO: renamed from: m */
    public int f43053m;

    /* JADX INFO: renamed from: n */
    public int f43054n;

    /* JADX INFO: renamed from: o */
    public long f43055o;

    /* JADX INFO: renamed from: p */
    public final String f43056p;

    /* JADX INFO: renamed from: q */
    public final int f43057q;

    /* JADX INFO: renamed from: s */
    public Integer f43059s;

    /* JADX INFO: renamed from: t */
    public final ArrayList f43060t;

    /* JADX INFO: renamed from: u */
    public volatile mu0 f43061u;

    /* JADX INFO: renamed from: r */
    public final Object f43058r = new Object();

    /* JADX INFO: renamed from: v */
    public final Set f43062v = new HashSet();

    /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:23:0x00f0  */
    public av0(Context context, hs0 hs0Var, is0 is0Var, Integer num) {
        final boolean z10;
        final tw4 tw4Var;
        this.f43043c = context;
        this.f43046f = hs0Var;
        this.f43059s = num;
        this.f43047g = new WeakReference(is0Var);
        ju0 ju0Var = new ju0(15000, 30000, 2500L, 5000L);
        this.f43044d = ju0Var;
        C9173l0 c9173l0 = new C9173l0(context);
        this.f43045e = c9173l0;
        if (C21183m1.m98904m()) {
            C21183m1.m98902k("SimpleExoPlayerAdapter initialize ".concat(toString()));
        }
        zr0.m58783I().incrementAndGet();
        rn5 rn5Var = new rn5(context, new nn5() { // from class: com.google.android.gms.internal.ads.vu0
            @Override // com.google.android.gms.internal.ads.nn5
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ in5[] mo53531a(Handler handler, InterfaceC9402r4 interfaceC9402r4, js5 js5Var, InterfaceC8838c interfaceC8838c, hx5 hx5Var) {
                return this.f58760a.m46615b0(handler, interfaceC9402r4, js5Var, interfaceC8838c, hx5Var);
            }
        });
        rn5Var.m55172a(c9173l0);
        rn5Var.m55173b(ju0Var);
        sn5 sn5VarM55174c = rn5Var.m55174c();
        this.f43049i = sn5VarM55174c;
        sn5VarM55174c.mo52900a(this);
        this.f43053m = 0;
        this.f43055o = 0L;
        this.f43054n = 0;
        this.f43060t = new ArrayList();
        this.f43061u = null;
        this.f43056p = (String) e64.m48572d(is0Var != null ? is0Var.mo50855O0() : null).mo48573a("");
        this.f43057q = is0Var != null ? is0Var.mo50861g() : 0;
        final String strM98852P = C19070s.m92441g().m98852P(context, is0Var.mo50860f().afmaVersion);
        if (!this.f43051k || this.f43050j.limit() <= 0) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43642R2)).booleanValue()) {
                if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue()) {
                    z10 = hs0Var.f49452i ? false : true;
                }
            } else if (hs0Var.f49452i) {
            }
            final tw4 tw4Var2 = hs0Var.f49455l ? new tw4() { // from class: com.google.android.gms.internal.ads.pu0
                @Override // com.google.android.gms.internal.ads.tw4
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ux4 mo46011k() {
                    return this.f54654a.m46610X(strM98852P, z10);
                }
            } : hs0Var.f49451h > 0 ? new tw4() { // from class: com.google.android.gms.internal.ads.ru0
                @Override // com.google.android.gms.internal.ads.tw4
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ux4 mo46011k() {
                    return this.f55812a.m46612Z(strM98852P, z10);
                }
            } : new tw4() { // from class: com.google.android.gms.internal.ads.qu0
                @Override // com.google.android.gms.internal.ads.tw4
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ux4 mo46011k() {
                    return this.f55166a.m46611Y(strM98852P, z10);
                }
            };
            tw4Var = hs0Var.f49452i ? new tw4() { // from class: com.google.android.gms.internal.ads.su0
                @Override // com.google.android.gms.internal.ads.tw4
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ux4 mo46011k() {
                    return this.f56600a.m46614a0(tw4Var2);
                }
            } : tw4Var2;
            ByteBuffer byteBuffer = this.f43050j;
            if (byteBuffer != null && byteBuffer.limit() > 0) {
                final byte[] bArr = new byte[this.f43050j.limit()];
                this.f43050j.get(bArr);
                tw4Var = new tw4() { // from class: com.google.android.gms.internal.ads.uu0
                    @Override // com.google.android.gms.internal.ads.tw4
                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ ux4 mo46011k() {
                        int i10 = av0.f43042w;
                        ux4 ux4VarMo46011k = tw4Var.mo46011k();
                        byte[] bArr2 = bArr;
                        return new nu0(new ps4(bArr2), bArr2.length, ux4VarMo46011k);
                    }
                };
            }
        } else {
            final byte[] bArr2 = new byte[this.f43050j.limit()];
            this.f43050j.get(bArr2);
            tw4Var = new tw4() { // from class: com.google.android.gms.internal.ads.ou0
                @Override // com.google.android.gms.internal.ads.tw4
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ux4 mo46011k() {
                    int i10 = av0.f43042w;
                    return new ps4(bArr2);
                }
            };
        }
        this.f43048h = new uz5(tw4Var, ((Boolean) C19327a0.m93451c().m58502d(b40.f44079q)).booleanValue() ? new InterfaceC8995g6() { // from class: com.google.android.gms.internal.ads.xu0
            @Override // com.google.android.gms.internal.ads.InterfaceC8995g6
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC8809b6[] mo49626k() {
                int i10 = av0.f43042w;
                return new InterfaceC8809b6[]{new C9335pc(), new C9408ra(), new C8889dc(InterfaceC9709zd.f61001a, 32, null, null, m94.m52735r(), null)};
            }
        } : new InterfaceC8995g6() { // from class: com.google.android.gms.internal.ads.wu0
            @Override // com.google.android.gms.internal.ads.InterfaceC8995g6
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC8809b6[] mo49626k() {
                int i10 = av0.f43042w;
                return new InterfaceC8809b6[]{new C9335pc(), new C9408ra()};
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: A */
    public final long mo46591A() {
        if (m46618d0() && this.f43061u.m53138k()) {
            return Math.min(this.f43053m, this.f43061u.m53135P0());
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: B */
    public final long mo46592B() {
        if (m46618d0()) {
            return this.f43061u.m53140m();
        }
        synchronized (this.f43058r) {
            while (true) {
                ArrayList arrayList = this.f43060t;
                if (!arrayList.isEmpty()) {
                    long j10 = this.f43055o;
                    Map mapMo46820I0 = ((mh5) arrayList.remove(0)).mo46820I0();
                    long j11 = 0;
                    if (mapMo46820I0 != null) {
                        for (Map.Entry entry : mapMo46820I0.entrySet()) {
                            if (entry != null) {
                                try {
                                    if (entry.getKey() != null && o54.m53739e("content-length", (CharSequence) entry.getKey()) && entry.getValue() != null && ((List) entry.getValue()).get(0) != null) {
                                        j11 = Long.parseLong((String) ((List) entry.getValue()).get(0));
                                        break;
                                    }
                                } catch (NumberFormatException unused) {
                                    continue;
                                }
                            }
                        }
                    }
                    this.f43055o = j10 + j11;
                }
            }
        }
        return this.f43055o;
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: C */
    public final int mo46593C() {
        return this.f43054n;
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: D */
    public final void mo46594D(boolean z10) {
        if (this.f43049i == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            this.f43049i.mo52928v();
            if (i10 >= 2) {
                return;
            }
            C9173l0 c9173l0 = this.f43045e;
            C9621x c9621xM58046d = c9173l0.m52102p().m58046d();
            c9621xM58046d.m57664H(i10, !z10);
            c9173l0.m52103q(c9621xM58046d);
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: E */
    public final long mo46595E() {
        return this.f43049i.mo52932z();
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: F */
    public final long mo46596F() {
        return this.f43053m;
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: K */
    public final Integer mo46597K() {
        return this.f43059s;
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: L */
    public final void mo46598L(Integer num) {
        this.f43059s = num;
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: M */
    public final void mo46599M(Uri[] uriArr, String str) {
        mo46600N(uriArr, str, ByteBuffer.allocate(0), false);
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: N */
    public final void mo46600N(Uri[] uriArr, String str, ByteBuffer byteBuffer, boolean z10) {
        ky5 az5Var;
        if (this.f43049i != null) {
            this.f43050j = byteBuffer;
            this.f43051k = z10;
            int length = uriArr.length;
            if (length == 1) {
                az5Var = m46609W(uriArr[0]);
            } else {
                ky5[] ky5VarArr = new ky5[length];
                for (int i10 = 0; i10 < uriArr.length; i10++) {
                    ky5VarArr[i10] = m46609W(uriArr[i10]);
                }
                az5Var = new az5(false, false, new sx5(), ky5VarArr);
            }
            this.f43049i.mo52903d(az5Var);
            this.f43049i.mo52904e();
            zr0.m58784J().incrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: O */
    public final void mo46601O(yr0 yr0Var) {
        this.f43052l = yr0Var;
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: P */
    public final void mo46602P() {
        xj5 xj5Var = this.f43049i;
        if (xj5Var != null) {
            xj5Var.mo52902c(this);
            this.f43049i.mo52866C();
            this.f43049i = null;
            zr0.m58784J().decrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: Q */
    public final void mo46603Q(Surface surface, boolean z10) {
        if (surface != null && !surface.isValid()) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Skipping setVideoSurface on invalid surface.");
        } else {
            xj5 xj5Var = this.f43049i;
            if (xj5Var != null) {
                xj5Var.mo52865B(surface);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: R */
    public final void mo46604R(float f10, boolean z10) {
        xj5 xj5Var = this.f43049i;
        if (xj5Var != null) {
            xj5Var.mo52864A(f10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: S */
    public final void mo46605S() {
        this.f43049i.mo52887P0();
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: T */
    public final void mo46606T(long j10) {
        this.f43049i.mo55285b(j10);
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: U */
    public final void mo46607U(int i10) {
        this.f43044d.m51480m(i10);
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: V */
    public final void mo46608V(int i10) {
        this.f43044d.m51481n(i10);
    }

    /* JADX INFO: renamed from: W */
    public final ky5 m46609W(Uri uri) {
        qz5 qz5Var = new qz5();
        qz5Var.m54902b(uri);
        C9332p9 c9332p9M54903c = qz5Var.m54903c();
        uz5 uz5Var = this.f43048h;
        uz5Var.m56810a(this.f43046f.f49449f);
        return uz5Var.m56811b(c9332p9M54903c);
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ ux4 m46610X(String str, boolean z10) {
        av0 av0Var = true != z10 ? null : this;
        hs0 hs0Var = this.f43046f;
        return new dv0(str, av0Var, hs0Var.f49447d, hs0Var.f49448e, hs0Var.f49456m, hs0Var.f49457n);
    }

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ ux4 m46611Y(String str, boolean z10) {
        c55 c55Var = new c55();
        c55Var.m47636a(str);
        c55Var.m47640e(true != z10 ? null : this);
        hs0 hs0Var = this.f43046f;
        c55Var.m47637b(hs0Var.f49447d);
        c55Var.m47638c(hs0Var.f49448e);
        c55Var.m47639d(true);
        return c55Var.mo46011k();
    }

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ ux4 m46612Z(String str, boolean z10) {
        av0 av0Var = true != z10 ? null : this;
        hs0 hs0Var = this.f43046f;
        iu0 iu0Var = new iu0(str, av0Var, hs0Var.f49447d, hs0Var.f49448e, hs0Var.f49451h);
        this.f43062v.add(new WeakReference(iu0Var));
        return iu0Var;
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: a */
    public final void mo46613a(vn5 vn5Var, int i10) {
        yr0 yr0Var = this.f43052l;
        if (yr0Var != null) {
            yr0Var.mo47291M(i10);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final /* synthetic */ ux4 m46614a0(tw4 tw4Var) {
        ux4 ux4VarMo46011k = tw4Var.mo46011k();
        ku0 ku0Var = new ku0() { // from class: com.google.android.gms.internal.ads.yu0
            @Override // com.google.android.gms.internal.ads.ku0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo51957a(boolean z10, long j10) {
                this.f60505a.m46616c0(z10, j10);
            }
        };
        return new mu0(this.f43043c, ux4VarMo46011k, this.f43056p, this.f43057q, this, ku0Var);
    }

    /* JADX INFO: renamed from: b0 */
    public final /* synthetic */ in5[] m46615b0(Handler handler, InterfaceC9402r4 interfaceC9402r4, js5 js5Var, InterfaceC8838c interfaceC8838c, hx5 hx5Var) {
        ww5 ww5Var = ww5.f59400a;
        Context context = this.f43043c;
        qu5 qu5Var = new qu5(context, new zv5(context, null, null), ww5Var, false, handler, js5Var, new cu5(context).m47950a());
        C9624x2 c9624x2 = new C9624x2(context);
        c9624x2.m57679a(ww5Var);
        c9624x2.m57680b(handler);
        c9624x2.m57681c(interfaceC9402r4);
        return new in5[]{qu5Var, c9624x2.m57682d()};
    }

    /* JADX INFO: renamed from: c0 */
    public final /* synthetic */ void m46616c0(boolean z10, long j10) {
        yr0 yr0Var = this.f43052l;
        if (yr0Var != null) {
            yr0Var.mo47309c(z10, j10);
        }
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: d */
    public final void mo46617d(vn5 vn5Var, int i10, long j10) {
        this.f43054n += i10;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m46618d0() {
        return this.f43061u != null && this.f43061u.m53137i();
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: f */
    public final void mo46619f(vn5 vn5Var, lv5 lv5Var, dj5 dj5Var) {
        is0 is0Var = (is0) this.f43047g.get();
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue() || is0Var == null) {
            return;
        }
        HashMap map = new HashMap();
        String str = lv5Var.f52280o;
        if (str != null) {
            map.put("audioMime", str);
        }
        String str2 = lv5Var.f52281p;
        if (str2 != null) {
            map.put("audioSampleMime", str2);
        }
        String str3 = lv5Var.f52276k;
        if (str3 != null) {
            map.put("audioCodec", str3);
        }
        is0Var.mo54430i("onMetadataEvent", map);
    }

    public final void finalize() {
        zr0.m58783I().decrementAndGet();
        if (C21183m1.m98904m()) {
            C21183m1.m98902k("SimpleExoPlayerAdapter finalize ".concat(toString()));
        }
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: g */
    public final void mo46620g(vn5 vn5Var, C8933ek c8933ek) {
        yr0 yr0Var = this.f43052l;
        if (yr0Var != null) {
            yr0Var.mo47307b("onPlayerError", c8933ek);
        }
    }

    @Override // com.google.android.gms.internal.ads.ni5
    /* JADX INFO: renamed from: h */
    public final void mo46621h(ux4 ux4Var, z15 z15Var, boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: j */
    public final void mo46622j(vn5 vn5Var, zx5 zx5Var, ey5 ey5Var, IOException iOException, boolean z10) {
        yr0 yr0Var = this.f43052l;
        if (yr0Var != null) {
            if (this.f43046f.f49453j) {
                yr0Var.mo47305a("onLoadException", iOException);
            } else {
                yr0Var.mo47307b("onLoadError", iOException);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: l */
    public final void mo46623l(vn5 vn5Var, Object obj, long j10) {
        yr0 yr0Var = this.f43052l;
        if (yr0Var != null) {
            yr0Var.mo47331x();
        }
    }

    @Override // com.google.android.gms.internal.ads.ni5
    /* JADX INFO: renamed from: m */
    public final void mo46624m(ux4 ux4Var, z15 z15Var, boolean z10, int i10) {
        this.f43053m += i10;
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: n */
    public final void mo46625n(vn5 vn5Var, lv5 lv5Var, dj5 dj5Var) {
        is0 is0Var = (is0) this.f43047g.get();
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue() || is0Var == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("frameRate", String.valueOf(lv5Var.f52248A));
        map.put("bitRate", String.valueOf(lv5Var.f52275j));
        int i10 = lv5Var.f52288w;
        int i11 = lv5Var.f52289x;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 1 + String.valueOf(i11).length());
        sb2.append(i10);
        sb2.append("x");
        sb2.append(i11);
        map.put(C11807bt.f67118z, sb2.toString());
        String str = lv5Var.f52280o;
        if (str != null) {
            map.put("videoMime", str);
        }
        String str2 = lv5Var.f52281p;
        if (str2 != null) {
            map.put("videoSampleMime", str2);
        }
        String str3 = lv5Var.f52276k;
        if (str3 != null) {
            map.put("videoCodec", str3);
        }
        is0Var.mo54430i("onMetadataEvent", map);
    }

    @Override // com.google.android.gms.internal.ads.ni5
    /* JADX INFO: renamed from: o */
    public final void mo46626o(ux4 ux4Var, z15 z15Var, boolean z10) {
        if (ux4Var instanceof mh5) {
            synchronized (this.f43058r) {
                this.f43060t.add((mh5) ux4Var);
            }
        } else if (ux4Var instanceof mu0) {
            this.f43061u = (mu0) ux4Var;
            final is0 is0Var = (is0) this.f43047g.get();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue() && is0Var != null && this.f43061u.m53136h()) {
                final HashMap map = new HashMap();
                map.put("gcacheHit", String.valueOf(this.f43061u.m53138k()));
                map.put("gcacheDownloaded", String.valueOf(this.f43061u.m53139l()));
                C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zu0
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        int i10 = av0.f43042w;
                        is0Var.mo54430i("onGcacheInfoEvent", map);
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ni5
    /* JADX INFO: renamed from: p */
    public final void mo46627p(ux4 ux4Var, z15 z15Var, boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.xn5
    /* JADX INFO: renamed from: q */
    public final void mo46628q(vn5 vn5Var, df0 df0Var) {
        yr0 yr0Var = this.f43052l;
        if (yr0Var != null) {
            yr0Var.mo47332y(df0Var.f45925a, df0Var.f45926b);
        }
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: r */
    public final void mo46629r(int i10) {
        Iterator it = this.f43062v.iterator();
        while (it.hasNext()) {
            iu0 iu0Var = (iu0) ((WeakReference) it.next()).get();
            if (iu0Var != null) {
                iu0Var.m50898S0(i10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: s */
    public final boolean mo46630s() {
        return this.f43049i != null;
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: t */
    public final int mo46631t() {
        return this.f43049i.mo52872H0();
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: u */
    public final long mo46632u() {
        return this.f43049i.mo52919m();
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: v */
    public final void mo46633v(boolean z10) {
        this.f43049i.mo52867D(z10);
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: w */
    public final void mo46634w(int i10) {
        this.f43044d.m51478k(i10);
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: x */
    public final void mo46635x(int i10) {
        this.f43044d.m51479l(i10);
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: y */
    public final long mo46636y() {
        return this.f43049i.mo52889Q0();
    }

    @Override // com.google.android.gms.internal.ads.zr0
    /* JADX INFO: renamed from: z */
    public final long mo46637z() {
        if (m46618d0()) {
            return 0L;
        }
        return this.f43053m;
    }
}
