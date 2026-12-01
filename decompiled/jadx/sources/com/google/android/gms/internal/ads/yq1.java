package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19053b;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p680vd.InterfaceC19336b2;
import p680vd.InterfaceC19355e2;
import p781zd.C21183m1;
import p781zd.C21204t0;
import se.C18476o;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class yq1 implements os1 {

    /* JADX INFO: renamed from: C */
    public InterfaceC19336b2 f60429C;

    /* JADX INFO: renamed from: D */
    public final ih1 f60430D;

    /* JADX INFO: renamed from: E */
    public final it1 f60431E;

    /* JADX INFO: renamed from: F */
    public final C19053b f60432F;

    /* JADX INFO: renamed from: G */
    public final kd1 f60433G;

    /* JADX INFO: renamed from: a */
    public final Context f60434a;

    /* JADX INFO: renamed from: b */
    public final qs1 f60435b;

    /* JADX INFO: renamed from: c */
    public final JSONObject f60436c;

    /* JADX INFO: renamed from: d */
    public final px1 f60437d;

    /* JADX INFO: renamed from: e */
    public final gs1 f60438e;

    /* JADX INFO: renamed from: f */
    public final C9017gs f60439f;

    /* JADX INFO: renamed from: g */
    public final jf1 f60440g;

    /* JADX INFO: renamed from: h */
    public final pe1 f60441h;

    /* JADX INFO: renamed from: i */
    public final en1 f60442i;

    /* JADX INFO: renamed from: j */
    public final z43 f60443j;

    /* JADX INFO: renamed from: k */
    public final VersionInfoParcel f60444k;

    /* JADX INFO: renamed from: l */
    public final t53 f60445l;

    /* JADX INFO: renamed from: m */
    public final p51 f60446m;

    /* JADX INFO: renamed from: n */
    public final mt1 f60447n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC18466e f60448o;

    /* JADX INFO: renamed from: p */
    public final an1 f60449p;

    /* JADX INFO: renamed from: q */
    public final nd3 f60450q;

    /* JADX INFO: renamed from: r */
    public final gz1 f60451r;

    /* JADX INFO: renamed from: s */
    public final hb3 f60452s;

    /* JADX INFO: renamed from: t */
    public final ce2 f60453t;

    /* JADX INFO: renamed from: v */
    public boolean f60455v;

    /* JADX INFO: renamed from: u */
    public boolean f60454u = false;

    /* JADX INFO: renamed from: w */
    public boolean f60456w = false;

    /* JADX INFO: renamed from: x */
    public boolean f60457x = false;

    /* JADX INFO: renamed from: y */
    public Point f60458y = new Point();

    /* JADX INFO: renamed from: z */
    public Point f60459z = new Point();

    /* JADX INFO: renamed from: A */
    public long f60427A = 0;

    /* JADX INFO: renamed from: B */
    public long f60428B = 0;

    public yq1(Context context, qs1 qs1Var, JSONObject jSONObject, px1 px1Var, gs1 gs1Var, C9017gs c9017gs, jf1 jf1Var, pe1 pe1Var, en1 en1Var, z43 z43Var, VersionInfoParcel versionInfoParcel, t53 t53Var, p51 p51Var, mt1 mt1Var, InterfaceC18466e interfaceC18466e, an1 an1Var, nd3 nd3Var, hb3 hb3Var, ce2 ce2Var, gz1 gz1Var, it1 it1Var, ih1 ih1Var, C19053b c19053b, ho0 ho0Var, kd1 kd1Var) {
        this.f60434a = context;
        this.f60435b = qs1Var;
        this.f60436c = jSONObject;
        this.f60437d = px1Var;
        this.f60438e = gs1Var;
        this.f60439f = c9017gs;
        this.f60440g = jf1Var;
        this.f60441h = pe1Var;
        this.f60442i = en1Var;
        this.f60443j = z43Var;
        this.f60444k = versionInfoParcel;
        this.f60445l = t53Var;
        this.f60446m = p51Var;
        this.f60447n = mt1Var;
        this.f60448o = interfaceC18466e;
        this.f60449p = an1Var;
        this.f60450q = nd3Var;
        this.f60452s = hb3Var;
        this.f60453t = ce2Var;
        this.f60451r = gz1Var;
        this.f60431E = it1Var;
        this.f60430D = ih1Var;
        this.f60432F = c19053b;
        this.f60433G = kd1Var;
    }

    /* JADX INFO: renamed from: B */
    private final void m58334B() {
        C19053b c19053b;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43553Lf)).booleanValue() || (c19053b = this.f60432F) == null) {
            return;
        }
        c19053b.m92396a();
    }

    /* JADX INFO: renamed from: A */
    public final boolean m58335A() {
        return this.f60436c.optBoolean("allow_custom_click_gesture", false);
    }

    /* JADX INFO: renamed from: C */
    public final boolean m58336C(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, boolean z10, View view) {
        JSONException jSONException;
        kd1 kd1Var;
        try {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("ad", this.f60436c);
            jSONObject6.put("asset_view_signal", jSONObject2);
            jSONObject6.put("ad_view_signal", jSONObject);
            jSONObject6.put("scroll_view_signal", jSONObject3);
            jSONObject6.put("lock_screen_signal", jSONObject4);
            jSONObject6.put("provided_signals", jSONObject5);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43474H4)).booleanValue()) {
                try {
                    jSONObject6.put("view_signals", str);
                } catch (JSONException e10) {
                    jSONException = e10;
                    int i10 = C21183m1.f102850b;
                    C0195o.m905d("Unable to create impression JSON.", jSONException);
                    return false;
                }
            }
            jSONObject6.put("policy_validator_enabled", z10);
            jSONObject6.put("screen", C21204t0.m98982j(this.f60434a));
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43587Nf)).booleanValue() && (kd1Var = this.f60433G) != null && kd1Var.m51777a() > 0) {
                jSONObject6.put("placement_id", kd1Var.m51777a());
            }
            boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43911ga)).booleanValue();
            px1 px1Var = this.f60437d;
            if (zBooleanValue) {
                px1Var.m54462d("/clickRecorded", new vq1(this, null));
            } else {
                px1Var.m54462d("/logScionEvent", new uq1(this, null));
            }
            px1 px1Var2 = this.f60437d;
            px1Var2.m54462d("/nativeImpression", new wq1(this, view, null));
            try {
                px1Var2.m54462d("/nativeImpressionFlowControl", new xq1(this, this.f60450q, this.f60443j.f60788x0, this.f60452s, null));
                nq0.m53596a(px1Var2.m54461c("google.afma.nativeAds.handleImpression", jSONObject6), "Error during performing handleImpression", kq0.f51524h);
                if (this.f60454u) {
                    return true;
                }
                this.f60454u = C19070s.m92453s().m99018g(this.f60434a, this.f60444k.afmaVersion, this.f60443j.f60707C.toString(), this.f60445l.f56830g);
                return true;
            } catch (JSONException e11) {
                e = e11;
                jSONException = e;
                int i11 = C21183m1.f102850b;
                C0195o.m905d("Unable to create impression JSON.", jSONException);
                return false;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* JADX INFO: renamed from: D */
    public final String m58337D(View view) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43474H4)).booleanValue()) {
            return null;
        }
        try {
            return this.f60439f.m49852b().mo47249i(this.f60434a, view, null);
        } catch (Exception unused) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Exception getting data.");
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m58338E(View view, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, JSONObject jSONObject6, boolean z10, boolean z11) {
        String strMo47244d;
        try {
            m58334B();
            JSONObject jSONObject7 = new JSONObject();
            JSONObject jSONObject8 = this.f60436c;
            jSONObject7.put("ad", jSONObject8);
            jSONObject7.put("asset_view_signal", jSONObject2);
            jSONObject7.put("ad_view_signal", jSONObject);
            jSONObject7.put("click_signal", jSONObject5);
            jSONObject7.put("scroll_view_signal", jSONObject3);
            jSONObject7.put("lock_screen_signal", jSONObject4);
            qs1 qs1Var = this.f60435b;
            gs1 gs1Var = this.f60438e;
            jSONObject7.put("has_custom_click_handler", qs1Var.m54831g(gs1Var.m49925s()) != null);
            jSONObject7.put("provided_signals", jSONObject6);
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("asset_id", str);
            jSONObject9.put("template", gs1Var.m49915k0());
            jSONObject9.put("view_aware_api_used", z10);
            zzbmv zzbmvVar = this.f60445l.f56833j;
            jSONObject9.put("custom_mute_requested", zzbmvVar != null && zzbmvVar.zzg);
            jSONObject9.put("custom_mute_enabled", (gs1Var.m49902e().isEmpty() || gs1Var.m49904f() == null) ? false : true);
            if (this.f60447n.m53132b() != null && jSONObject8.optBoolean("custom_one_point_five_click_enabled", false)) {
                jSONObject9.put("custom_one_point_five_click_eligible", true);
            }
            jSONObject9.put("timestamp", this.f60448o.mo89628b());
            if (this.f60457x && m58335A()) {
                jSONObject9.put("custom_click_gesture_eligible", true);
            }
            if (z11) {
                jSONObject9.put("is_custom_click_gesture", true);
            }
            jSONObject9.put("has_custom_click_handler", qs1Var.m54831g(gs1Var.m49925s()) != null);
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject8.optJSONObject("tracking_urls_and_actions");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                strMo47244d = this.f60439f.m49852b().mo47244d(this.f60434a, jSONObjectOptJSONObject.optString("click_string"), view);
            } catch (Exception e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m905d("Exception obtaining click signals", e10);
                strMo47244d = null;
            }
            jSONObject9.put("click_signals", strMo47244d);
            jSONObject9.put("open_chrome_custom_tab", true);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43982ka)).booleanValue() && C18476o.m89661f()) {
                jSONObject9.put("try_fallback_for_deep_link", true);
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44000la)).booleanValue() && C18476o.m89661f()) {
                jSONObject9.put("in_app_link_handling_for_android_11_enabled", true);
            }
            jSONObject7.put("click", jSONObject9);
            JSONObject jSONObject10 = new JSONObject();
            long jMo89628b = this.f60448o.mo89628b();
            jSONObject10.put("time_from_last_touch_down", jMo89628b - this.f60427A);
            jSONObject10.put("time_from_last_touch", jMo89628b - this.f60428B);
            jSONObject7.put("touch_signal", jSONObject10);
            if (this.f60443j.m58515b()) {
                JSONObject jSONObject11 = (JSONObject) this.f60436c.get("tracking_urls_and_actions");
                String string = jSONObject11 != null ? jSONObject11.getString("gws_query_id") : null;
                if (string != null) {
                    this.f60453t.m47750b6(string, this.f60438e);
                }
            }
            nq0.m53596a(this.f60437d.m54461c("google.afma.nativeAds.handleClick", jSONObject7), "Error during performing handleClick", kq0.f51524h);
        } catch (JSONException e11) {
            int i11 = C21183m1.f102850b;
            C0195o.m905d("Unable to create click JSON.", e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: H0 */
    public final boolean mo51959H0() {
        return m58335A();
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: N0 */
    public final void mo51960N0() {
        if (this.f60436c.optBoolean("custom_one_point_five_click_enabled", false)) {
            this.f60447n.m53133c();
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: O0 */
    public final void mo51961O0() {
        m58336C(null, null, null, null, null, null, false, null);
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: Q0 */
    public final void mo51962Q0() {
        try {
            InterfaceC19336b2 interfaceC19336b2 = this.f60429C;
            if (interfaceC19336b2 != null) {
                interfaceC19336b2.mo93466i();
            }
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: R */
    public final void mo51963R(Bundle bundle) {
        if (bundle == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Click data is null. No click is reported.");
        } else if (m58344x("click_reporting")) {
            Bundle bundle2 = bundle.getBundle("click_signal");
            m58338E(null, null, null, null, null, bundle2 != null ? bundle2.getString("asset_id") : null, null, C19466x.m93622a().m873w(bundle, null), false, false);
        } else {
            int i11 = C21183m1.f102850b;
            C0195o.m904c("The ad slot cannot handle external click events. You must be part of the allow list to be able to report your click events.");
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: S */
    public final void mo51964S(String str) {
        m58338E(null, null, null, null, null, str, null, null, false, false);
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: a */
    public final void mo51965a(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        this.f60458y = new Point();
        this.f60459z = new Point();
        if (!this.f60455v) {
            this.f60449p.m46347R0(view);
            this.f60455v = true;
        }
        view.setOnTouchListener(onTouchListener);
        view.setClickable(true);
        view.setOnClickListener(onClickListener);
        this.f60446m.m54115k(this);
        boolean zM98973a = C21204t0.m98973a(this.f60444k.clientJarVersion);
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                View view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (view2 != null) {
                    if (zM98973a) {
                        view2.setOnTouchListener(onTouchListener);
                    }
                    view2.setClickable(true);
                    view2.setOnClickListener(onClickListener);
                }
            }
        }
        if (map2 != null) {
            Iterator it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                View view3 = (View) ((WeakReference) ((Map.Entry) it2.next()).getValue()).get();
                if (view3 != null) {
                    if (zM98973a) {
                        view3.setOnTouchListener(onTouchListener);
                    }
                    view3.setClickable(false);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: b */
    public final void mo51966b(View view, Map map) {
        this.f60458y = new Point();
        this.f60459z = new Point();
        if (view != null) {
            this.f60449p.m46349t1(view);
        }
        this.f60455v = false;
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: c */
    public final void mo51967c(View view) {
        if (!this.f60436c.optBoolean("custom_one_point_five_click_enabled", false)) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("setClickConfirmingView: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
            return;
        }
        mt1 mt1Var = this.f60447n;
        if (view == null) {
            return;
        }
        view.setOnClickListener(mt1Var);
        view.setClickable(true);
        mt1Var.f52847g = new WeakReference(view);
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: d */
    public final JSONObject mo51968d(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        JSONObject jSONObjectMo51974j = mo51974j(view, map, map2, scaleType);
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f60457x && m58335A()) {
                jSONObject.put("custom_click_gesture_eligible", true);
            }
            if (jSONObjectMo51974j != null) {
                jSONObject.put("nas", jSONObjectMo51974j);
            }
            return jSONObject;
        } catch (JSONException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Unable to create native click meta data JSON.", e10);
            return jSONObject;
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: e */
    public final void mo51969e() {
        this.f60457x = true;
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: f */
    public final void mo51970f(View view, View view2, Map map, Map map2, boolean z10, ImageView.ScaleType scaleType, int i10) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.f60436c;
        boolean z11 = false;
        if (jSONObject2.optBoolean("allow_sdk_custom_click_gesture", false)) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44165ud)).booleanValue()) {
                z11 = true;
            }
        }
        if (!z11) {
            if (!this.f60457x) {
                int i11 = C21183m1.f102850b;
                C0195o.m902a("Custom click reporting failed. enableCustomClickGesture is not set.");
                return;
            } else if (!m58335A()) {
                int i12 = C21183m1.f102850b;
                C0195o.m902a("Custom click reporting failed. Ad unit id not in the allow list.");
                return;
            }
        }
        Context context = this.f60434a;
        JSONObject jSONObjectM98977e = C21204t0.m98977e(context, map, map2, view2, scaleType);
        JSONObject jSONObjectM98974b = C21204t0.m98974b(context, view2);
        boolean z12 = z11;
        JSONObject jSONObjectM98975c = C21204t0.m98975c(view2);
        JSONObject jSONObjectM98976d = C21204t0.m98976d(context, view2);
        String strM58345y = m58345y(view, map);
        JSONObject jSONObjectM98978f = C21204t0.m98978f(strM58345y, context, this.f60459z, this.f60458y);
        if (z12) {
            try {
                Point point = this.f60459z;
                Point point2 = this.f60458y;
                try {
                    jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        JSONObject jSONObject4 = new JSONObject();
                        if (point != null) {
                            jSONObject3.put("x", point.x);
                            jSONObject3.put("y", point.y);
                        }
                        if (point2 != null) {
                            jSONObject4.put("x", point2.x);
                            jSONObject4.put("y", point2.y);
                        }
                        jSONObject.put("start_point", jSONObject3);
                        jSONObject.put("end_point", jSONObject4);
                        jSONObject.put("duration_ms", i10);
                    } catch (Exception e10) {
                        e = e10;
                        int i13 = C21183m1.f102850b;
                        C0195o.m905d("Error occurred while grabbing custom click gesture signals.", e);
                    }
                } catch (Exception e11) {
                    e = e11;
                    jSONObject = null;
                }
                jSONObject2.put("custom_click_gesture_signal", jSONObject);
            } catch (JSONException e12) {
                int i14 = C21183m1.f102850b;
                C0195o.m905d("Error occurred while adding CustomClickGestureSignals to adJson.", e12);
                C19070s.m92446l().m57511l(e12, "FirstPartyNativeAdCore.performCustomClickGesture");
            }
        }
        m58338E(view2, jSONObjectM98974b, jSONObjectM98977e, jSONObjectM98975c, jSONObjectM98976d, strM58345y, jSONObjectM98978f, null, z10, true);
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: g */
    public final boolean mo51971g(Bundle bundle) {
        if (m58344x("impression_reporting")) {
            return m58336C(null, null, null, null, ((Boolean) C19327a0.m93451c().m58502d(b40.f44039nd)).booleanValue() ? m58337D(null) : null, C19466x.m93622a().m873w(bundle, null), false, null);
        }
        int i10 = C21183m1.f102850b;
        C0195o.m904c("The ad slot cannot handle external impression events. You must be in the allow list to be able to report your impression events.");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: h */
    public final void mo51972h(View view, MotionEvent motionEvent, View view2) {
        this.f60458y = C21204t0.m98980h(motionEvent, view2);
        long jMo89628b = this.f60448o.mo89628b();
        this.f60428B = jMo89628b;
        if (motionEvent.getAction() == 0) {
            this.f60451r.m50112a(motionEvent);
            this.f60427A = jMo89628b;
            this.f60459z = this.f60458y;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        Point point = this.f60458y;
        motionEventObtain.setLocation(point.x, point.y);
        this.f60439f.m49853c(motionEventObtain);
        motionEventObtain.recycle();
        m58334B();
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: i */
    public final void mo51973i(InterfaceC19355e2 interfaceC19355e2) {
        try {
            if (this.f60456w) {
                return;
            }
            if (interfaceC19355e2 == null) {
                gs1 gs1Var = this.f60438e;
                if (gs1Var.m49904f() != null) {
                    this.f60456w = true;
                    this.f60450q.m53395b(gs1Var.m49904f().mo93477G0(), this.f60443j.f60788x0, this.f60452s, null);
                    mo51962Q0();
                    return;
                }
            }
            this.f60456w = true;
            this.f60450q.m53395b(interfaceC19355e2.mo93477G0(), this.f60443j.f60788x0, this.f60452s, null);
            mo51962Q0();
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: j */
    public final JSONObject mo51974j(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.f60434a;
        JSONObject jSONObjectM98977e = C21204t0.m98977e(context, map, map2, view, scaleType);
        JSONObject jSONObjectM98974b = C21204t0.m98974b(context, view);
        JSONObject jSONObjectM98975c = C21204t0.m98975c(view);
        JSONObject jSONObjectM98976d = C21204t0.m98976d(context, view);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("asset_view_signal", jSONObjectM98977e);
            jSONObject.put("ad_view_signal", jSONObjectM98974b);
            jSONObject.put("scroll_view_signal", jSONObjectM98975c);
            jSONObject.put("lock_screen_signal", jSONObjectM98976d);
            return jSONObject;
        } catch (JSONException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Unable to create native ad view signals JSON.", e10);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: k */
    public final void mo51975k(View view, View view2, Map map, Map map2, boolean z10, ImageView.ScaleType scaleType) {
        Context context = this.f60434a;
        JSONObject jSONObjectM98977e = C21204t0.m98977e(context, map, map2, view2, scaleType);
        JSONObject jSONObjectM98974b = C21204t0.m98974b(context, view2);
        JSONObject jSONObjectM98975c = C21204t0.m98975c(view2);
        JSONObject jSONObjectM98976d = C21204t0.m98976d(context, view2);
        String strM58345y = m58345y(view, map);
        m58338E(true == ((Boolean) C19327a0.m93451c().m58502d(b40.f43593O4)).booleanValue() ? view2 : view, jSONObjectM98974b, jSONObjectM98977e, jSONObjectM98975c, jSONObjectM98976d, strM58345y, C21204t0.m98978f(strM58345y, context, this.f60459z, this.f60458y), null, z10, false);
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: l */
    public final void mo51976l(InterfaceC19336b2 interfaceC19336b2) {
        this.f60429C = interfaceC19336b2;
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: m */
    public final int mo51977m() {
        zzbmv zzbmvVar = this.f60445l.f56833j;
        if (zzbmvVar == null) {
            return 0;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44165ud)).booleanValue()) {
            return zzbmvVar.zzi;
        }
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m58339n(View view) {
        this.f60431E.m50897a(view, this.f60443j);
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: o */
    public final void mo51978o(g90 g90Var) {
        if (this.f60436c.optBoolean("custom_one_point_five_click_enabled", false)) {
            this.f60447n.m53131a(g90Var);
        } else {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("setUnconfirmedClickListener: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: p */
    public final void mo51979p(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.f60434a;
        JSONObject jSONObjectM98977e = C21204t0.m98977e(context, map, map2, view, scaleType);
        JSONObject jSONObjectM98974b = C21204t0.m98974b(context, view);
        JSONObject jSONObjectM98975c = C21204t0.m98975c(view);
        JSONObject jSONObjectM98976d = C21204t0.m98976d(context, view);
        boolean zM98981i = C21204t0.m98981i(context, this.f60443j);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.f60436c);
            jSONObject.put("asset_view_signal", jSONObjectM98977e);
            jSONObject.put("ad_view_signal", jSONObjectM98974b);
            jSONObject.put("scroll_view_signal", jSONObjectM98975c);
            jSONObject.put("lock_screen_signal", jSONObjectM98976d);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43474H4)).booleanValue()) {
                jSONObject.put("view_signals", m58337D(view));
            }
            jSONObject.put("policy_validator_enabled", zM98981i);
            jSONObject.put("screen", C21204t0.m98982j(context));
            nq0.m53596a(this.f60437d.m54461c("google.afma.nativeAds.handleNativeAdSignalsLogging", jSONObject), "Error during performing handleNativeAdSignalsLogging", kq0.f51524h);
        } catch (JSONException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Unable to create native ad signals logging JSON.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: p0 */
    public final void mo51980p0(Bundle bundle) {
        if (bundle == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Touch event data is null. No touch event is reported.");
        } else {
            if (!m58344x("touch_reporting")) {
                int i11 = C21183m1.f102850b;
                C0195o.m904c("The ad slot cannot handle external touch events. You must be in the allow list to be able to report your touch events.");
                return;
            }
            this.f60439f.m49852b().mo47241a((int) bundle.getFloat("x"), (int) bundle.getFloat("y"), bundle.getInt("duration_ms"));
            m58334B();
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: q */
    public final void mo51981q(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.f60434a;
        m58336C(C21204t0.m98974b(context, view), C21204t0.m98977e(context, map, map2, view, scaleType), C21204t0.m98975c(view), C21204t0.m98976d(context, view), m58337D(view), null, C21204t0.m98981i(context, this.f60443j), view);
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ jf1 m58340r() {
        return this.f60440g;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ pe1 m58341s() {
        return this.f60441h;
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: t */
    public final void mo51983t() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.f60436c);
            nq0.m53596a(this.f60437d.m54461c("google.afma.nativeAds.handleDownloadedImpression", jSONObject), "Error during performing handleDownloadedImpression", kq0.f51524h);
        } catch (JSONException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: u */
    public final void mo51984u() {
        this.f60437d.m54460b();
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ en1 m58342v() {
        return this.f60442i;
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ ih1 m58343w() {
        return this.f60430D;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m58344x(String str) {
        JSONObject jSONObjectOptJSONObject = this.f60436c.optJSONObject("allow_pub_event_reporting");
        return jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean(str, false);
    }

    /* JADX INFO: renamed from: y */
    public final String m58345y(View view, Map map) {
        if (map != null && view != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (view.equals((View) ((WeakReference) entry.getValue()).get())) {
                    return (String) entry.getKey();
                }
            }
        }
        int iM49915k0 = this.f60438e.m49915k0();
        if (iM49915k0 == 1) {
            return "1099";
        }
        if (iM49915k0 == 2) {
            return "2099";
        }
        if (iM49915k0 != 6) {
            return null;
        }
        return "3099";
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: z */
    public final boolean mo51985z() {
        if (mo51977m() == 0) {
            return true;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44165ud)).booleanValue()) {
            return this.f60445l.f56833j.zzj;
        }
        return true;
    }
}
