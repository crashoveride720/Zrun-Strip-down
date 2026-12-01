package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19052a;
import p657ud.C19070s;
import p680vd.C19327a0;
import p756yd.BinderC20655x;
import p781zd.C21148d2;
import se.InterfaceC18477p;

/* JADX INFO: loaded from: classes4.dex */
public final class pw0 extends FrameLayout implements sv0 {

    /* JADX INFO: renamed from: a */
    public final sv0 f54670a;

    /* JADX INFO: renamed from: b */
    public final xr0 f54671b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f54672c;

    /* JADX WARN: Multi-variable type inference failed */
    public pw0(sv0 sv0Var, j22 j22Var) {
        super(sv0Var.getContext());
        this.f54672c = new AtomicBoolean();
        this.f54670a = sv0Var;
        this.f54671b = new xr0(sv0Var.mo54445r(), this, this, j22Var);
        addView((View) sv0Var);
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.jv0
    /* JADX INFO: renamed from: A */
    public final z43 mo51491A() {
        return this.f54670a.mo51491A();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: A0 */
    public final void mo54399A0(boolean z10) {
        this.f54670a.mo54399A0(true);
    }

    @Override // p680vd.InterfaceC19326a
    /* JADX INFO: renamed from: B */
    public final void mo45060B() {
        sv0 sv0Var = this.f54670a;
        if (sv0Var != null) {
            sv0Var.mo45060B();
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: B0 */
    public final void mo54400B0(int i10) {
        this.f54670a.mo54400B0(i10);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: C0 */
    public final void mo54401C0(boolean z10) {
        this.f54670a.mo54401C0(z10);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: D */
    public final void mo54402D() {
        this.f54670a.mo54402D();
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: D0 */
    public final void mo50846D0(boolean z10) {
        this.f54670a.mo50846D0(false);
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: E */
    public final void mo47612E() {
        sv0 sv0Var = this.f54670a;
        if (sv0Var != null) {
            sv0Var.mo47612E();
        }
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: E0 */
    public final void mo50847E0(boolean z10, long j10) {
        this.f54670a.mo50847E0(z10, j10);
    }

    @Override // com.google.android.gms.internal.ads.lx0
    /* JADX INFO: renamed from: F */
    public final void mo52523F(boolean z10, int i10, String str, String str2, boolean z11) {
        this.f54670a.mo52523F(z10, i10, str, str2, z11);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: F0 */
    public final void mo54403F0() {
        this.f54671b.m57956f();
        this.f54670a.mo54403F0();
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: G0 */
    public final xr0 mo50848G0() {
        return this.f54671b;
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: H0 */
    public final bx0 mo50849H0() {
        return this.f54670a.mo50849H0();
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.hx0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: I0 */
    public final Activity mo50473I0() {
        return this.f54670a.mo50473I0();
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: J0 */
    public final C19052a mo50850J0() {
        return this.f54670a.mo50850J0();
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: K0 */
    public final void mo50851K0() {
        this.f54670a.mo50851K0();
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: L0 */
    public final o40 mo50852L0() {
        return this.f54670a.mo50852L0();
    }

    @Override // com.google.android.gms.internal.ads.lx0
    /* JADX INFO: renamed from: M */
    public final void mo52524M(zzc zzcVar, boolean z10, boolean z11, String str) {
        this.f54670a.mo52524M(zzcVar, z10, z11, str);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: M0 */
    public final String mo50853M0() {
        return this.f54670a.mo50853M0();
    }

    @Override // com.google.android.gms.internal.ads.lx0
    /* JADX INFO: renamed from: N */
    public final void mo52525N(String str, String str2, int i10) {
        this.f54670a.mo52525N(str, str2, 14);
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: N0 */
    public final p40 mo50854N0() {
        return this.f54670a.mo50854N0();
    }

    @Override // com.google.android.gms.internal.ads.lx0
    /* JADX INFO: renamed from: O */
    public final void mo52526O(boolean z10, int i10, boolean z11) {
        this.f54670a.mo52526O(z10, i10, z11);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: O0 */
    public final String mo50855O0() {
        return this.f54670a.mo50855O0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: P */
    public final BinderC20655x mo54404P() {
        return this.f54670a.mo54404P();
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: P0 */
    public final void mo50856P0(int i10) {
        this.f54670a.mo50856P0(i10);
    }

    @Override // com.google.android.gms.internal.ads.lx0
    /* JADX INFO: renamed from: Q */
    public final void mo52527Q(boolean z10, int i10, String str, boolean z11, boolean z12) {
        this.f54670a.mo52527Q(z10, i10, str, z11, z12);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: R0 */
    public final int mo50857R0() {
        return ((Boolean) C19327a0.m93451c().m58502d(b40.f43780Z4)).booleanValue() ? this.f54670a.getMeasuredHeight() : getMeasuredHeight();
    }

    @Override // p657ud.InterfaceC19064m
    /* JADX INFO: renamed from: S */
    public final void mo54405S() {
        this.f54670a.mo54405S();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: S0 */
    public final boolean mo54406S0(boolean z10, int i10) {
        if (!this.f54672c.compareAndSet(false, true)) {
            return true;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43437F1)).booleanValue()) {
            return false;
        }
        sv0 sv0Var = this.f54670a;
        if (sv0Var.getParent() instanceof ViewGroup) {
            ((ViewGroup) sv0Var.getParent()).removeView((View) sv0Var);
        }
        sv0Var.mo54406S0(z10, i10);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: T */
    public final void mo47621T() {
        sv0 sv0Var = this.f54670a;
        if (sv0Var != null) {
            sv0Var.mo47621T();
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: T0 */
    public final void mo54407T0(boolean z10) {
        this.f54670a.mo54407T0(z10);
    }

    @Override // p657ud.InterfaceC19064m
    /* JADX INFO: renamed from: U */
    public final void mo54408U() {
        this.f54670a.mo54408U();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: U0 */
    public final void mo54409U0(String str, InterfaceC18477p interfaceC18477p) {
        this.f54670a.mo54409U0(str, interfaceC18477p);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
    /* JADX INFO: renamed from: V */
    public final void mo46348V(C9318ow c9318ow) {
        this.f54670a.mo46348V(c9318ow);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: V0 */
    public final void mo54410V0(z43 z43Var, c53 c53Var) {
        this.f54670a.mo54410V0(z43Var, c53Var);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: W0 */
    public final void mo54411W0(int i10) {
        this.f54670a.mo54411W0(i10);
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ void m54412X(boolean z10) {
        final sv0 sv0Var = this.f54670a;
        tm3 tm3Var = C21148d2.f102776l;
        Objects.requireNonNull(sv0Var);
        tm3Var.post(new Runnable() { // from class: com.google.android.gms.internal.ads.kw0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                sv0Var.destroy();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: X0 */
    public final void mo54413X0(we2 we2Var) {
        this.f54670a.mo54413X0(we2Var);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: Y0 */
    public final void mo54414Y0(g70 g70Var) {
        this.f54670a.mo54414Y0(g70Var);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: Z0 */
    public final void mo54415Z0() {
        this.f54670a.mo54415Z0();
    }

    @Override // com.google.android.gms.internal.ads.fe0
    /* JADX INFO: renamed from: a */
    public final void mo49203a(String str, String str2) {
        this.f54670a.mo49203a("window.inspectorInfo", str2);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: a0 */
    public final x53 mo54416a0() {
        return this.f54670a.mo54416a0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: a1 */
    public final void mo54417a1(ye2 ye2Var) {
        this.f54670a.mo54417a1(ye2Var);
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.nx0
    /* JADX INFO: renamed from: b */
    public final gy0 mo53638b() {
        return this.f54670a.mo53638b();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: b0 */
    public final tx0 mo54418b0() {
        return ((yw0) this.f54670a).m58414w1();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: b1 */
    public final void mo54419b1(boolean z10) {
        this.f54670a.mo54419b1(z10);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: c */
    public final we2 mo54420c() {
        return this.f54670a.mo54420c();
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: c0 */
    public final void mo50858c0(int i10) {
        this.f54671b.m57957g(i10);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: c1 */
    public final void mo54421c1(boolean z10, int i10) {
        this.f54670a.mo54421c1(z10, i10);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    public final boolean canGoBack() {
        return this.f54670a.canGoBack();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: d */
    public final void mo54422d() {
        this.f54670a.mo54422d();
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: d0 */
    public final void mo50859d0(String str, xt0 xt0Var) {
        this.f54670a.mo50859d0(str, xt0Var);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: d1 */
    public final BinderC20655x mo54423d1() {
        return this.f54670a.mo54423d1();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    public final void destroy() {
        final we2 we2VarMo54420c;
        final ye2 ye2VarMo54447s0 = mo54447s0();
        if (ye2VarMo54447s0 != null) {
            tm3 tm3Var = C21148d2.f102776l;
            tm3Var.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ow0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    C19070s.m92459y().mo55632c(ye2VarMo54447s0.m58208a());
                }
            });
            final sv0 sv0Var = this.f54670a;
            Objects.requireNonNull(sv0Var);
            tm3Var.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.lw0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    sv0Var.destroy();
                }
            }, ((Integer) C19327a0.m93451c().m58502d(b40.f44230y6)).intValue());
            return;
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43355A6)).booleanValue() || (we2VarMo54420c = mo54420c()) == null) {
            this.f54670a.destroy();
        } else {
            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.mw0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    final pw0 pw0Var = this.f52892a;
                    we2VarMo54420c.m57372e(new mg3() { // from class: com.google.android.gms.internal.ads.nw0
                        @Override // com.google.android.gms.internal.ads.mg3
                        /* JADX INFO: renamed from: X */
                        public final /* synthetic */ void mo52786X(boolean z10) {
                            pw0Var.m54412X(true);
                        }
                    });
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.fe0
    /* JADX INFO: renamed from: e */
    public final void mo49204e(String str, JSONObject jSONObject) {
        ((yw0) this.f54670a).mo49203a(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: e0 */
    public final void mo54424e0() {
        this.f54670a.mo54424e0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: e1 */
    public final void mo54425e1(String str, eb0 eb0Var) {
        this.f54670a.mo54425e1(str, eb0Var);
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.px0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: f */
    public final VersionInfoParcel mo50860f() {
        return this.f54670a.mo50860f();
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.cx0
    /* JADX INFO: renamed from: f0 */
    public final c53 mo47972f0() {
        return this.f54670a.mo47972f0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: f1 */
    public final void mo54426f1(BinderC20655x binderC20655x) {
        this.f54670a.mo54426f1(binderC20655x);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: g */
    public final int mo50861g() {
        return this.f54670a.mo50861g();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: g0 */
    public final boolean mo54427g0() {
        return this.f54670a.mo54427g0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: g1 */
    public final void mo54428g1(d70 d70Var) {
        this.f54670a.mo54428g1(d70Var);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    public final void goBack() {
        this.f54670a.goBack();
    }

    @Override // com.google.android.gms.internal.ads.fe0, com.google.android.gms.internal.ads.td0
    /* JADX INFO: renamed from: h */
    public final void mo48688h(String str) {
        ((yw0) this.f54670a).m58411t1(str);
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: h0 */
    public final void mo50862h0(bx0 bx0Var) {
        this.f54670a.mo50862h0(bx0Var);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: h1 */
    public final void mo54429h1(String str, eb0 eb0Var) {
        this.f54670a.mo54429h1(str, eb0Var);
    }

    @Override // com.google.android.gms.internal.ads.sd0
    /* JADX INFO: renamed from: i */
    public final void mo54430i(String str, Map map) {
        this.f54670a.mo54430i(str, map);
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.ox0
    /* JADX INFO: renamed from: i0 */
    public final C9017gs mo54039i0() {
        return this.f54670a.mo54039i0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: i1 */
    public final void mo54431i1(String str, String str2, String str3) {
        this.f54670a.mo54431i1(str, str2, null);
    }

    @Override // com.google.android.gms.internal.ads.sd0
    /* JADX INFO: renamed from: j */
    public final void mo54432j(String str, JSONObject jSONObject) {
        this.f54670a.mo54432j(str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: j0 */
    public final boolean mo54433j0() {
        return this.f54670a.mo54433j0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: j1 */
    public final void mo54434j1() {
        setBackgroundColor(0);
        this.f54670a.setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: k0 */
    public final void mo50863k0(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: k1 */
    public final boolean mo54435k1() {
        return this.f54672c.get();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: l0 */
    public final void mo54436l0(InterfaceC8985fy interfaceC8985fy) {
        this.f54670a.mo54436l0(interfaceC8985fy);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    public final void loadData(String str, String str2, String str3) {
        this.f54670a.loadData(str, "text/html", str3);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.f54670a.loadDataWithBaseURL(str, str2, "text/html", "UTF-8", null);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    public final void loadUrl(String str) {
        this.f54670a.loadUrl(str);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: m0 */
    public final boolean mo54437m0() {
        return this.f54670a.mo54437m0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: n0 */
    public final InterfaceC8985fy mo54438n0() {
        return this.f54670a.mo54438n0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: o0 */
    public final boolean mo54439o0() {
        return this.f54670a.mo54439o0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: o1 */
    public final boolean mo54440o1() {
        return this.f54670a.mo54440o1();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    public final void onPause() {
        this.f54671b.m57955e();
        this.f54670a.onPause();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    public final void onResume() {
        this.f54670a.onResume();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: p0 */
    public final InterfaceFutureC16850n mo54441p0() {
        return this.f54670a.mo54441p0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: p1 */
    public final g70 mo54442p1() {
        return this.f54670a.mo54442p1();
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: q */
    public final void mo50864q() {
        this.f54670a.mo50864q();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: q0 */
    public final void mo54443q0() {
        this.f54670a.mo54443q0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: q1 */
    public final WebViewClient mo54444q1() {
        return this.f54670a.mo54444q1();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: r */
    public final Context mo54445r() {
        return this.f54670a.mo54445r();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: r0 */
    public final void mo54446r0() {
        ye2 ye2VarMo54447s0;
        we2 we2VarMo54420c;
        TextView textView = new TextView(getContext());
        C19070s.m92441g();
        textView.setText(C21148d2.m98814b());
        textView.setTextSize(15.0f);
        textView.setTextColor(-1);
        textView.setPadding(5, 0, 5, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-12303292);
        gradientDrawable.setCornerRadius(8.0f);
        textView.setBackground(gradientDrawable);
        addView(textView, new FrameLayout.LayoutParams(-2, -2, 49));
        bringChildToFront(textView);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43355A6)).booleanValue() && (we2VarMo54420c = mo54420c()) != null) {
            we2VarMo54420c.m57373f(textView);
        } else if (((Boolean) C19327a0.m93451c().m58502d(b40.f44248z6)).booleanValue() && (ye2VarMo54447s0 = mo54447s0()) != null && ye2VarMo54447s0.m58209b()) {
            C19070s.m92459y().mo55638i(ye2VarMo54447s0.m58208a(), textView);
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: s0 */
    public final ye2 mo54447s0() {
        return this.f54670a.mo54447s0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: s1 */
    public final void mo54448s1(boolean z10) {
        this.f54670a.mo54448s1(z10);
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.sv0
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f54670a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.sv0
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f54670a.setOnTouchListener(onTouchListener);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    public final void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f54670a.setWebChromeClient(webChromeClient);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    public final void setWebViewClient(WebViewClient webViewClient) {
        this.f54670a.setWebViewClient(webViewClient);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: t */
    public final int mo50865t() {
        return ((Boolean) C19327a0.m93451c().m58502d(b40.f43780Z4)).booleanValue() ? this.f54670a.getMeasuredWidth() : getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: t0 */
    public final void mo54449t0(Context context) {
        this.f54670a.mo54449t0(context);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: u0 */
    public final String mo54450u0() {
        return this.f54670a.mo54450u0();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: v */
    public final List mo54451v() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt != this.f54670a) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: v0 */
    public final void mo50866v0(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: w0 */
    public final void mo54452w0(boolean z10) {
        this.f54670a.mo54452w0(z10);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: x */
    public final WebView mo54453x() {
        return (WebView) this.f54670a;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: x0 */
    public final void mo54454x0(BinderC20655x binderC20655x) {
        this.f54670a.mo54454x0(binderC20655x);
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.qx0
    /* JADX INFO: renamed from: y */
    public final View mo54455y() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: y0 */
    public final void mo54456y0(gy0 gy0Var) {
        this.f54670a.mo54456y0(gy0Var);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: z0 */
    public final xt0 mo50867z0(String str) {
        return this.f54670a.mo50867z0(str);
    }
}
