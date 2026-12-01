package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.smartparkinglot;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.logic.service.parkrec.C5863a;
import com.baidu.navisdk.pronavi.p154ui.base.C5977a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.talos.C5959d;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.navisdk.utils.C7431a;
import com.baidu.p057b.C3582i;
import com.baidu.talos.TalosManager;
import com.baidu.talos.core.data.ParamMap;
import com.baidu.talos.playground.container.BMTalosRootContainer;
import com.baidu.talos.view.Container;
import com.baidu.talos.view.TalosContainerViewInitParams;
import java.util.HashMap;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.c */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewOnClickListenerC6912c extends C5977a implements View.OnClickListener {

    /* JADX INFO: renamed from: j */
    private final C5978b f33298j;

    /* JADX INFO: renamed from: k */
    private final LifecycleOwner f33299k;

    /* JADX INFO: renamed from: l */
    private ViewGroup f33300l;

    /* JADX INFO: renamed from: m */
    private BMTalosRootContainer f33301m;

    /* JADX INFO: renamed from: n */
    private boolean f33302n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC1017b0<C5863a> f33303o;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.c$b */
    public static final class b implements Container.StateListener {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.c$c */
    public static final class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            animation.getClass();
            ViewOnClickListenerC6912c.this.m36203U();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            animation.getClass();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            animation.getClass();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.c$d */
    public static final class d extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f33306b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super("");
            this.f33306b = str;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            ViewOnClickListenerC6912c.this.m36217d(this.f33306b);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC6912c(C5978b c5978b, LifecycleOwner lifecycleOwner, ViewGroup viewGroup) {
        super(c5978b, viewGroup);
        c5978b.getClass();
        lifecycleOwner.getClass();
        this.f33298j = c5978b;
        this.f33299k = lifecycleOwner;
        this.f33302n = true;
        this.f33303o = new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.g
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                ViewOnClickListenerC6912c.m36208a(this.f33322a, (C5863a) obj);
            }
        };
    }

    /* JADX INFO: renamed from: T */
    private final void m36202T() {
        C1014a0<C5863a> c1014a0M26581g;
        C5476q c5476q = (C5476q) this.f33298j.m25968b(C5476q.class);
        if (c5476q == null || (c1014a0M26581g = c5476q.m26581g()) == null) {
            return;
        }
        c1014a0M26581g.observe(this.f33299k, this.f33303o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public final void m36203U() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingLotListTalosView", "onHide + " + this.f33301m + ", mRootView = " + this.f33300l);
        }
        BMTalosRootContainer bMTalosRootContainer = this.f33301m;
        if (bMTalosRootContainer == null || this.f33300l == null) {
            return;
        }
        bMTalosRootContainer.clearAnimation();
        ViewGroup viewGroup = this.f33300l;
        viewGroup.getClass();
        viewGroup.setVisibility(8);
        BMTalosRootContainer bMTalosRootContainer2 = this.f33301m;
        bMTalosRootContainer2.getClass();
        bMTalosRootContainer2.setVisibility(8);
    }

    /* JADX INFO: renamed from: V */
    private final void m36204V() {
        C1014a0<C5863a> c1014a0M26581g;
        C5476q c5476q = (C5476q) this.f33298j.m25968b(C5476q.class);
        if (c5476q == null || (c1014a0M26581g = c5476q.m26581g()) == null) {
            return;
        }
        c1014a0M26581g.removeObserver(this.f33303o);
    }

    /* JADX INFO: renamed from: W */
    private final void m36205W() {
        ViewGroup viewGroup = this.f33300l;
        if (viewGroup == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (this.f34379f == 2) {
            int iM37578a = C7050b.m37578a(false, this.f33298j.m26182G());
            int iM37585b = C7050b.m37585b(false, this.f33298j.m26182G());
            marginLayoutParams.width = C7050b.m37596e() - (iM37585b * 2);
            marginLayoutParams.leftMargin = iM37578a + C6854a.m35415c().m35416a();
            marginLayoutParams.rightMargin = iM37585b;
            marginLayoutParams.topMargin = C7050b.m37608p();
            marginLayoutParams.height = -1;
        } else {
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = C6378a.f29433a.m31089a() / 2;
        }
        ViewGroup viewGroup2 = this.f33300l;
        viewGroup2.getClass();
        viewGroup2.setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: renamed from: e */
    private final BMTalosRootContainer m36209e(String str) {
        TalosContainerViewInitParams talosContainerViewInitParamsBuild = new TalosContainerViewInitParams.Builder().packageName("bdmap.aide.yfPage").moudleName("BMNavNewEnergyInRows").keepLoading(false).stateListener(new b()).build();
        this.f33302n = C7080b.m37800b();
        Bundle bundle = new Bundle();
        bundle.putString("industry_page", "inLine");
        bundle.putString("industry_type", "parking");
        bundle.putString("dayNightStyle", String.valueOf(this.f33302n ? 1 : 0));
        if (str != null) {
            bundle.putString("uid", str);
        }
        EnumC7268i enumC7268i = EnumC7268i.TALOS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingLotListTalosView", "createTalosView mIsCurDayStyle:" + this.f33302n + ", bundle:" + bundle);
        }
        BMTalosRootContainer bMTalosRootContainerCreateTalosContainer = TalosManager.getTalosContainerViewManager().createTalosContainer(this.f33298j.mo20781e(), talosContainerViewInitParamsBuild, bundle);
        if (bMTalosRootContainerCreateTalosContainer == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.talos.playground.container.BMTalosRootContainer");
            return null;
        }
        BMTalosRootContainer bMTalosRootContainer = bMTalosRootContainerCreateTalosContainer;
        C5959d.a aVarM29036a = new C5959d.a().m29036a("");
        C5978b c5978b = this.f33298j;
        c5978b.getClass();
        bMTalosRootContainer.setEventListener(aVarM29036a.m29035a(c5978b).m29037a());
        return bMTalosRootContainer;
    }

    /* JADX INFO: renamed from: R */
    public final void m36212R() {
        BMTalosRootContainer.OnEventListener eventListener;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingLotListTalosView", "onDestroy->");
        }
        BMTalosRootContainer bMTalosRootContainer = this.f33301m;
        if (bMTalosRootContainer == null || (eventListener = bMTalosRootContainer.getEventListener()) == null) {
            return;
        }
        ((C5959d) eventListener).m29031a();
    }

    /* JADX INFO: renamed from: S */
    public final void m36213S() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingLotListTalosView", "updateData-> isVisibility= " + mo23778f());
        }
        BMTalosRootContainer bMTalosRootContainer = this.f33301m;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.sendEvent("rgps_data_update", (ParamMap) null);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public boolean mo23858a(Bundle bundle) {
        String string;
        super.mo23858a(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("show bundle=");
            sb2.append(bundle);
            sb2.append(", ");
            sb2.append(this.f33300l);
            sb2.append(" parent = ");
            ViewGroup viewGroup = this.f33300l;
            sb2.append(viewGroup != null ? viewGroup.getParent() : null);
            enumC7268i.m38122e("RGMMParkingLotListTalosView", sb2.toString());
        }
        this.f33298j.m20786j().m19141e("RGUgcGroupComponent").m19123a(10003).m19126a();
        C4338e.m19198E().m19219a(1);
        if (bundle == null || (string = bundle.getString("uid")) == null) {
            string = null;
        }
        if (this.f33300l == null) {
            m36215b(string);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        BMTalosRootContainer bMTalosRootContainer = this.f33301m;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.onResume(this.f33298j.mo20781e(), (ParamMap) null);
        }
        m36202T();
        ViewGroup viewGroup2 = this.f33300l;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f33301m;
        if (bMTalosRootContainer2 != null) {
            bMTalosRootContainer2.clearAnimation();
        }
        BMTalosRootContainer bMTalosRootContainer3 = this.f33301m;
        if (bMTalosRootContainer3 != null) {
            bMTalosRootContainer3.setVisibility(0);
        }
        m36205W();
        Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_IN, 0L, 300L);
        BMTalosRootContainer bMTalosRootContainer4 = this.f33301m;
        bMTalosRootContainer4.getClass();
        bMTalosRootContainer4.startAnimation(animationM39143a);
        C7424a.m39137c(new d(string));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m36215b(String str) {
        ViewParent parent;
        ViewGroup viewGroup = (ViewGroup) this.f34375b.findViewById(C4662R.id.navi_rg_parking_list_layout);
        this.f33300l = viewGroup;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewOnClickListenerC6912c.m36206a(view);
                }
            });
        }
        if (this.f33301m == null) {
            this.f33301m = m36209e(str);
        }
        BMTalosRootContainer bMTalosRootContainer = this.f33301m;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.setOnClickListener(this);
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f33301m;
        if (bMTalosRootContainer2 != null && (parent = bMTalosRootContainer2.getParent()) != null) {
            ((ViewGroup) parent).removeView((View) this.f33301m);
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ViewGroup viewGroup2 = this.f33300l;
        if (viewGroup2 != null) {
            viewGroup2.addView((View) this.f33301m, layoutParams);
        }
        m36205W();
    }

    /* JADX INFO: renamed from: c */
    public final void m36216c(String str) {
        BMTalosRootContainer.OnEventListener eventListener;
        super.onResume();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingLotListTalosView", "onResume-> uid= " + str);
        }
        BMTalosRootContainer bMTalosRootContainer = this.f33301m;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.onResume(this.f33298j.mo20781e(), (ParamMap) null);
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f33301m;
        if (bMTalosRootContainer2 != null && (eventListener = bMTalosRootContainer2.getEventListener()) != null) {
            ((C5959d) eventListener).m29033c();
        }
        m36217d(str);
    }

    /* JADX INFO: renamed from: d */
    public final void m36217d(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingLotListTalosView", "sendAnchorItemEvent --> id:" + str);
        }
        if (str != null) {
            HashMap map = new HashMap();
            map.put("uid", str);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMParkingLotListTalosView", "sendAnchorItemEvent-> data=" + map + ", mContentTalosView=" + this.f33301m);
            }
            BMTalosRootContainer bMTalosRootContainer = this.f33301m;
            if (bMTalosRootContainer != null) {
                bMTalosRootContainer.sendEvent("rgps_click_map_park_space", map);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    public void onPause() {
        BMTalosRootContainer.OnEventListener eventListener;
        super.onPause();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingLotListTalosView", "onPause->");
        }
        BMTalosRootContainer bMTalosRootContainer = this.f33301m;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.onPause((ParamMap) null);
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f33301m;
        if (bMTalosRootContainer2 == null || (eventListener = bMTalosRootContainer2.getEventListener()) == null) {
            return;
        }
        ((C5959d) eventListener).m29032b();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m36214b(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("ori change + ");
            sb2.append(this.f33300l);
            sb2.append(" parent = ");
            ViewGroup viewGroup2 = this.f33300l;
            sb2.append(viewGroup2 != null ? viewGroup2.getParent() : null);
            enumC7268i.m38122e("RGMMParkingLotListTalosView", sb2.toString());
        }
        this.f33300l = null;
        if (mo23778f()) {
            mo23858a((Bundle) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m36208a(ViewOnClickListenerC6912c viewOnClickListenerC6912c, C5863a c5863a) {
        viewOnClickListenerC6912c.getClass();
        if (c5863a == null || !c5863a.m28559c() || c5863a.m28557a() == null || !viewOnClickListenerC6912c.mo23778f()) {
            return;
        }
        viewOnClickListenerC6912c.m36213S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m36206a(View view) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("hide + ");
            sb2.append(this.f33300l);
            sb2.append(" parent = ");
            ViewGroup viewGroup = this.f33300l;
            sb2.append(viewGroup != null ? viewGroup.getParent() : null);
            sb2.append(", mContentTalosView=");
            sb2.append(this.f33301m);
            enumC7268i.m38122e("RGMMParkingLotListTalosView", sb2.toString());
        }
        m36204V();
        BMTalosRootContainer bMTalosRootContainer = this.f33301m;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.onPause((ParamMap) null);
        }
        if (this.f33300l == null || this.f33301m == null) {
            return;
        }
        Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_OUT, 0L, 300L);
        animationM39143a.setFillAfter(true);
        animationM39143a.setAnimationListener(new c());
        BMTalosRootContainer bMTalosRootContainer2 = this.f33301m;
        bMTalosRootContainer2.getClass();
        bMTalosRootContainer2.clearAnimation();
        BMTalosRootContainer bMTalosRootContainer3 = this.f33301m;
        bMTalosRootContainer3.getClass();
        bMTalosRootContainer3.startAnimation(animationM39143a);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingLotListTalosView", "updateStyle day:" + z10 + ", mIsCurDayStyle:" + this.f33302n);
        }
        if (this.f33302n == z10) {
            return;
        }
        this.f33302n = z10;
        HashMap map = new HashMap();
        map.put(StyleAttr.NAME_STYLE, new Integer(z10 ? 1 : 0));
        BMTalosRootContainer bMTalosRootContainer = this.f33301m;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.sendEvent("com_onDayNightChange", map);
        }
    }
}
