package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p781zd.C21183m1;
import p781zd.C21204t0;

/* JADX INFO: loaded from: classes4.dex */
public final class bt1 extends w70 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, fu1 {

    /* JADX INFO: renamed from: o */
    public static final m94 f44703o = m94.m52738u("2011", "1009", "3010");

    /* JADX INFO: renamed from: a */
    public final String f44704a;

    /* JADX INFO: renamed from: c */
    public FrameLayout f44706c;

    /* JADX INFO: renamed from: d */
    public FrameLayout f44707d;

    /* JADX INFO: renamed from: e */
    public final tf4 f44708e;

    /* JADX INFO: renamed from: f */
    public View f44709f;

    /* JADX INFO: renamed from: h */
    public as1 f44711h;

    /* JADX INFO: renamed from: i */
    public ViewOnAttachStateChangeListenerC9430rw f44712i;

    /* JADX INFO: renamed from: k */
    public q70 f44714k;

    /* JADX INFO: renamed from: l */
    public boolean f44715l;

    /* JADX INFO: renamed from: n */
    public GestureDetector f44717n;

    /* JADX INFO: renamed from: b */
    public Map f44705b = new HashMap();

    /* JADX INFO: renamed from: j */
    public InterfaceC19071a f44713j = null;

    /* JADX INFO: renamed from: m */
    public boolean f44716m = false;

    /* JADX INFO: renamed from: g */
    public final int f44710g = ModuleDescriptor.MODULE_VERSION;

    public bt1(FrameLayout frameLayout, FrameLayout frameLayout2, int i10) {
        String str;
        this.f44706c = frameLayout;
        this.f44707d = frameLayout2;
        String canonicalName = frameLayout.getClass().getCanonicalName();
        if ("com.google.android.gms.ads.formats.NativeContentAdView".equals(canonicalName)) {
            str = "1007";
        } else if ("com.google.android.gms.ads.formats.NativeAppInstallAdView".equals(canonicalName)) {
            str = "2009";
        } else {
            "com.google.android.gms.ads.formats.UnifiedNativeAdView".equals(canonicalName);
            str = "3012";
        }
        this.f44704a = str;
        C19070s.m92437c();
        yq0.m58332a(frameLayout, this);
        C19070s.m92437c();
        yq0.m58333b(frameLayout, this);
        this.f44708e = kq0.f51522f;
        this.f44712i = new ViewOnAttachStateChangeListenerC9430rw(this.f44706c.getContext(), this.f44706c);
        frameLayout.setOnTouchListener(this);
        frameLayout.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: f */
    private final synchronized void m47334f() {
        this.f44708e.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.at1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f43002a.m47345N0();
            }
        });
    }

    /* JADX INFO: renamed from: l */
    private final synchronized void m47335l() {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44165ud)).booleanValue() || this.f44711h.m46548q() == 0) {
            return;
        }
        this.f44717n = new GestureDetector(this.f44706c.getContext(), new kt1(this.f44711h, this));
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: D2 */
    public final synchronized void mo47336D2(String str, InterfaceC19071a interfaceC19071a) {
        mo47351b2(str, (View) BinderC19072b.m92463z0(interfaceC19071a), true);
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: G0 */
    public final ViewOnAttachStateChangeListenerC9430rw mo47337G0() {
        return this.f44712i;
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: H0 */
    public final synchronized Map mo47338H0() {
        return this.f44705b;
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: I0 */
    public final synchronized Map mo47339I0() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: K0 */
    public final synchronized String mo47340K0() {
        return this.f44704a;
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: L */
    public final synchronized View mo47341L(String str) {
        WeakReference weakReference;
        if (!this.f44716m && (weakReference = (WeakReference) this.f44705b.get(str)) != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: L0 */
    public final synchronized Map mo47342L0() {
        return this.f44705b;
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: M0 */
    public final InterfaceC19071a mo47343M0() {
        return this.f44713j;
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: M1 */
    public final void mo47344M1(InterfaceC19071a interfaceC19071a) {
        onTouch(this.f44706c, (MotionEvent) BinderC19072b.m92463z0(interfaceC19071a));
    }

    /* JADX INFO: renamed from: N0 */
    public final /* synthetic */ void m47345N0() {
        if (this.f44709f == null) {
            View view = new View(this.f44706c.getContext());
            this.f44709f = view;
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
        }
        if (this.f44706c != this.f44709f.getParent()) {
            this.f44706c.addView(this.f44709f);
        }
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: N2 */
    public final synchronized void mo47346N2(q70 q70Var) {
        if (!this.f44716m) {
            this.f44715l = true;
            this.f44714k = q70Var;
            as1 as1Var = this.f44711h;
            if (as1Var != null) {
                as1Var.m46556z().m48344b(q70Var);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: O */
    public final synchronized void mo47347O(InterfaceC19071a interfaceC19071a) {
        if (this.f44716m) {
            return;
        }
        Object objM92463z0 = BinderC19072b.m92463z0(interfaceC19071a);
        if (!(objM92463z0 instanceof as1)) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Not an instance of native engine. This is most likely a transient error");
            return;
        }
        as1 as1Var = this.f44711h;
        if (as1Var != null) {
            as1Var.m46532a0(this);
        }
        m47334f();
        as1 as1Var2 = (as1) objM92463z0;
        this.f44711h = as1Var2;
        as1Var2.m46530Z(this);
        this.f44711h.m46554x(this.f44706c);
        this.f44711h.m46555y(this.f44707d);
        if (this.f44715l) {
            this.f44711h.m46556z().m48344b(this.f44714k);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43834c5)).booleanValue() && !TextUtils.isEmpty(this.f44711h.m46551u())) {
            m47353c6(this.f44711h.m46551u());
        }
        m47335l();
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: O0 */
    public final synchronized JSONObject mo47348O0() {
        as1 as1Var = this.f44711h;
        if (as1Var == null) {
            return null;
        }
        return as1Var.m46537e0(this.f44706c, mo47338H0(), mo47342L0());
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: P0 */
    public final synchronized JSONObject mo47349P0() {
        as1 as1Var = this.f44711h;
        if (as1Var == null) {
            return null;
        }
        return as1Var.m46538f0(this.f44706c, mo47338H0(), mo47342L0());
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: S1 */
    public final synchronized void mo47350S1(InterfaceC19071a interfaceC19071a, int i10) {
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: b2 */
    public final synchronized void mo47351b2(String str, View view, boolean z10) {
        if (!this.f44716m) {
            Map map = this.f44705b;
            if (view == null) {
                map.remove(str);
                return;
            }
            map.put(str, new WeakReference(view));
            if (!"1098".equals(str) && !"3011".equals(str)) {
                if (C21204t0.m98973a(this.f44710g)) {
                    view.setOnTouchListener(this);
                }
                view.setClickable(true);
                view.setOnClickListener(this);
            }
        }
    }

    /* JADX INFO: renamed from: b6 */
    public final FrameLayout m47352b6() {
        return this.f44706c;
    }

    /* JADX INFO: renamed from: c6 */
    public final synchronized void m47353c6(String str) {
        DisplayMetrics displayMetrics;
        try {
            View frameLayout = new FrameLayout(this.f44707d.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            Context context = this.f44707d.getContext();
            frameLayout.setClickable(false);
            frameLayout.setFocusable(false);
            if (!TextUtils.isEmpty(str)) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                Resources resources = context.getResources();
                if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    try {
                        byte[] bArrDecode = Base64.decode(str, 0);
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
                        bitmapDrawable.setTargetDensity(displayMetrics.densityDpi);
                        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                        bitmapDrawable.setTileModeXY(tileMode, tileMode);
                        frameLayout.setBackground(bitmapDrawable);
                    } catch (IllegalArgumentException e10) {
                        C0195o.m908g("Encountered invalid base64 watermark.", e10);
                    }
                }
            }
            this.f44707d.addView(frameLayout);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: d4 */
    public final /* synthetic */ View mo47354d4() {
        return this.f44706c;
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: f1 */
    public final synchronized void mo47355f1(InterfaceC19071a interfaceC19071a) {
        this.f44711h.m46539g0((View) BinderC19072b.m92463z0(interfaceC19071a));
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: j */
    public final synchronized void mo47356j() {
        try {
            if (this.f44716m) {
                return;
            }
            as1 as1Var = this.f44711h;
            if (as1Var != null) {
                as1Var.m46532a0(this);
                this.f44711h = null;
            }
            this.f44705b.clear();
            this.f44706c.removeAllViews();
            this.f44707d.removeAllViews();
            this.f44705b = null;
            this.f44706c = null;
            this.f44707d = null;
            this.f44709f = null;
            this.f44712i = null;
            this.f44716m = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: o */
    public final synchronized InterfaceC19071a mo47357o(String str) {
        return BinderC19072b.m92462n1(mo47341L(str));
    }

    @Override // com.google.android.gms.internal.ads.fu1
    /* JADX INFO: renamed from: o2 */
    public final FrameLayout mo47358o2() {
        return this.f44707d;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        as1 as1Var = this.f44711h;
        if (as1Var == null || !as1Var.m46549r()) {
            return;
        }
        this.f44711h.m46541i0();
        this.f44711h.m46534b0(view, this.f44706c, mo47338H0(), mo47342L0(), false);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        as1 as1Var = this.f44711h;
        if (as1Var != null) {
            FrameLayout frameLayout = this.f44706c;
            as1Var.m46536d0(frameLayout, mo47338H0(), mo47342L0(), as1.m46504s(frameLayout));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        as1 as1Var = this.f44711h;
        if (as1Var != null) {
            FrameLayout frameLayout = this.f44706c;
            as1Var.m46536d0(frameLayout, mo47338H0(), mo47342L0(), as1.m46504s(frameLayout));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        as1 as1Var = this.f44711h;
        if (as1Var != null) {
            as1Var.m46535c0(view, motionEvent, this.f44706c);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44165ud)).booleanValue() && this.f44717n != null && this.f44711h.m46548q() != 0) {
                this.f44717n.onTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: u1 */
    public final synchronized void mo47359u1(InterfaceC19071a interfaceC19071a) {
        if (this.f44716m) {
            return;
        }
        this.f44713j = interfaceC19071a;
    }
}
