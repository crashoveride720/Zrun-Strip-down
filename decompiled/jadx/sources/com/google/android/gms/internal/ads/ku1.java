package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.InterfaceC19336b2;
import p680vd.InterfaceC19355e2;
import p781zd.C21183m1;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class ku1 implements os1, yj1 {

    /* JADX INFO: renamed from: a */
    public final ah0 f51616a;

    /* JADX INFO: renamed from: b */
    public final jf1 f51617b;

    /* JADX INFO: renamed from: c */
    public final mh1 f51618c;

    /* JADX INFO: renamed from: d */
    public final pe1 f51619d;

    /* JADX INFO: renamed from: e */
    public final en1 f51620e;

    /* JADX INFO: renamed from: f */
    public final Context f51621f;

    /* JADX INFO: renamed from: g */
    public final z43 f51622g;

    /* JADX INFO: renamed from: h */
    public final VersionInfoParcel f51623h;

    /* JADX INFO: renamed from: i */
    public final t53 f51624i;

    /* JADX INFO: renamed from: j */
    public boolean f51625j = false;

    /* JADX INFO: renamed from: k */
    public boolean f51626k = false;

    /* JADX INFO: renamed from: l */
    public boolean f51627l = true;

    /* JADX INFO: renamed from: m */
    public final wg0 f51628m;

    /* JADX INFO: renamed from: n */
    public final xg0 f51629n;

    public ku1(wg0 wg0Var, xg0 xg0Var, ah0 ah0Var, jf1 jf1Var, mh1 mh1Var, pe1 pe1Var, en1 en1Var, Context context, z43 z43Var, VersionInfoParcel versionInfoParcel, t53 t53Var) {
        this.f51628m = wg0Var;
        this.f51629n = xg0Var;
        this.f51616a = ah0Var;
        this.f51617b = jf1Var;
        this.f51618c = mh1Var;
        this.f51619d = pe1Var;
        this.f51620e = en1Var;
        this.f51621f = context;
        this.f51622g = z43Var;
        this.f51623h = versionInfoParcel;
        this.f51624i = t53Var;
    }

    /* JADX INFO: renamed from: r */
    public static final HashMap m51958r(Map map) {
        HashMap map2 = new HashMap();
        if (map == null) {
            return map2;
        }
        synchronized (map) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    View view = (View) ((WeakReference) entry.getValue()).get();
                    if (view != null) {
                        map2.put((String) entry.getKey(), view);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return map2;
    }

    @Override // com.google.android.gms.internal.ads.yj1
    /* JADX INFO: renamed from: E */
    public final void mo48664E() {
        try {
            ah0 ah0Var = this.f51616a;
            if (ah0Var == null || !ah0Var.mo46253Q0()) {
                return;
            }
            z43 z43Var = this.f51622g;
            if (z43Var.f60749e != 4 && !z43Var.f60710D0) {
                return;
            }
            ah0Var.mo46263z();
            this.f51617b.m51305k();
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Failed to report impression from an adapter", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: H0 */
    public final boolean mo51959H0() {
        return this.f51622g.f60725L;
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: N0 */
    public final void mo51960N0() {
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: O0 */
    public final void mo51961O0() {
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: Q0 */
    public final void mo51962Q0() {
        int i10 = C21183m1.f102850b;
        C0195o.m907f("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: R */
    public final void mo51963R(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: S */
    public final void mo51964S(String str) {
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00cf A[Catch: RemoteException -> 0x002b, JSONException -> 0x0047, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0047, blocks: (B:49:0x00b4, B:50:0x00c9, B:52:0x00cf), top: B:71:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00c9 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: a */
    public final void mo51965a(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        Object obj;
        ClassLoader classLoader;
        Iterator it;
        InterfaceC19071a interfaceC19071aMo46250N0;
        try {
            InterfaceC19071a interfaceC19071aM92462n1 = BinderC19072b.m92462n1(view);
            JSONObject jSONObject = this.f51622g.f60760j0;
            boolean z10 = true;
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44082q2)).booleanValue() && jSONObject.length() != 0) {
                Map map3 = map == null ? new HashMap() : map;
                Map map4 = map2 == null ? new HashMap() : map2;
                HashMap map5 = new HashMap();
                map5.putAll(map3);
                map5.putAll(map4);
                Iterator<String> itKeys = jSONObject.keys();
                loop0: while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        WeakReference weakReference = (WeakReference) map5.get(next);
                        if (weakReference != null && (obj = weakReference.get()) != null) {
                            Class<?> cls = obj.getClass();
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44100r2)).booleanValue() && next.equals("3010")) {
                                ah0 ah0Var = this.f51616a;
                                Object objM92463z0 = null;
                                if (ah0Var != null) {
                                    try {
                                        interfaceC19071aMo46250N0 = ah0Var.mo46250N0();
                                    } catch (RemoteException | IllegalArgumentException unused) {
                                    }
                                } else {
                                    wg0 wg0Var = this.f51628m;
                                    if (wg0Var != null) {
                                        interfaceC19071aMo46250N0 = wg0Var.m57389U3();
                                    } else {
                                        xg0 xg0Var = this.f51629n;
                                        interfaceC19071aMo46250N0 = xg0Var != null ? xg0Var.m57841m() : null;
                                    }
                                }
                                if (interfaceC19071aMo46250N0 != null) {
                                    objM92463z0 = BinderC19072b.m92463z0(interfaceC19071aMo46250N0);
                                }
                                if (objM92463z0 != null) {
                                    cls = objM92463z0.getClass();
                                    ArrayList arrayList = new ArrayList();
                                    C21195q0.m98951a(jSONArrayOptJSONArray, arrayList);
                                    C19070s.m92441g();
                                    classLoader = this.f51621f.getClassLoader();
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (Class.forName((String) it.next(), false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                try {
                                    ArrayList arrayList2 = new ArrayList();
                                    C21195q0.m98951a(jSONArrayOptJSONArray, arrayList2);
                                    C19070s.m92441g();
                                    classLoader = this.f51621f.getClassLoader();
                                    it = arrayList2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (Class.forName((String) it.next(), false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                } catch (JSONException unused2) {
                                    continue;
                                }
                            }
                        }
                        z10 = false;
                        break;
                    }
                }
            }
            this.f51627l = z10;
            HashMap mapM51958r = m51958r(map);
            HashMap mapM51958r2 = m51958r(map2);
            ah0 ah0Var2 = this.f51616a;
            if (ah0Var2 != null) {
                ah0Var2.mo46240C5(interfaceC19071aM92462n1, BinderC19072b.m92462n1(mapM51958r), BinderC19072b.m92462n1(mapM51958r2));
                return;
            }
            wg0 wg0Var2 = this.f51628m;
            if (wg0Var2 != null) {
                wg0Var2.m57397i4(interfaceC19071aM92462n1, BinderC19072b.m92462n1(mapM51958r), BinderC19072b.m92462n1(mapM51958r2));
                wg0Var2.m57395g0(interfaceC19071aM92462n1);
                return;
            }
            xg0 xg0Var2 = this.f51629n;
            if (xg0Var2 != null) {
                xg0Var2.m57843v3(interfaceC19071aM92462n1, BinderC19072b.m92462n1(mapM51958r), BinderC19072b.m92462n1(mapM51958r2));
                xg0Var2.m57826A0(interfaceC19071aM92462n1);
            }
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Failed to call trackView", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: b */
    public final void mo51966b(View view, Map map) {
        try {
            InterfaceC19071a interfaceC19071aM92462n1 = BinderC19072b.m92462n1(view);
            ah0 ah0Var = this.f51616a;
            if (ah0Var != null) {
                ah0Var.mo46242G4(interfaceC19071aM92462n1);
                return;
            }
            wg0 wg0Var = this.f51628m;
            if (wg0Var != null) {
                wg0Var.m57399o2(interfaceC19071aM92462n1);
                return;
            }
            xg0 xg0Var = this.f51629n;
            if (xg0Var != null) {
                xg0Var.m57838e2(interfaceC19071aM92462n1);
            }
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Failed to call untrackView", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: c */
    public final void mo51967c(View view) {
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: d */
    public final JSONObject mo51968d(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: e */
    public final void mo51969e() {
        this.f51626k = true;
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: f */
    public final void mo51970f(View view, View view2, Map map, Map map2, boolean z10, ImageView.ScaleType scaleType, int i10) {
        if (!this.f51626k) {
            int i11 = C21183m1.f102850b;
            C0195o.m907f("Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.");
        } else if (this.f51622g.f60725L) {
            m51982s(view2);
        } else {
            int i12 = C21183m1.f102850b;
            C0195o.m907f("Custom click reporting for 3p ads failed. Ad unit id not in allow list.");
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: g */
    public final boolean mo51971g(Bundle bundle) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: h */
    public final void mo51972h(View view, MotionEvent motionEvent, View view2) {
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: i */
    public final void mo51973i(InterfaceC19355e2 interfaceC19355e2) {
        int i10 = C21183m1.f102850b;
        C0195o.m907f("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: j */
    public final JSONObject mo51974j(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: k */
    public final void mo51975k(View view, View view2, Map map, Map map2, boolean z10, ImageView.ScaleType scaleType) {
        if (this.f51626k && this.f51622g.f60725L) {
            return;
        }
        m51982s(view);
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: l */
    public final void mo51976l(InterfaceC19336b2 interfaceC19336b2) {
        int i10 = C21183m1.f102850b;
        C0195o.m907f("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: m */
    public final int mo51977m() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.yj1
    /* JADX INFO: renamed from: n */
    public final void mo48669n() {
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: o */
    public final void mo51978o(g90 g90Var) {
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: p */
    public final void mo51979p(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: p0 */
    public final void mo51980p0(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: q */
    public final void mo51981q(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        try {
            if (!this.f51625j) {
                this.f51625j = C19070s.m92453s().m99018g(this.f51621f, this.f51623h.afmaVersion, this.f51622g.f60707C.toString(), this.f51624i.f56830g);
            }
            if (this.f51627l) {
                ah0 ah0Var = this.f51616a;
                if (ah0Var == null) {
                    wg0 wg0Var = this.f51628m;
                    if (wg0Var != null && !wg0Var.m57394g()) {
                        wg0Var.m57385M0();
                        this.f51617b.m51305k();
                        return;
                    }
                    xg0 xg0Var = this.f51629n;
                    if (xg0Var == null || xg0Var.m57833O0()) {
                        return;
                    }
                    xg0Var.m57830J0();
                    this.f51617b.m51305k();
                    return;
                }
                z43 z43Var = this.f51622g;
                if (z43Var.f60710D0) {
                    if (ah0Var.mo46253Q0()) {
                        return;
                    }
                    ah0Var.mo46263z();
                    this.f51617b.m51305k();
                    return;
                }
                if (ah0Var.mo46253Q0() && z43Var.f60749e == 4) {
                    this.f51618c.m52832k();
                } else {
                    ah0Var.mo46263z();
                    this.f51617b.m51305k();
                }
            }
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Failed to call recordImpression", e10);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m51982s(View view) {
        try {
            ah0 ah0Var = this.f51616a;
            if (ah0Var != null && !ah0Var.mo46259m()) {
                ah0Var.mo46262v0(BinderC19072b.m92462n1(view));
                this.f51619d.mo45060B();
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43361Ac)).booleanValue()) {
                    this.f51620e.mo47612E();
                    return;
                }
                return;
            }
            wg0 wg0Var = this.f51628m;
            if (wg0Var != null && !wg0Var.m57386N0()) {
                wg0Var.m57391d0(BinderC19072b.m92462n1(view));
                this.f51619d.mo45060B();
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43361Ac)).booleanValue()) {
                    this.f51620e.mo47612E();
                    return;
                }
                return;
            }
            xg0 xg0Var = this.f51629n;
            if (xg0Var == null || xg0Var.m57834P0()) {
                return;
            }
            xg0Var.m57831J5(BinderC19072b.m92462n1(view));
            this.f51619d.mo45060B();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43361Ac)).booleanValue()) {
                this.f51620e.mo47612E();
            }
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Failed to call handleClick", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: t */
    public final void mo51983t() {
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: u */
    public final void mo51984u() {
        try {
            ah0 ah0Var = this.f51616a;
            if (ah0Var != null) {
                ah0Var.mo46239A();
            }
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Failed to call destroy", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.os1
    /* JADX INFO: renamed from: z */
    public final boolean mo51985z() {
        return true;
    }
}
