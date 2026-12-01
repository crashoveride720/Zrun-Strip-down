package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class zs1 extends b80 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, fu1 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f61258a;

    /* JADX INFO: renamed from: b */
    public final Map f61259b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Map f61260c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Map f61261d = new HashMap();

    /* JADX INFO: renamed from: e */
    public as1 f61262e;

    /* JADX INFO: renamed from: f */
    public ViewOnAttachStateChangeListenerC9430rw f61263f;

    public zs1(View view, HashMap map, HashMap map2) {
        view.setOnTouchListener(this);
        view.setOnClickListener(this);
        C19070s.m92437c();
        yq0.m58332a(view, this);
        C19070s.m92437c();
        yq0.m58333b(view, this);
        this.f61258a = new WeakReference(view);
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            View view2 = (View) entry.getValue();
            if (view2 != null) {
                this.f61259b.put(str, new WeakReference(view2));
                if (!"1098".equals(str) && !"3011".equals(str)) {
                    view2.setOnTouchListener(this);
                    view2.setClickable(true);
                    view2.setOnClickListener(this);
                }
            }
        }
        this.f61261d.putAll(this.f61259b);
        for (Map.Entry entry2 : map2.entrySet()) {
            View view3 = (View) entry2.getValue();
            if (view3 != null) {
                this.f61260c.put((String) entry2.getKey(), new WeakReference(view3));
                view3.setOnTouchListener(this);
                view3.setClickable(false);
            }
        }
        this.f61261d.putAll(this.f61260c);
        this.f61263f = new ViewOnAttachStateChangeListenerC9430rw(view.getContext(), view);
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: G0 */
    public final ViewOnAttachStateChangeListenerC9430rw mo47337G0() {
        return this.f61263f;
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: H0 */
    public final synchronized Map mo47338H0() {
        return this.f61261d;
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: I0 */
    public final synchronized Map mo47339I0() {
        return this.f61260c;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: K0 */
    public final synchronized String mo47340K0() {
        return "1007";
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: L */
    public final synchronized View mo47341L(String str) {
        WeakReference weakReference = (WeakReference) this.f61261d.get(str);
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: L0 */
    public final synchronized Map mo47342L0() {
        return this.f61259b;
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: M0 */
    public final synchronized InterfaceC19071a mo47343M0() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.c80
    /* JADX INFO: renamed from: O */
    public final synchronized void mo47672O(InterfaceC19071a interfaceC19071a) {
        try {
            if (this.f61262e != null) {
                Object objM92463z0 = BinderC19072b.m92463z0(interfaceC19071a);
                if (!(objM92463z0 instanceof View)) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f("Calling NativeAdViewHolderNonagonDelegate.setClickConfirmingView with wrong wrapped object");
                }
                this.f61262e.m46539g0((View) objM92463z0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: O0 */
    public final synchronized JSONObject mo47348O0() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: P0 */
    public final synchronized JSONObject mo47349P0() {
        as1 as1Var = this.f61262e;
        if (as1Var == null) {
            return null;
        }
        return as1Var.m46538f0(mo47354d4(), mo47338H0(), mo47342L0());
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: b2 */
    public final synchronized void mo47351b2(String str, View view, boolean z10) {
        this.f61261d.put(str, new WeakReference(view));
        if (!"1098".equals(str) && !"3011".equals(str)) {
            this.f61259b.put(str, new WeakReference(view));
            view.setClickable(true);
            view.setOnClickListener(this);
            view.setOnTouchListener(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: d4 */
    public final View mo47354d4() {
        return (View) this.f61258a.get();
    }

    @Override // com.google.android.gms.internal.ads.c80
    /* JADX INFO: renamed from: n0 */
    public final synchronized void mo47673n0(InterfaceC19071a interfaceC19071a) {
        Object objM92463z0 = BinderC19072b.m92463z0(interfaceC19071a);
        if (!(objM92463z0 instanceof as1)) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Not an instance of InternalNativeAd. This is most likely a transient error");
            return;
        }
        as1 as1Var = this.f61262e;
        if (as1Var != null) {
            as1Var.m46532a0(this);
        }
        as1 as1Var2 = (as1) objM92463z0;
        if (!as1Var2.m46550t()) {
            int i11 = C21183m1.f102850b;
            C0195o.m904c("Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account.");
        } else {
            this.f61262e = as1Var2;
            as1Var2.m46530Z(this);
            this.f61262e.m46554x(mo47354d4());
        }
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: o2 */
    public final FrameLayout mo47358o2() {
        return null;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        as1 as1Var = this.f61262e;
        if (as1Var != null) {
            as1Var.m46534b0(view, mo47354d4(), mo47338H0(), mo47342L0(), true);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        as1 as1Var = this.f61262e;
        if (as1Var != null) {
            as1Var.m46536d0(mo47354d4(), mo47338H0(), mo47342L0(), as1.m46504s(mo47354d4()));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        as1 as1Var = this.f61262e;
        if (as1Var != null) {
            as1Var.m46536d0(mo47354d4(), mo47338H0(), mo47342L0(), as1.m46504s(mo47354d4()));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        as1 as1Var = this.f61262e;
        if (as1Var != null) {
            as1Var.m46535c0(view, motionEvent, mo47354d4());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.c80
    /* JADX INFO: renamed from: p */
    public final synchronized void mo47674p() {
        as1 as1Var = this.f61262e;
        if (as1Var != null) {
            as1Var.m46532a0(this);
            this.f61262e = null;
        }
    }
}
