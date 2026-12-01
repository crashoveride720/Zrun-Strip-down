package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.ccg.C11902a;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class bt0 extends nr0 implements TextureView.SurfaceTextureListener, yr0 {

    /* JADX INFO: renamed from: c */
    public final is0 f44685c;

    /* JADX INFO: renamed from: d */
    public final js0 f44686d;

    /* JADX INFO: renamed from: e */
    public final hs0 f44687e;

    /* JADX INFO: renamed from: f */
    public final j22 f44688f;

    /* JADX INFO: renamed from: g */
    public mr0 f44689g;

    /* JADX INFO: renamed from: h */
    public Surface f44690h;

    /* JADX INFO: renamed from: i */
    public zr0 f44691i;

    /* JADX INFO: renamed from: j */
    public String f44692j;

    /* JADX INFO: renamed from: k */
    public String[] f44693k;

    /* JADX INFO: renamed from: l */
    public boolean f44694l;

    /* JADX INFO: renamed from: m */
    public int f44695m;

    /* JADX INFO: renamed from: n */
    public gs0 f44696n;

    /* JADX INFO: renamed from: o */
    public final boolean f44697o;

    /* JADX INFO: renamed from: p */
    public boolean f44698p;

    /* JADX INFO: renamed from: q */
    public boolean f44699q;

    /* JADX INFO: renamed from: r */
    public int f44700r;

    /* JADX INFO: renamed from: s */
    public int f44701s;

    /* JADX INFO: renamed from: t */
    public float f44702t;

    public bt0(Context context, js0 js0Var, is0 is0Var, boolean z10, boolean z11, hs0 hs0Var, j22 j22Var) {
        super(context);
        this.f44695m = 1;
        this.f44685c = is0Var;
        this.f44686d = js0Var;
        this.f44697o = z10;
        this.f44687e = hs0Var;
        js0Var.m51468a(this);
        this.f44688f = j22Var;
    }

    /* JADX INFO: renamed from: Y */
    public static String m47278Y(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + length + 1 + String.valueOf(message).length());
        sb2.append(str);
        sb2.append(WatchConstant.FAT_FS_ROOT);
        sb2.append(canonicalName);
        sb2.append(SystemInfoUtil.COLON);
        sb2.append(message);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: A */
    public final void mo47279A(int i10) {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null) {
            zr0Var.mo46634w(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: B */
    public final void mo47280B(int i10) {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null) {
            zr0Var.mo46635x(i10);
        }
    }

    /* JADX INFO: renamed from: C */
    public final zr0 m47281C(Integer num) {
        hs0 hs0Var = this.f44687e;
        is0 is0Var = this.f44685c;
        av0 av0Var = new av0(is0Var.getContext(), hs0Var, is0Var, num);
        int i10 = C21183m1.f102850b;
        C0195o.m906e("ExoPlayerAdapter initialized.");
        return av0Var;
    }

    /* JADX INFO: renamed from: D */
    public final String m47282D() {
        is0 is0Var = this.f44685c;
        return C19070s.m92441g().m98852P(is0Var.getContext(), is0Var.mo50860f().afmaVersion);
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m47283E() {
        float fM53102c = this.f53472b.m53102c();
        zr0 zr0Var = this.f44691i;
        if (zr0Var == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Trying to set volume before player is initialized.");
            return;
        }
        try {
            zr0Var.mo46604R(fM53102c, false);
        } catch (IOException e10) {
            int i11 = C21183m1.f102850b;
            C0195o.m908g("", e10);
        }
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ void m47284F() {
        mr0 mr0Var = this.f44689g;
        if (mr0Var != null) {
            mr0Var.mo53083p();
        }
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m47285G() {
        mr0 mr0Var = this.f44689g;
        if (mr0Var != null) {
            mr0Var.mo53080i();
        }
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m47286H(String str) {
        mr0 mr0Var = this.f44689g;
        if (mr0Var != null) {
            mr0Var.mo53079c("ExoPlayerAdapter error", str);
        }
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ void m47287I() {
        mr0 mr0Var = this.f44689g;
        if (mr0Var != null) {
            mr0Var.zzc();
        }
    }

    /* JADX INFO: renamed from: J */
    public final /* synthetic */ void m47288J() {
        mr0 mr0Var = this.f44689g;
        if (mr0Var != null) {
            mr0Var.mo53081j();
        }
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ void m47289K() {
        mr0 mr0Var = this.f44689g;
        if (mr0Var != null) {
            mr0Var.mo53082k();
        }
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ void m47290L(int i10, int i11) {
        mr0 mr0Var = this.f44689g;
        if (mr0Var != null) {
            mr0Var.mo53077a(i10, i11);
        }
    }

    @Override // com.google.android.gms.internal.ads.yr0
    /* JADX INFO: renamed from: M */
    public final void mo47291M(int i10) {
        if (this.f44695m != i10) {
            this.f44695m = i10;
            if (i10 == 3) {
                m47303X();
                return;
            }
            if (i10 != 4) {
                return;
            }
            if (this.f44687e.f49444a) {
                m47310c0();
            }
            this.f44686d.m51473f();
            this.f53472b.m53104e();
            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.qs0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f55136a.m47285G();
                }
            });
        }
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ void m47292N() {
        mr0 mr0Var = this.f44689g;
        if (mr0Var != null) {
            mr0Var.mo53074H0();
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0, com.google.android.gms.internal.ads.ls0
    /* JADX INFO: renamed from: N0 */
    public final void mo47293N0() {
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.at0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f43001a.m47283E();
            }
        });
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ void m47294O(int i10) {
        mr0 mr0Var = this.f44689g;
        if (mr0Var != null) {
            mr0Var.onWindowVisibilityChanged(i10);
        }
    }

    /* JADX INFO: renamed from: P */
    public final /* synthetic */ void m47295P(boolean z10, long j10) {
        this.f44685c.mo50847E0(z10, j10);
    }

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ void m47296Q(String str) {
        mr0 mr0Var = this.f44689g;
        if (mr0Var != null) {
            mr0Var.mo53078b("ExoPlayerAdapter exception", str);
        }
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ void m47297R() {
        mr0 mr0Var = this.f44689g;
        if (mr0Var != null) {
            mr0Var.mo53075J0();
        }
    }

    /* JADX INFO: renamed from: S */
    public final boolean m47298S() {
        zr0 zr0Var = this.f44691i;
        return (zr0Var == null || !zr0Var.mo46630s() || this.f44694l) ? false : true;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m47299T() {
        return m47298S() && this.f44695m != 1;
    }

    /* JADX INFO: renamed from: U */
    public final void m47300U(boolean z10, Integer num) {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null && !z10) {
            zr0Var.mo46598L(num);
            return;
        }
        if (this.f44692j == null || this.f44690h == null) {
            return;
        }
        if (z10) {
            if (!m47298S()) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("No valid ExoPlayerAdapter exists when switch source.");
                return;
            } else {
                zr0Var.mo46605S();
                m47301V();
            }
        }
        if (this.f44692j.startsWith("cache:")) {
            xt0 xt0VarMo50867z0 = this.f44685c.mo50867z0(this.f44692j);
            if (xt0VarMo50867z0 instanceof gu0) {
                zr0 zr0VarM50042v = ((gu0) xt0VarMo50867z0).m50042v();
                this.f44691i = zr0VarM50042v;
                zr0VarM50042v.mo46598L(num);
                if (!this.f44691i.mo46630s()) {
                    int i11 = C21183m1.f102850b;
                    C0195o.m907f("Precached video player has been released.");
                    return;
                }
            } else {
                if (!(xt0VarMo50867z0 instanceof du0)) {
                    String strValueOf = String.valueOf(this.f44692j);
                    int i12 = C21183m1.f102850b;
                    C0195o.m907f("Stream cache miss: ".concat(strValueOf));
                    return;
                }
                du0 du0Var = (du0) xt0VarMo50867z0;
                String strM47282D = m47282D();
                ByteBuffer byteBufferM48359A = du0Var.m48359A();
                boolean zM48362z = du0Var.m48362z();
                String strM48361w = du0Var.m48361w();
                if (strM48361w == null) {
                    int i13 = C21183m1.f102850b;
                    C0195o.m907f("Stream cache URL is null.");
                    return;
                } else {
                    zr0 zr0VarM47281C = m47281C(num);
                    this.f44691i = zr0VarM47281C;
                    zr0VarM47281C.mo46600N(new Uri[]{Uri.parse(strM48361w)}, strM47282D, byteBufferM48359A, zM48362z);
                }
            }
        } else {
            this.f44691i = m47281C(num);
            String strM47282D2 = m47282D();
            Uri[] uriArr = new Uri[this.f44693k.length];
            int i14 = 0;
            while (true) {
                String[] strArr = this.f44693k;
                if (i14 >= strArr.length) {
                    break;
                }
                uriArr[i14] = Uri.parse(strArr[i14]);
                i14++;
            }
            this.f44691i.mo46599M(uriArr, strM47282D2);
        }
        this.f44691i.mo46601O(this);
        m47302W(this.f44690h, false);
        if (this.f44691i.mo46630s()) {
            int iMo46631t = this.f44691i.mo46631t();
            this.f44695m = iMo46631t;
            if (iMo46631t == 3) {
                m47303X();
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m47301V() {
        if (this.f44691i != null) {
            m47302W(null, true);
            zr0 zr0Var = this.f44691i;
            if (zr0Var != null) {
                zr0Var.mo46601O(null);
                this.f44691i.mo46602P();
                this.f44691i = null;
            }
            this.f44695m = 1;
            this.f44694l = false;
            this.f44698p = false;
            this.f44699q = false;
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m47302W(Surface surface, boolean z10) {
        if (surface != null && !surface.isValid()) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Trying to set an invalid surface to player adapter.");
            return;
        }
        zr0 zr0Var = this.f44691i;
        if (zr0Var == null) {
            int i11 = C21183m1.f102850b;
            C0195o.m907f("Trying to set surface before player is initialized.");
            return;
        }
        try {
            zr0Var.mo46603Q(surface, z10);
        } catch (IOException e10) {
            int i12 = C21183m1.f102850b;
            C0195o.m908g("", e10);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m47303X() {
        if (this.f44698p) {
            return;
        }
        this.f44698p = true;
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ns0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f53483a.m47284F();
            }
        });
        mo47293N0();
        this.f44686d.m51469b();
        if (this.f44699q) {
            mo47318k();
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m47304Z() {
        m47306a0(this.f44700r, this.f44701s);
    }

    @Override // com.google.android.gms.internal.ads.yr0
    /* JADX INFO: renamed from: a */
    public final void mo47305a(String str, Exception exc) {
        final String strM47278Y = m47278Y("onLoadException", exc);
        String strConcat = "ExoPlayerAdapter exception: ".concat(strM47278Y);
        int i10 = C21183m1.f102850b;
        C0195o.m907f(strConcat);
        C19070s.m92446l().m57512m(exc, "AdExoPlayerView.onException");
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.os0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f54034a.m47296Q(strM47278Y);
            }
        });
    }

    /* JADX INFO: renamed from: a0 */
    public final void m47306a0(int i10, int i11) {
        float f10 = i11 > 0 ? i10 / i11 : 1.0f;
        if (this.f44702t != f10) {
            this.f44702t = f10;
            requestLayout();
        }
    }

    @Override // com.google.android.gms.internal.ads.yr0
    /* JADX INFO: renamed from: b */
    public final void mo47307b(String str, Exception exc) {
        final String strM47278Y = m47278Y(str, exc);
        String strConcat = "ExoPlayerAdapter error: ".concat(strM47278Y);
        int i10 = C21183m1.f102850b;
        C0195o.m907f(strConcat);
        this.f44694l = true;
        if (this.f44687e.f49444a) {
            m47310c0();
        }
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ss0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f56564a.m47286H(strM47278Y);
            }
        });
        C19070s.m92446l().m57512m(exc, "AdExoPlayerView.onError");
    }

    /* JADX INFO: renamed from: b0 */
    public final void m47308b0() {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null) {
            zr0Var.mo46594D(true);
        }
    }

    @Override // com.google.android.gms.internal.ads.yr0
    /* JADX INFO: renamed from: c */
    public final void mo47309c(final boolean z10, final long j10) {
        if (this.f44685c != null) {
            kq0.f51522f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zs0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f61255a.m47295P(z10, j10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m47310c0() {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null) {
            zr0Var.mo46594D(false);
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: d */
    public final void mo47311d(int i10) {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null) {
            zr0Var.mo46607U(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: e */
    public final void mo47312e(int i10) {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null) {
            zr0Var.mo46608V(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: f */
    public final void mo47313f(int i10) {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null) {
            zr0Var.mo46629r(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: g */
    public final String mo47314g() {
        return "ExoPlayer/2".concat(true != this.f44697o ? "" : " spherical");
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: h */
    public final void mo47315h(mr0 mr0Var) {
        this.f44689g = mr0Var;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: i */
    public final void mo47316i(String str) {
        if (str != null) {
            mo47333z(str, null, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: j */
    public final void mo47317j() {
        if (m47298S()) {
            this.f44691i.mo46605S();
            m47301V();
        }
        js0 js0Var = this.f44686d;
        js0Var.m51473f();
        this.f53472b.m53104e();
        js0Var.m51470c();
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: k */
    public final void mo47318k() {
        if (!m47299T()) {
            this.f44699q = true;
            return;
        }
        if (this.f44687e.f49444a) {
            m47308b0();
        }
        this.f44691i.mo46633v(true);
        this.f44686d.m51472e();
        this.f53472b.m53103d();
        this.f53471a.m47913a();
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ts0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f57354a.m47287I();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: l */
    public final void mo47319l() {
        if (m47299T()) {
            if (this.f44687e.f49444a) {
                m47310c0();
            }
            this.f44691i.mo46633v(false);
            this.f44686d.m51473f();
            this.f53472b.m53104e();
            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.us0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f58062a.m47288J();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: m */
    public final int mo47320m() {
        if (m47299T()) {
            return (int) this.f44691i.mo46636y();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: n */
    public final int mo47321n() {
        if (m47299T()) {
            return (int) this.f44691i.mo46632u();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: o */
    public final void mo47322o(int i10) {
        if (m47299T()) {
            this.f44691i.mo46606T(i10);
        }
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f10 = this.f44702t;
        if (f10 != LlmConfig.TEMPERATURE_MIN && this.f44696n == null) {
            float f11 = measuredWidth;
            float f12 = f11 / measuredHeight;
            if (f10 > f12) {
                measuredHeight = (int) (f11 / f10);
            }
            if (f10 < f12) {
                measuredWidth = (int) (measuredHeight * f10);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        gs0 gs0Var = this.f44696n;
        if (gs0Var != null) {
            gs0Var.m49863b(measuredWidth, measuredHeight);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        j22 j22Var;
        if (this.f44697o) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44095qf)).booleanValue() && (j22Var = this.f44688f) != null) {
                i22 i22VarM51083a = j22Var.m51083a();
                i22VarM51083a.m50570c(C11902a.f67838w, "svp_aepv");
                i22VarM51083a.m50571d();
            }
            gs0 gs0Var = new gs0(getContext());
            this.f44696n = gs0Var;
            gs0Var.m49862a(surfaceTexture, i10, i11);
            gs0 gs0Var2 = this.f44696n;
            gs0Var2.start();
            SurfaceTexture surfaceTextureM49865d = gs0Var2.m49865d();
            if (surfaceTextureM49865d != null) {
                surfaceTexture = surfaceTextureM49865d;
            } else {
                this.f44696n.m49864c();
                this.f44696n = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.f44690h = surface;
        if (this.f44691i == null) {
            m47300U(false, null);
        } else {
            m47302W(surface, true);
            if (!this.f44687e.f49444a) {
                m47308b0();
            }
        }
        if (this.f44700r == 0 || this.f44701s == 0) {
            m47306a0(i10, i11);
        } else {
            m47304Z();
        }
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.vs0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f58738a.m47289K();
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        mo47319l();
        gs0 gs0Var = this.f44696n;
        if (gs0Var != null) {
            gs0Var.m49864c();
            this.f44696n = null;
        }
        if (this.f44691i != null) {
            m47310c0();
            Surface surface = this.f44690h;
            if (surface != null) {
                surface.release();
            }
            this.f44690h = null;
            m47302W(null, true);
        }
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.xs0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f59872a.m47292N();
            }
        });
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, final int i10, final int i11) {
        gs0 gs0Var = this.f44696n;
        if (gs0Var != null) {
            gs0Var.m49863b(i10, i11);
        }
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ws0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f59289a.m47290L(i10, i11);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f44686d.m51471d(this);
        this.f53471a.m47914b(surfaceTexture, this.f44689g);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(final int i10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 46);
        sb2.append("AdExoPlayerView3 window visibility changed to ");
        sb2.append(i10);
        C21183m1.m98902k(sb2.toString());
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ys0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f60489a.m47294O(i10);
            }
        });
        super.onWindowVisibilityChanged(i10);
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: p */
    public final void mo47323p(float f10, float f11) {
        gs0 gs0Var = this.f44696n;
        if (gs0Var != null) {
            gs0Var.m49866e(f10, f11);
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: q */
    public final int mo47324q() {
        return this.f44700r;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: r */
    public final int mo47325r() {
        return this.f44701s;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: s */
    public final long mo47326s() {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null) {
            return zr0Var.mo46637z();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: t */
    public final long mo47327t() {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null) {
            return zr0Var.mo46591A();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: u */
    public final long mo47328u() {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null) {
            return zr0Var.mo46592B();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: v */
    public final int mo47329v() {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null) {
            return zr0Var.mo46593C();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: w */
    public final Integer mo47330w() {
        zr0 zr0Var = this.f44691i;
        if (zr0Var != null) {
            return zr0Var.mo46597K();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.yr0
    /* JADX INFO: renamed from: x */
    public final void mo47331x() {
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ps0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f54621a.m47297R();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.yr0
    /* JADX INFO: renamed from: y */
    public final void mo47332y(int i10, int i11) {
        this.f44700r = i10;
        this.f44701s = i11;
        m47304Z();
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: z */
    public final void mo47333z(String str, String[] strArr, Integer num) {
        if (str == null) {
            return;
        }
        if (strArr == null) {
            this.f44693k = new String[]{str};
        } else {
            this.f44693k = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        String str2 = this.f44692j;
        boolean z10 = false;
        if (this.f44687e.f49454k && str2 != null && !str.equals(str2) && this.f44695m == 4) {
            z10 = true;
        }
        this.f44692j = str;
        m47300U(z10, num);
    }
}
