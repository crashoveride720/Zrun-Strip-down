package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.List;
import p518og.InterfaceFutureC16850n;
import p657ud.C19052a;
import p657ud.InterfaceC19064m;
import p680vd.InterfaceC19326a;
import p756yd.BinderC20655x;
import se.InterfaceC18477p;

/* JADX INFO: loaded from: classes4.dex */
public interface sv0 extends InterfaceC19326a, gn1, jv0, sd0, cx0, hx0, fe0, InterfaceC9356pw, lx0, InterfaceC19064m, ox0, px0, is0, qx0 {
    /* JADX INFO: renamed from: A */
    z43 mo51491A();

    /* JADX INFO: renamed from: A0 */
    void mo54399A0(boolean z10);

    /* JADX INFO: renamed from: B0 */
    void mo54400B0(int i10);

    /* JADX INFO: renamed from: C0 */
    void mo54401C0(boolean z10);

    /* JADX INFO: renamed from: D */
    void mo54402D();

    /* JADX INFO: renamed from: F0 */
    void mo54403F0();

    /* JADX INFO: renamed from: H0 */
    bx0 mo50849H0();

    /* JADX INFO: renamed from: I0 */
    Activity mo50473I0();

    /* JADX INFO: renamed from: J0 */
    C19052a mo50850J0();

    /* JADX INFO: renamed from: N0 */
    p40 mo50854N0();

    /* JADX INFO: renamed from: P */
    BinderC20655x mo54404P();

    /* JADX INFO: renamed from: S0 */
    boolean mo54406S0(boolean z10, int i10);

    /* JADX INFO: renamed from: T0 */
    void mo54407T0(boolean z10);

    /* JADX INFO: renamed from: U0 */
    void mo54409U0(String str, InterfaceC18477p interfaceC18477p);

    /* JADX INFO: renamed from: V0 */
    void mo54410V0(z43 z43Var, c53 c53Var);

    /* JADX INFO: renamed from: W0 */
    void mo54411W0(int i10);

    /* JADX INFO: renamed from: X0 */
    void mo54413X0(we2 we2Var);

    /* JADX INFO: renamed from: Y0 */
    void mo54414Y0(g70 g70Var);

    /* JADX INFO: renamed from: Z0 */
    void mo54415Z0();

    /* JADX INFO: renamed from: a0 */
    x53 mo54416a0();

    /* JADX INFO: renamed from: a1 */
    void mo54417a1(ye2 ye2Var);

    /* JADX INFO: renamed from: b */
    gy0 mo53638b();

    /* JADX INFO: renamed from: b0 */
    tx0 mo54418b0();

    /* JADX INFO: renamed from: b1 */
    void mo54419b1(boolean z10);

    /* JADX INFO: renamed from: c */
    we2 mo54420c();

    /* JADX INFO: renamed from: c1 */
    void mo54421c1(boolean z10, int i10);

    boolean canGoBack();

    /* JADX INFO: renamed from: d */
    void mo54422d();

    /* JADX INFO: renamed from: d0 */
    void mo50859d0(String str, xt0 xt0Var);

    /* JADX INFO: renamed from: d1 */
    BinderC20655x mo54423d1();

    void destroy();

    /* JADX INFO: renamed from: e0 */
    void mo54424e0();

    /* JADX INFO: renamed from: e1 */
    void mo54425e1(String str, eb0 eb0Var);

    /* JADX INFO: renamed from: f */
    VersionInfoParcel mo50860f();

    /* JADX INFO: renamed from: f0 */
    c53 mo47972f0();

    /* JADX INFO: renamed from: f1 */
    void mo54426f1(BinderC20655x binderC20655x);

    /* JADX INFO: renamed from: g0 */
    boolean mo54427g0();

    /* JADX INFO: renamed from: g1 */
    void mo54428g1(d70 d70Var);

    @Override // com.google.android.gms.internal.ads.hx0, com.google.android.gms.internal.ads.is0
    Context getContext();

    int getHeight();

    ViewGroup.LayoutParams getLayoutParams();

    void getLocationOnScreen(int[] iArr);

    int getMeasuredHeight();

    int getMeasuredWidth();

    ViewParent getParent();

    int getWidth();

    void goBack();

    /* JADX INFO: renamed from: h0 */
    void mo50862h0(bx0 bx0Var);

    /* JADX INFO: renamed from: h1 */
    void mo54429h1(String str, eb0 eb0Var);

    /* JADX INFO: renamed from: i0 */
    C9017gs mo54039i0();

    /* JADX INFO: renamed from: i1 */
    void mo54431i1(String str, String str2, String str3);

    boolean isAttachedToWindow();

    /* JADX INFO: renamed from: j0 */
    boolean mo54433j0();

    /* JADX INFO: renamed from: j1 */
    void mo54434j1();

    /* JADX INFO: renamed from: k1 */
    boolean mo54435k1();

    /* JADX INFO: renamed from: l0 */
    void mo54436l0(InterfaceC8985fy interfaceC8985fy);

    void loadData(String str, String str2, String str3);

    void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5);

    void loadUrl(String str);

    /* JADX INFO: renamed from: m0 */
    boolean mo54437m0();

    void measure(int i10, int i11);

    /* JADX INFO: renamed from: n0 */
    InterfaceC8985fy mo54438n0();

    /* JADX INFO: renamed from: o0 */
    boolean mo54439o0();

    /* JADX INFO: renamed from: o1 */
    boolean mo54440o1();

    void onPause();

    void onResume();

    /* JADX INFO: renamed from: p0 */
    InterfaceFutureC16850n mo54441p0();

    /* JADX INFO: renamed from: p1 */
    g70 mo54442p1();

    /* JADX INFO: renamed from: q0 */
    void mo54443q0();

    /* JADX INFO: renamed from: q1 */
    WebViewClient mo54444q1();

    /* JADX INFO: renamed from: r */
    Context mo54445r();

    /* JADX INFO: renamed from: r0 */
    void mo54446r0();

    /* JADX INFO: renamed from: s0 */
    ye2 mo54447s0();

    /* JADX INFO: renamed from: s1 */
    void mo54448s1(boolean z10);

    @Override // com.google.android.gms.internal.ads.is0
    void setBackgroundColor(int i10);

    void setOnClickListener(View.OnClickListener onClickListener);

    void setOnTouchListener(View.OnTouchListener onTouchListener);

    void setWebChromeClient(WebChromeClient webChromeClient);

    void setWebViewClient(WebViewClient webViewClient);

    /* JADX INFO: renamed from: t0 */
    void mo54449t0(Context context);

    /* JADX INFO: renamed from: u0 */
    String mo54450u0();

    /* JADX INFO: renamed from: v */
    List mo54451v();

    /* JADX INFO: renamed from: w0 */
    void mo54452w0(boolean z10);

    /* JADX INFO: renamed from: x */
    WebView mo54453x();

    /* JADX INFO: renamed from: x0 */
    void mo54454x0(BinderC20655x binderC20655x);

    /* JADX INFO: renamed from: y */
    View mo54455y();

    /* JADX INFO: renamed from: y0 */
    void mo54456y0(gy0 gy0Var);
}
