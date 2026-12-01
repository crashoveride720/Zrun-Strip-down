package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Collections;
import java.util.List;
import p518og.InterfaceFutureC16850n;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.BinderC19428q3;
import p680vd.InterfaceC19475y2;
import p743y0.C20374l;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class gs1 {

    /* JADX INFO: renamed from: a */
    public int f48524a;

    /* JADX INFO: renamed from: b */
    public InterfaceC19475y2 f48525b;

    /* JADX INFO: renamed from: c */
    public l70 f48526c;

    /* JADX INFO: renamed from: d */
    public View f48527d;

    /* JADX INFO: renamed from: e */
    public List f48528e;

    /* JADX INFO: renamed from: g */
    public BinderC19428q3 f48530g;

    /* JADX INFO: renamed from: h */
    public Bundle f48531h;

    /* JADX INFO: renamed from: i */
    public sv0 f48532i;

    /* JADX INFO: renamed from: j */
    public sv0 f48533j;

    /* JADX INFO: renamed from: k */
    public sv0 f48534k;

    /* JADX INFO: renamed from: l */
    public ye2 f48535l;

    /* JADX INFO: renamed from: m */
    public InterfaceFutureC16850n f48536m;

    /* JADX INFO: renamed from: n */
    public qq0 f48537n;

    /* JADX INFO: renamed from: o */
    public View f48538o;

    /* JADX INFO: renamed from: p */
    public View f48539p;

    /* JADX INFO: renamed from: q */
    public InterfaceC19071a f48540q;

    /* JADX INFO: renamed from: r */
    public double f48541r;

    /* JADX INFO: renamed from: s */
    public t70 f48542s;

    /* JADX INFO: renamed from: t */
    public t70 f48543t;

    /* JADX INFO: renamed from: u */
    public String f48544u;

    /* JADX INFO: renamed from: x */
    public float f48547x;

    /* JADX INFO: renamed from: y */
    public String f48548y;

    /* JADX INFO: renamed from: v */
    public final C20374l f48545v = new C20374l();

    /* JADX INFO: renamed from: w */
    public final C20374l f48546w = new C20374l();

    /* JADX INFO: renamed from: f */
    public List f48529f = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: G */
    public static gs1 m49868G(ah0 ah0Var) {
        try {
            return m49873L(m49875N(ah0Var.mo46251O0(), ah0Var), ah0Var.mo46252P0(), (View) m49874M(ah0Var.mo46256g()), ah0Var.mo46257i(), ah0Var.mo46241G0(), ah0Var.mo46254e(), ah0Var.mo46255f(), ah0Var.mo46248L0(), (View) m49874M(ah0Var.mo46250N0()), ah0Var.mo46258l(), ah0Var.mo46247K0(), ah0Var.mo46249M0(), ah0Var.mo46246J0(), ah0Var.mo46243H0(), ah0Var.mo46245I0(), ah0Var.mo46260q());
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Failed to get native ad assets from unified ad mapper", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: H */
    public static gs1 m49869H(xg0 xg0Var) {
        try {
            fs1 fs1VarM49875N = m49875N(xg0Var.m57836b2(), null);
            l70 l70VarM57842o2 = xg0Var.m57842o2();
            View view = (View) m49874M(xg0Var.m57840l());
            String strM57839i = xg0Var.m57839i();
            List listM57827G0 = xg0Var.m57827G0();
            String strM57837e = xg0Var.m57837e();
            Bundle bundleM57835R1 = xg0Var.m57835R1();
            String strM57832L0 = xg0Var.m57832L0();
            View view2 = (View) m49874M(xg0Var.m57841m());
            InterfaceC19071a interfaceC19071aM57844z = xg0Var.m57844z();
            String strM57829I0 = xg0Var.m57829I0();
            t70 t70VarM57828H0 = xg0Var.m57828H0();
            gs1 gs1Var = new gs1();
            gs1Var.f48524a = 1;
            gs1Var.f48525b = fs1VarM49875N;
            gs1Var.f48526c = l70VarM57842o2;
            gs1Var.f48527d = view;
            gs1Var.m49905f0("headline", strM57839i);
            gs1Var.f48528e = listM57827G0;
            gs1Var.m49905f0("body", strM57837e);
            gs1Var.f48531h = bundleM57835R1;
            gs1Var.m49905f0("call_to_action", strM57832L0);
            gs1Var.f48538o = view2;
            gs1Var.f48540q = interfaceC19071aM57844z;
            gs1Var.m49905f0("advertiser", strM57829I0);
            gs1Var.f48543t = t70VarM57828H0;
            return gs1Var;
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Failed to get native ad from content ad mapper", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: I */
    public static gs1 m49870I(wg0 wg0Var) {
        try {
            fs1 fs1VarM49875N = m49875N(wg0Var.m57400v3(), null);
            l70 l70VarM57387Q3 = wg0Var.m57387Q3();
            View view = (View) m49874M(wg0Var.m57398m());
            String strM57396i = wg0Var.m57396i();
            List listM57380G0 = wg0Var.m57380G0();
            String strM57393e = wg0Var.m57393e();
            Bundle bundleM57390b2 = wg0Var.m57390b2();
            String strM57384L0 = wg0Var.m57384L0();
            View view2 = (View) m49874M(wg0Var.m57389U3());
            InterfaceC19071a interfaceC19071aM57392d4 = wg0Var.m57392d4();
            String strM57382J0 = wg0Var.m57382J0();
            String strM57383K0 = wg0Var.m57383K0();
            double dM57388R1 = wg0Var.m57388R1();
            t70 t70VarM57381H0 = wg0Var.m57381H0();
            try {
                gs1 gs1Var = new gs1();
                gs1Var.f48524a = 2;
                gs1Var.f48525b = fs1VarM49875N;
                gs1Var.f48526c = l70VarM57387Q3;
                gs1Var.f48527d = view;
                gs1Var.m49905f0("headline", strM57396i);
                gs1Var.f48528e = listM57380G0;
                gs1Var.m49905f0("body", strM57393e);
                gs1Var.f48531h = bundleM57390b2;
                gs1Var.m49905f0("call_to_action", strM57384L0);
                gs1Var.f48538o = view2;
                gs1Var.f48540q = interfaceC19071aM57392d4;
                gs1Var.m49905f0("store", strM57382J0);
                gs1Var.m49905f0("price", strM57383K0);
                gs1Var.f48541r = dM57388R1;
                gs1Var.f48542s = t70VarM57381H0;
                return gs1Var;
            } catch (RemoteException e10) {
                e = e10;
                int i10 = C21183m1.f102850b;
                C0195o.m908g("Failed to get native ad from app install ad mapper", e);
                return 0;
            }
        } catch (RemoteException e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: J */
    public static gs1 m49871J(wg0 wg0Var) {
        try {
            return m49873L(m49875N(wg0Var.m57400v3(), null), wg0Var.m57387Q3(), (View) m49874M(wg0Var.m57398m()), wg0Var.m57396i(), wg0Var.m57380G0(), wg0Var.m57393e(), wg0Var.m57390b2(), wg0Var.m57384L0(), (View) m49874M(wg0Var.m57389U3()), wg0Var.m57392d4(), wg0Var.m57382J0(), wg0Var.m57383K0(), wg0Var.m57388R1(), wg0Var.m57381H0(), null, LlmConfig.TEMPERATURE_MIN);
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Failed to get native ad assets from app install ad mapper", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: K */
    public static gs1 m49872K(xg0 xg0Var) {
        try {
            return m49873L(m49875N(xg0Var.m57836b2(), null), xg0Var.m57842o2(), (View) m49874M(xg0Var.m57840l()), xg0Var.m57839i(), xg0Var.m57827G0(), xg0Var.m57837e(), xg0Var.m57835R1(), xg0Var.m57832L0(), (View) m49874M(xg0Var.m57841m()), xg0Var.m57844z(), null, null, -1.0d, xg0Var.m57828H0(), xg0Var.m57829I0(), LlmConfig.TEMPERATURE_MIN);
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Failed to get native ad assets from content ad mapper", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: L */
    public static gs1 m49873L(InterfaceC19475y2 interfaceC19475y2, l70 l70Var, View view, String str, List list, String str2, Bundle bundle, String str3, View view2, InterfaceC19071a interfaceC19071a, String str4, String str5, double d10, t70 t70Var, String str6, float f10) {
        gs1 gs1Var = new gs1();
        gs1Var.f48524a = 6;
        gs1Var.f48525b = interfaceC19475y2;
        gs1Var.f48526c = l70Var;
        gs1Var.f48527d = view;
        gs1Var.m49905f0("headline", str);
        gs1Var.f48528e = list;
        gs1Var.m49905f0("body", str2);
        gs1Var.f48531h = bundle;
        gs1Var.m49905f0("call_to_action", str3);
        gs1Var.f48538o = view2;
        gs1Var.f48540q = interfaceC19071a;
        gs1Var.m49905f0("store", str4);
        gs1Var.m49905f0("price", str5);
        gs1Var.f48541r = d10;
        gs1Var.f48542s = t70Var;
        gs1Var.m49905f0("advertiser", str6);
        gs1Var.m49909h0(f10);
        return gs1Var;
    }

    /* JADX INFO: renamed from: M */
    public static Object m49874M(InterfaceC19071a interfaceC19071a) {
        if (interfaceC19071a == null) {
            return null;
        }
        return BinderC19072b.m92463z0(interfaceC19071a);
    }

    /* JADX INFO: renamed from: N */
    public static fs1 m49875N(InterfaceC19475y2 interfaceC19475y2, ah0 ah0Var) {
        if (interfaceC19475y2 == null) {
            return null;
        }
        return new fs1(interfaceC19475y2, ah0Var);
    }

    /* JADX INFO: renamed from: A */
    public final synchronized void m49876A(int i10) {
        this.f48524a = i10;
    }

    /* JADX INFO: renamed from: B */
    public final synchronized C20374l m49877B() {
        return this.f48545v;
    }

    /* JADX INFO: renamed from: C */
    public final synchronized float m49878C() {
        return this.f48547x;
    }

    /* JADX INFO: renamed from: D */
    public final synchronized String m49879D() {
        return this.f48548y;
    }

    /* JADX INFO: renamed from: E */
    public final synchronized C20374l m49880E() {
        return this.f48546w;
    }

    /* JADX INFO: renamed from: F */
    public final synchronized void m49881F() {
        try {
            sv0 sv0Var = this.f48532i;
            if (sv0Var != null) {
                sv0Var.destroy();
                this.f48532i = null;
            }
            sv0 sv0Var2 = this.f48533j;
            if (sv0Var2 != null) {
                sv0Var2.destroy();
                this.f48533j = null;
            }
            sv0 sv0Var3 = this.f48534k;
            if (sv0Var3 != null) {
                sv0Var3.destroy();
                this.f48534k = null;
            }
            InterfaceFutureC16850n interfaceFutureC16850n = this.f48536m;
            if (interfaceFutureC16850n != null) {
                interfaceFutureC16850n.cancel(false);
                this.f48536m = null;
            }
            qq0 qq0Var = this.f48537n;
            if (qq0Var != null) {
                qq0Var.cancel(false);
                this.f48537n = null;
            }
            this.f48535l = null;
            this.f48545v.clear();
            this.f48546w.clear();
            this.f48525b = null;
            this.f48526c = null;
            this.f48527d = null;
            this.f48528e = null;
            this.f48531h = null;
            this.f48538o = null;
            this.f48539p = null;
            this.f48540q = null;
            this.f48542s = null;
            this.f48543t = null;
            this.f48544u = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: O */
    public final synchronized void m49882O(InterfaceC19475y2 interfaceC19475y2) {
        this.f48525b = interfaceC19475y2;
    }

    /* JADX INFO: renamed from: P */
    public final synchronized void m49883P(l70 l70Var) {
        this.f48526c = l70Var;
    }

    /* JADX INFO: renamed from: Q */
    public final synchronized void m49884Q(List list) {
        this.f48528e = list;
    }

    /* JADX INFO: renamed from: R */
    public final synchronized void m49885R(List list) {
        this.f48529f = list;
    }

    /* JADX INFO: renamed from: S */
    public final synchronized void m49886S(BinderC19428q3 binderC19428q3) {
        this.f48530g = binderC19428q3;
    }

    /* JADX INFO: renamed from: T */
    public final synchronized void m49887T(View view) {
        this.f48538o = view;
    }

    /* JADX INFO: renamed from: U */
    public final synchronized void m49888U(View view) {
        this.f48539p = view;
    }

    /* JADX INFO: renamed from: V */
    public final synchronized void m49889V(double d10) {
        this.f48541r = d10;
    }

    /* JADX INFO: renamed from: W */
    public final synchronized void m49890W(t70 t70Var) {
        this.f48542s = t70Var;
    }

    /* JADX INFO: renamed from: X */
    public final synchronized void m49891X(t70 t70Var) {
        this.f48543t = t70Var;
    }

    /* JADX INFO: renamed from: Y */
    public final synchronized void m49892Y(String str) {
        this.f48544u = str;
    }

    /* JADX INFO: renamed from: Z */
    public final synchronized void m49893Z(sv0 sv0Var) {
        this.f48532i = sv0Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized View m49894a() {
        return this.f48527d;
    }

    /* JADX INFO: renamed from: a0 */
    public final synchronized void m49895a0(sv0 sv0Var) {
        this.f48533j = sv0Var;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized String m49896b() {
        return m49913j0("headline");
    }

    /* JADX INFO: renamed from: b0 */
    public final synchronized void m49897b0(sv0 sv0Var) {
        this.f48534k = sv0Var;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized List m49898c() {
        return this.f48528e;
    }

    /* JADX INFO: renamed from: c0 */
    public final synchronized void m49899c0(InterfaceFutureC16850n interfaceFutureC16850n) {
        this.f48536m = interfaceFutureC16850n;
    }

    /* JADX INFO: renamed from: d */
    public final t70 m49900d() {
        List list = this.f48528e;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Object obj = this.f48528e.get(0);
        if (obj instanceof IBinder) {
            return s70.m55552a6((IBinder) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: d0 */
    public final synchronized void m49901d0(ye2 ye2Var) {
        this.f48535l = ye2Var;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized List m49902e() {
        return this.f48529f;
    }

    /* JADX INFO: renamed from: e0 */
    public final synchronized void m49903e0(qq0 qq0Var) {
        this.f48537n = qq0Var;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized BinderC19428q3 m49904f() {
        return this.f48530g;
    }

    /* JADX INFO: renamed from: f0 */
    public final synchronized void m49905f0(String str, String str2) {
        C20374l c20374l = this.f48546w;
        try {
            if (str2 == null) {
                c20374l.remove(str);
            } else {
                c20374l.put(str, str2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized String m49906g() {
        return m49913j0("body");
    }

    /* JADX INFO: renamed from: g0 */
    public final synchronized void m49907g0(String str, e70 e70Var) {
        C20374l c20374l = this.f48545v;
        try {
            if (e70Var == null) {
                c20374l.remove(str);
            } else {
                c20374l.put(str, e70Var);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized Bundle m49908h() {
        try {
            if (this.f48531h == null) {
                this.f48531h = new Bundle();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f48531h;
    }

    /* JADX INFO: renamed from: h0 */
    public final synchronized void m49909h0(float f10) {
        this.f48547x = f10;
    }

    /* JADX INFO: renamed from: i */
    public final synchronized String m49910i() {
        return m49913j0("call_to_action");
    }

    /* JADX INFO: renamed from: i0 */
    public final synchronized void m49911i0(String str) {
        this.f48548y = str;
    }

    /* JADX INFO: renamed from: j */
    public final synchronized View m49912j() {
        return this.f48538o;
    }

    /* JADX INFO: renamed from: j0 */
    public final synchronized String m49913j0(String str) {
        return (String) this.f48546w.get(str);
    }

    /* JADX INFO: renamed from: k */
    public final synchronized View m49914k() {
        return this.f48539p;
    }

    /* JADX INFO: renamed from: k0 */
    public final synchronized int m49915k0() {
        return this.f48524a;
    }

    /* JADX INFO: renamed from: l */
    public final synchronized InterfaceC19071a m49916l() {
        return this.f48540q;
    }

    /* JADX INFO: renamed from: l0 */
    public final synchronized InterfaceC19475y2 m49917l0() {
        return this.f48525b;
    }

    /* JADX INFO: renamed from: m */
    public final synchronized String m49918m() {
        return m49913j0("store");
    }

    /* JADX INFO: renamed from: m0 */
    public final synchronized l70 m49919m0() {
        return this.f48526c;
    }

    /* JADX INFO: renamed from: n */
    public final synchronized String m49920n() {
        return m49913j0("price");
    }

    /* JADX INFO: renamed from: o */
    public final synchronized double m49921o() {
        return this.f48541r;
    }

    /* JADX INFO: renamed from: p */
    public final synchronized t70 m49922p() {
        return this.f48542s;
    }

    /* JADX INFO: renamed from: q */
    public final synchronized String m49923q() {
        return m49913j0("advertiser");
    }

    /* JADX INFO: renamed from: r */
    public final synchronized t70 m49924r() {
        return this.f48543t;
    }

    /* JADX INFO: renamed from: s */
    public final synchronized String m49925s() {
        return this.f48544u;
    }

    /* JADX INFO: renamed from: t */
    public final synchronized sv0 m49926t() {
        return this.f48532i;
    }

    /* JADX INFO: renamed from: u */
    public final synchronized sv0 m49927u() {
        return this.f48533j;
    }

    /* JADX INFO: renamed from: v */
    public final synchronized boolean m49928v() {
        return this.f48533j != null;
    }

    /* JADX INFO: renamed from: w */
    public final synchronized sv0 m49929w() {
        return this.f48534k;
    }

    /* JADX INFO: renamed from: x */
    public final synchronized InterfaceFutureC16850n m49930x() {
        return this.f48536m;
    }

    /* JADX INFO: renamed from: y */
    public final synchronized qq0 m49931y() {
        return this.f48537n;
    }

    /* JADX INFO: renamed from: z */
    public final synchronized ye2 m49932z() {
        return this.f48535l;
    }
}
