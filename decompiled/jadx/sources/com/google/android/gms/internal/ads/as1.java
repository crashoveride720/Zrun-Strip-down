package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.InterfaceC19336b2;
import p680vd.InterfaceC19355e2;
import p680vd.InterfaceC19415o2;
import p743y0.C20363a;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class as1 extends f91 {

    /* JADX INFO: renamed from: J */
    public static final m94 f42946J = m94.m52740w("3010", "3008", "1005", "1009", "2011", "2007");

    /* JADX INFO: renamed from: A */
    public boolean f42947A;

    /* JADX INFO: renamed from: B */
    public final qo0 f42948B;

    /* JADX INFO: renamed from: C */
    public final C9017gs f42949C;

    /* JADX INFO: renamed from: D */
    public final VersionInfoParcel f42950D;

    /* JADX INFO: renamed from: E */
    public final Context f42951E;

    /* JADX INFO: renamed from: F */
    public final ds1 f42952F;

    /* JADX INFO: renamed from: G */
    public final ym2 f42953G;

    /* JADX INFO: renamed from: H */
    public final Map f42954H;

    /* JADX INFO: renamed from: I */
    public final List f42955I;

    /* JADX INFO: renamed from: l */
    public final Executor f42956l;

    /* JADX INFO: renamed from: m */
    public final gs1 f42957m;

    /* JADX INFO: renamed from: n */
    public final os1 f42958n;

    /* JADX INFO: renamed from: o */
    public final gt1 f42959o;

    /* JADX INFO: renamed from: p */
    public final ls1 f42960p;

    /* JADX INFO: renamed from: q */
    public final qs1 f42961q;

    /* JADX INFO: renamed from: r */
    public final lh5 f42962r;

    /* JADX INFO: renamed from: s */
    public final lh5 f42963s;

    /* JADX INFO: renamed from: t */
    public final lh5 f42964t;

    /* JADX INFO: renamed from: u */
    public final lh5 f42965u;

    /* JADX INFO: renamed from: v */
    public final lh5 f42966v;

    /* JADX INFO: renamed from: w */
    public fu1 f42967w;

    /* JADX INFO: renamed from: x */
    public boolean f42968x;

    /* JADX INFO: renamed from: y */
    public boolean f42969y;

    /* JADX INFO: renamed from: z */
    public boolean f42970z;

    public as1(e91 e91Var, Executor executor, gs1 gs1Var, os1 os1Var, gt1 gt1Var, ls1 ls1Var, qs1 qs1Var, lh5 lh5Var, lh5 lh5Var2, lh5 lh5Var3, lh5 lh5Var4, lh5 lh5Var5, qo0 qo0Var, C9017gs c9017gs, VersionInfoParcel versionInfoParcel, Context context, ds1 ds1Var, ym2 ym2Var, C9467sw c9467sw) {
        super(e91Var);
        this.f42956l = executor;
        this.f42957m = gs1Var;
        this.f42958n = os1Var;
        this.f42959o = gt1Var;
        this.f42960p = ls1Var;
        this.f42961q = qs1Var;
        this.f42962r = lh5Var;
        this.f42963s = lh5Var2;
        this.f42964t = lh5Var3;
        this.f42965u = lh5Var4;
        this.f42966v = lh5Var5;
        this.f42948B = qo0Var;
        this.f42949C = c9017gs;
        this.f42950D = versionInfoParcel;
        this.f42951E = context;
        this.f42952F = ds1Var;
        this.f42953G = ym2Var;
        this.f42954H = new HashMap();
        this.f42955I = new ArrayList();
    }

    /* JADX INFO: renamed from: s */
    public static boolean m46504s(View view) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44128sc)).booleanValue()) {
            return view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point());
        }
        C19070s.m92441g();
        long jM98831j0 = C21148d2.m98831j0(view);
        if (view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point())) {
            if (jM98831j0 >= ((Integer) C19327a0.m93451c().m58502d(b40.f44146tc)).intValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: A */
    public final synchronized void m46505A(InterfaceC19415o2 interfaceC19415o2) {
        this.f42953G.m58282a(interfaceC19415o2);
    }

    /* JADX INFO: renamed from: B */
    public final void m46506B(Bundle bundle) {
        final sv0 sv0VarM49926t = this.f42957m.m49926t();
        if (sv0VarM49926t == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Video webview is null");
            return;
        }
        try {
            final JSONObject jSONObject = new JSONObject();
            for (String str : bundle.keySet()) {
                jSONObject.put(str, bundle.get(str));
            }
            this.f42956l.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.xr1
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    m94 m94Var = as1.f42946J;
                    sv0VarM49926t.mo54432j("onVideoEvent", jSONObject);
                }
            });
        } catch (JSONException e10) {
            int i11 = C21183m1.f102850b;
            C0195o.m905d("Error reading event signals", e10);
        }
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m46507C() {
        try {
            gs1 gs1Var = this.f42957m;
            int iM49915k0 = gs1Var.m49915k0();
            if (iM49915k0 == 1) {
                r80 r80VarM54825a = this.f42961q.m54825a();
                if (r80VarM54825a != null) {
                    m46524T("Google", true);
                    r80VarM54825a.mo54141V2((h80) this.f42962r.m52294p());
                    return;
                }
                return;
            }
            if (iM49915k0 == 2) {
                o80 o80VarM54826b = this.f42961q.m54826b();
                if (o80VarM54826b != null) {
                    m46524T("Google", true);
                    o80VarM54826b.mo52674F3((f80) this.f42963s.m52294p());
                    return;
                }
                return;
            }
            if (iM49915k0 == 3) {
                x80 x80VarM54830f = this.f42961q.m54830f(gs1Var.m49925s());
                if (x80VarM54830f != null) {
                    if (gs1Var.m49926t() != null) {
                        m46552v("Google", true);
                    }
                    x80VarM54830f.mo54183C1((k80) this.f42966v.m52294p());
                    return;
                }
                return;
            }
            if (iM49915k0 == 6) {
                e90 e90VarM54827c = this.f42961q.m54827c();
                if (e90VarM54827c != null) {
                    m46524T("Google", true);
                    e90VarM54827c.mo47697L2((j90) this.f42964t.m52294p());
                    return;
                }
                return;
            }
            if (iM49915k0 != 7) {
                int i10 = C21183m1.f102850b;
                C0195o.m904c("Wrong native template id!");
            } else {
                qd0 qd0VarM54829e = this.f42961q.m54829e();
                if (qd0VarM54829e != null) {
                    qd0VarM54829e.mo53807J1((kd0) this.f42965u.m52294p());
                }
            }
        } catch (RemoteException e10) {
            int i11 = C21183m1.f102850b;
            C0195o.m905d("RemoteException when notifyAdLoad is called", e10);
        }
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ void m46508D() {
        this.f42958n.mo51984u();
        this.f42957m.m49881F();
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m46511G(boolean z10) {
        fu1 fu1Var = this.f42967w;
        if (fu1Var != null) {
            this.f42958n.mo51970f(null, fu1Var.mo47354d4(), this.f42967w.mo47338H0(), this.f42967w.mo47342L0(), z10, m46523S(), 0);
        } else {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Ad should be associated with an ad view before calling recordCustomClickGesture()");
        }
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m46512H(View view, boolean z10, int i10) {
        fu1 fu1Var = this.f42967w;
        if (fu1Var != null) {
            this.f42958n.mo51970f(view, fu1Var.mo47354d4(), this.f42967w.mo47338H0(), this.f42967w.mo47342L0(), z10, m46523S(), i10);
        } else {
            int i11 = C21183m1.f102850b;
            C0195o.m902a("Ad should be associated with an ad view before calling performClickForCustomGesture()");
        }
    }

    /* JADX INFO: renamed from: J */
    public final /* synthetic */ gs1 m46514J() {
        return this.f42957m;
    }

    /* JADX INFO: renamed from: K */
    public final synchronized void m46515K(String str) {
        this.f42958n.mo51964S(str);
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ fu1 m46516L() {
        return this.f42967w;
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Map m46517M() {
        return this.f42954H;
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final synchronized void m46509E(fu1 fu1Var) {
        Iterator<String> itKeys;
        View view;
        InterfaceC8831bs interfaceC8831bsM49852b;
        try {
            if (!this.f42968x) {
                this.f42967w = fu1Var;
                this.f42959o.m49939a(fu1Var);
                this.f42958n.mo51965a(fu1Var.mo47354d4(), fu1Var.mo47342L0(), fu1Var.mo47339I0(), fu1Var, fu1Var);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43473H3)).booleanValue() && (interfaceC8831bsM49852b = this.f42949C.m49852b()) != null) {
                    interfaceC8831bsM49852b.mo47248h(fu1Var.mo47354d4());
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43404D2)).booleanValue()) {
                    z43 z43Var = this.f47426b;
                    if (z43Var.f60762k0 && (itKeys = z43Var.f60760j0.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            fu1 fu1Var2 = this.f42967w;
                            WeakReference weakReference = fu1Var2 == null ? null : (WeakReference) fu1Var2.mo47338H0().get(next);
                            this.f42954H.put(next, Boolean.FALSE);
                            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                                ViewOnAttachStateChangeListenerC9430rw viewOnAttachStateChangeListenerC9430rw = new ViewOnAttachStateChangeListenerC9430rw(this.f42951E, view);
                                this.f42955I.add(viewOnAttachStateChangeListenerC9430rw);
                                viewOnAttachStateChangeListenerC9430rw.m55313a(new pr1(this, next));
                            }
                        }
                    }
                }
                if (fu1Var.mo47337G0() != null) {
                    fu1Var.mo47337G0().m55313a(this.f42948B);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final void m46510F(fu1 fu1Var) {
        this.f42958n.mo51966b(fu1Var.mo47354d4(), fu1Var.mo47338H0());
        if (fu1Var.mo47358o2() != null) {
            fu1Var.mo47358o2().setClickable(false);
            fu1Var.mo47358o2().removeAllViews();
        }
        if (fu1Var.mo47337G0() != null) {
            fu1Var.mo47337G0().m55314b(this.f42948B);
        }
        this.f42967w = null;
    }

    /* JADX INFO: renamed from: P */
    public final synchronized void m46520P(View view, Map map, Map map2) {
        this.f42959o.m49941c(this.f42967w);
        this.f42958n.mo51981q(view, map, map2, m46523S());
        this.f42969y = true;
    }

    /* JADX INFO: renamed from: Q */
    public final synchronized void m46521Q(View view, Map map, Map map2) {
        View viewM46522R;
        if (!this.f42970z && (viewM46522R = m46522R(map)) != null) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43502If)).booleanValue()) {
                Rect rect = new Rect();
                if (viewM46522R.getGlobalVisibleRect(rect, new Point()) && viewM46522R.getHeight() == rect.height() && viewM46522R.getWidth() == rect.width()) {
                    this.f42958n.mo51979p(view, map, map2, m46523S());
                    this.f42970z = true;
                }
            } else if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43519Jf)).booleanValue()) {
                s30 s30Var = b40.f43536Kf;
                if (((Float) C19327a0.m93451c().m58502d(s30Var)).floatValue() > 0.0d) {
                    double dFloatValue = ((Float) C19327a0.m93451c().m58502d(s30Var)).floatValue();
                    Rect rect2 = new Rect();
                    if (viewM46522R.getGlobalVisibleRect(rect2, new Point())) {
                        if (rect2.height() * rect2.width() >= ((double) (viewM46522R.getHeight() * viewM46522R.getWidth())) * (dFloatValue / 100.0d)) {
                            this.f42958n.mo51979p(view, map, map2, m46523S());
                            this.f42970z = true;
                        }
                    }
                }
            } else if (m46504s(viewM46522R)) {
                this.f42958n.mo51979p(view, map, map2, m46523S());
                this.f42970z = true;
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public final synchronized View m46522R(Map map) {
        if (map != null) {
            m94 m94Var = f42946J;
            int size = m94Var.size();
            int i10 = 0;
            while (i10 < size) {
                WeakReference weakReference = (WeakReference) map.get((String) m94Var.get(i10));
                i10++;
                if (weakReference != null) {
                    return (View) weakReference.get();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    public final synchronized ImageView.ScaleType m46523S() {
        fu1 fu1Var = this.f42967w;
        if (fu1Var == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Ad should be associated with an ad view before calling getMediaviewScaleType()");
            return null;
        }
        InterfaceC19071a interfaceC19071aMo47343M0 = fu1Var.mo47343M0();
        if (interfaceC19071aMo47343M0 != null) {
            return (ImageView.ScaleType) BinderC19072b.m92463z0(interfaceC19071aMo47343M0);
        }
        return gt1.f48558k;
    }

    /* JADX INFO: renamed from: T */
    public final void m46524T(String str, boolean z10) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43425E6)).booleanValue()) {
            m46552v("Google", true);
            return;
        }
        InterfaceFutureC16850n interfaceFutureC16850nM49930x = this.f42957m.m49930x();
        if (interfaceFutureC16850nM49930x == null) {
            return;
        }
        jf4.m51336s(interfaceFutureC16850nM49930x, new qr1(this, "Google", true), this.f42956l);
    }

    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final void m46513I(View view, ye2 ye2Var) {
        sv0 sv0VarM49929w = this.f42957m.m49929w();
        if (!this.f42960p.mo51936d() || ye2Var == null || sv0VarM49929w == null || view == null) {
            return;
        }
        C19070s.m92459y().mo55639j(ye2Var.m58208a(), view);
    }

    /* JADX INFO: renamed from: V */
    public final synchronized void m46526V() {
        if (this.f42969y) {
            return;
        }
        this.f42958n.mo51961O0();
    }

    /* JADX INFO: renamed from: W */
    public final synchronized void m46527W(Bundle bundle) {
        this.f42958n.mo51963R(bundle);
    }

    /* JADX INFO: renamed from: X */
    public final synchronized boolean m46528X(Bundle bundle) {
        if (this.f42969y) {
            return true;
        }
        boolean zMo51971g = this.f42958n.mo51971g(bundle);
        this.f42969y = zMo51971g;
        return zMo51971g;
    }

    /* JADX INFO: renamed from: Y */
    public final synchronized void m46529Y(Bundle bundle) {
        this.f42958n.mo51980p0(bundle);
    }

    /* JADX INFO: renamed from: Z */
    public final synchronized void m46530Z(final fu1 fu1Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43369B2)).booleanValue()) {
            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.tr1
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f57340a.m46509E(fu1Var);
                }
            });
        } else {
            m46509E(fu1Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.f91
    /* JADX INFO: renamed from: a */
    public final synchronized void mo46531a() {
        this.f42968x = true;
        this.f42956l.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.sr1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f56556a.m46508D();
            }
        });
        super.mo46531a();
    }

    /* JADX INFO: renamed from: a0 */
    public final synchronized void m46532a0(final fu1 fu1Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43369B2)).booleanValue()) {
            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ur1
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f58050a.m46510F(fu1Var);
                }
            });
        } else {
            m46510F(fu1Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.f91
    /* JADX INFO: renamed from: b */
    public final void mo46533b() {
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.yr1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f60483a.m46507C();
            }
        };
        Executor executor = this.f42956l;
        executor.execute(runnable);
        if (this.f42957m.m49915k0() != 7) {
            final os1 os1Var = this.f42958n;
            Objects.requireNonNull(os1Var);
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zr1
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    os1Var.mo51983t();
                }
            });
        }
        super.mo46533b();
    }

    /* JADX INFO: renamed from: b0 */
    public final synchronized void m46534b0(View view, View view2, Map map, Map map2, boolean z10) {
        sv0 sv0VarM49926t;
        this.f42959o.m49940b(this.f42967w);
        this.f42958n.mo51975k(view, view2, map, map2, z10, m46523S());
        if (this.f42947A) {
            gs1 gs1Var = this.f42957m;
            if (gs1Var.m49926t() != null && (sv0VarM49926t = gs1Var.m49926t()) != null) {
                sv0VarM49926t.mo54430i("onSdkAdUserInteractionClick", new C20363a());
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final synchronized void m46535c0(View view, MotionEvent motionEvent, View view2) {
        this.f42958n.mo51972h(view, motionEvent, view2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a A[Catch: all -> 0x000a, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000d, B:12:0x001f, B:14:0x0025, B:15:0x002f, B:17:0x0035, B:21:0x004a, B:24:0x005e, B:25:0x0066, B:27:0x006c, B:29:0x0080, B:31:0x0086, B:36:0x008d), top: B:41:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006c A[Catch: all -> 0x000a, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000d, B:12:0x001f, B:14:0x0025, B:15:0x002f, B:17:0x0035, B:21:0x004a, B:24:0x005e, B:25:0x0066, B:27:0x006c, B:29:0x0080, B:31:0x0086, B:36:0x008d), top: B:41:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008d A[Catch: all -> 0x000a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000d, B:12:0x001f, B:14:0x0025, B:15:0x002f, B:17:0x0035, B:21:0x004a, B:24:0x005e, B:25:0x0066, B:27:0x006c, B:29:0x0080, B:31:0x0086, B:36:0x008d), top: B:41:0x0001 }] */
    /* JADX INFO: renamed from: d0 */
    public final synchronized void m46536d0(View view, Map map, Map map2, boolean z10) {
        Iterator it;
        View view2;
        if (this.f42969y) {
            m46521Q(view, map, map2);
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43404D2)).booleanValue() && this.f47426b.f60762k0) {
            Map map3 = this.f42954H;
            Iterator it2 = map3.keySet().iterator();
            while (it2.hasNext()) {
                if (!((Boolean) map3.get((String) it2.next())).booleanValue()) {
                }
            }
            if (!z10) {
                m46520P(view, map, map2);
                m46521Q(view, map, map2);
                return;
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43816b5)).booleanValue()) {
                it = map.entrySet().iterator();
                while (it.hasNext()) {
                    view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                    if (view2 == null) {
                    }
                }
            }
        } else {
            if (!z10) {
                m46520P(view, map, map2);
                m46521Q(view, map, map2);
                return;
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43816b5)).booleanValue() && map != null) {
                it = map.entrySet().iterator();
                while (it.hasNext()) {
                    view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                    if (view2 == null && m46504s(view2)) {
                        m46520P(view, map, map2);
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final synchronized JSONObject m46537e0(View view, Map map, Map map2) {
        return this.f42958n.mo51974j(view, map, map2, m46523S());
    }

    /* JADX INFO: renamed from: f0 */
    public final synchronized JSONObject m46538f0(View view, Map map, Map map2) {
        return this.f42958n.mo51968d(view, map, map2, m46523S());
    }

    /* JADX INFO: renamed from: g0 */
    public final synchronized void m46539g0(View view) {
        this.f42958n.mo51967c(view);
    }

    /* JADX INFO: renamed from: h0 */
    public final synchronized void m46540h0(g90 g90Var) {
        this.f42958n.mo51978o(g90Var);
    }

    /* JADX INFO: renamed from: i0 */
    public final synchronized void m46541i0() {
        this.f42958n.mo51960N0();
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m46542k(InterfaceC19355e2 interfaceC19355e2) {
        this.f42958n.mo51973i(interfaceC19355e2);
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m46543l(InterfaceC19336b2 interfaceC19336b2) {
        this.f42958n.mo51976l(interfaceC19336b2);
    }

    /* JADX INFO: renamed from: m */
    public final synchronized void m46544m() {
        this.f42958n.mo51969e();
    }

    /* JADX INFO: renamed from: n */
    public final synchronized void m46545n() {
        fu1 fu1Var = this.f42967w;
        if (fu1Var == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Ad should be associated with an ad view before calling recordCustomClickGesture()");
        } else {
            final boolean z10 = fu1Var instanceof zs1;
            this.f42956l.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.vr1
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f58733a.m46511G(z10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: o */
    public final synchronized void m46546o(final View view, final int i10) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44165ud)).booleanValue()) {
            fu1 fu1Var = this.f42967w;
            if (fu1Var == null) {
                int i11 = C21183m1.f102850b;
                C0195o.m902a("Ad should be associated with an ad view before calling performClickForCustomGesture()");
            } else {
                final boolean z10 = fu1Var instanceof zs1;
                this.f42956l.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.wr1
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f59273a.m46512H(view, z10, i10);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final synchronized boolean m46547p() {
        return this.f42958n.mo51959H0();
    }

    /* JADX INFO: renamed from: q */
    public final synchronized int m46548q() {
        return this.f42958n.mo51977m();
    }

    /* JADX INFO: renamed from: r */
    public final synchronized boolean m46549r() {
        return this.f42958n.mo51985z();
    }

    /* JADX INFO: renamed from: t */
    public final boolean m46550t() {
        return this.f42960p.mo51935c();
    }

    /* JADX INFO: renamed from: u */
    public final String m46551u() {
        return this.f42960p.mo51938f();
    }

    /* JADX INFO: renamed from: v */
    public final ye2 m46552v(String str, boolean z10) {
        boolean z11;
        String str2;
        ue2 ue2Var;
        ve2 ve2Var;
        String str3;
        ls1 ls1Var = this.f42960p;
        if (ls1Var.mo51936d() && !TextUtils.isEmpty(str)) {
            gs1 gs1Var = this.f42957m;
            sv0 sv0VarM49929w = gs1Var.m49929w();
            sv0 sv0VarM49926t = gs1Var.m49926t();
            if (sv0VarM49929w == null && sv0VarM49926t == null) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("Omid display and video webview are null. Skipping initialization.");
                return null;
            }
            ls1Var.mo51939g();
            int iM57252c = ls1Var.mo51939g().m57252c();
            int i11 = iM57252c - 1;
            boolean z12 = false;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (iM57252c != 1) {
                        str3 = iM57252c != 2 ? "UNKNOWN" : "DISPLAY";
                    } else {
                        str3 = "VIDEO";
                    }
                    StringBuilder sb2 = new StringBuilder(str3.length() + 49);
                    sb2.append("Unknown omid media type: ");
                    sb2.append(str3);
                    sb2.append(". Not initializing Omid.");
                    String string = sb2.toString();
                    int i12 = C21183m1.f102850b;
                    C0195o.m907f(string);
                    return null;
                }
                if (sv0VarM49929w == null) {
                    int i13 = C21183m1.f102850b;
                    C0195o.m907f("Omid media type was display but there was no display webview.");
                    return null;
                }
                z11 = false;
                z12 = true;
            } else if (sv0VarM49926t != null) {
                z11 = true;
            } else {
                int i14 = C21183m1.f102850b;
                C0195o.m907f("Omid media type was video but there was no video webview.");
            }
            if (z12) {
                str2 = null;
            } else if (z11) {
                str2 = "javascript";
                sv0VarM49929w = sv0VarM49926t;
            } else {
                sv0VarM49929w = null;
                str2 = null;
            }
            if (sv0VarM49929w == null) {
                int i15 = C21183m1.f102850b;
                C0195o.m907f("Webview is null in InternalNativeAd");
                return null;
            }
            if (!C19070s.m92459y().mo55636g(this.f42951E)) {
                int i16 = C21183m1.f102850b;
                C0195o.m907f("Failed to initialize omid in InternalNativeAd");
                return null;
            }
            VersionInfoParcel versionInfoParcel = this.f42950D;
            int i17 = versionInfoParcel.buddyApkVersion;
            int i18 = versionInfoParcel.clientJarVersion;
            StringBuilder sb3 = new StringBuilder(String.valueOf(i17).length() + 1 + String.valueOf(i18).length());
            sb3.append(i17);
            sb3.append(".");
            sb3.append(i18);
            String string2 = sb3.toString();
            if (z11) {
                ue2Var = ue2.VIDEO;
                ve2Var = ve2.DEFINED_BY_JAVASCRIPT;
            } else {
                ue2Var = ue2.NATIVE_DISPLAY;
                ve2Var = gs1Var.m49915k0() == 3 ? ve2.UNSPECIFIED : ve2.ONE_PIXEL;
            }
            ye2 ye2VarMo55634e = C19070s.m92459y().mo55634e(string2, sv0VarM49929w.mo54453x(), "", "javascript", str2, str, ve2Var, ue2Var, this.f47426b.f60764l0);
            if (ye2VarMo55634e == null) {
                int i19 = C21183m1.f102850b;
                C0195o.m907f("Failed to create omid session in InternalNativeAd");
                return null;
            }
            gs1Var.m49901d0(ye2VarMo55634e);
            sv0VarM49929w.mo54417a1(ye2VarMo55634e);
            if (z11) {
                zf3 zf3VarM58208a = ye2VarMo55634e.m58208a();
                if (sv0VarM49926t != null) {
                    C19070s.m92459y().mo55639j(zf3VarM58208a, sv0VarM49926t.mo54455y());
                }
                this.f42947A = true;
            }
            if (z10) {
                C19070s.m92459y().mo55633d(ye2VarMo55634e.m58208a());
                sv0VarM49929w.mo54430i("onSdkLoaded", new C20363a());
            }
            return ye2VarMo55634e;
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m46553w() {
        return this.f42960p.mo51936d();
    }

    /* JADX INFO: renamed from: x */
    public final void m46554x(View view) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43425E6)).booleanValue()) {
            gs1 gs1Var = this.f42957m;
            if (gs1Var.m49915k0() != 3) {
                qq0 qq0VarM49931y = gs1Var.m49931y();
                if (qq0VarM49931y == null) {
                    return;
                }
                jf4.m51336s(qq0VarM49931y, new rr1(this, view), this.f42956l);
                return;
            }
        }
        m46513I(view, this.f42957m.m49932z());
    }

    /* JADX INFO: renamed from: y */
    public final void m46555y(View view) {
        ye2 ye2VarM49932z = this.f42957m.m49932z();
        if (!this.f42960p.mo51936d() || ye2VarM49932z == null || view == null) {
            return;
        }
        C19070s.m92459y().mo55638i(ye2VarM49932z.m58208a(), view);
    }

    /* JADX INFO: renamed from: z */
    public final ds1 m46556z() {
        return this.f42952F;
    }
}
