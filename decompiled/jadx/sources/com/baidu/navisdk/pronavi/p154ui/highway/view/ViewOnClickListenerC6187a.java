package com.baidu.navisdk.pronavi.p154ui.highway.view;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.mapframework.talos.utils.TalosEventUtil;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.pronavi.p154ui.base.C5977a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.talos.C5959d;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.view.a */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC6187a extends C5977a implements View.OnClickListener {

    /* JADX INFO: renamed from: j */
    private final LifecycleOwner f28818j;

    /* JADX INFO: renamed from: k */
    private ViewGroup f28819k;

    /* JADX INFO: renamed from: l */
    private BMTalosRootContainer f28820l;

    /* JADX INFO: renamed from: m */
    private final int f28821m;

    /* JADX INFO: renamed from: n */
    private final int f28822n;

    /* JADX INFO: renamed from: o */
    private boolean f28823o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC1017b0<ArrayList<C5249e>> f28824p;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.view.a$b */
    public static final class b implements Container.StateListener {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.view.a$c */
    public static final class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            animation.getClass();
            ViewOnClickListenerC6187a.this.m30207W();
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

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.view.a$d */
    public static final class d extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f28827b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super("");
            this.f28827b = str;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            ViewOnClickListenerC6187a.this.m30218d(this.f28827b);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC6187a(C5978b c5978b, LifecycleOwner lifecycleOwner, ViewGroup viewGroup) {
        super(c5978b, viewGroup);
        c5978b.getClass();
        lifecycleOwner.getClass();
        this.f28818j = lifecycleOwner;
        this.f28821m = C4814h.m21694c();
        this.f28822n = C7080b.m37796b(C4662R.color.nsdk_rg_transparent);
        this.f28823o = true;
        this.f28824p = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.highway.view.c
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                ViewOnClickListenerC6187a.m30214a(this.f28848a, (ArrayList) obj);
            }
        };
    }

    /* JADX INFO: renamed from: T */
    private final void m30204T() {
        C5466i c5466i = (C5466i) this.f28207i.m25968b(C5466i.class);
        c5466i.getClass();
        c5466i.m26473b().observe(this.f28818j, this.f28824p);
    }

    /* JADX INFO: renamed from: U */
    private final LinearLayout.LayoutParams m30205U() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(!m37700N() ? C7050b.m37599g() : -1, -1);
        if (this.f34379f == 1) {
            layoutParams.topMargin = C7050b.m37605m();
            layoutParams.leftMargin = 0;
            layoutParams.bottomMargin = 0;
            layoutParams.rightMargin = 0;
            return layoutParams;
        }
        layoutParams.leftMargin = C7050b.m37578a(false, m37701O());
        layoutParams.topMargin = C7050b.m37608p();
        layoutParams.bottomMargin = 0;
        layoutParams.rightMargin = C7050b.m37578a(false, m37701O());
        if (C6854a.m35415c().m35423b()) {
            int statusBarHeight = ScreenUtil.getInstance().getStatusBarHeight(this.f28207i.mo20781e());
            layoutParams.leftMargin += statusBarHeight;
            layoutParams.rightMargin += statusBarHeight;
        }
        return layoutParams;
    }

    /* JADX INFO: renamed from: V */
    private final void m30206V() {
        BMTalosRootContainer bMTalosRootContainer = this.f28820l;
        if (bMTalosRootContainer == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = bMTalosRootContainer.getLayoutParams();
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        C4723c c4723cM37699L = m37699L();
        Pair<Integer, Integer> pairM30211a = m30211a(c4723cM37699L.f22389c, c4723cM37699L.f22389c == 2 ? C7050b.m37577a(false, c4723cM37699L) : 0);
        int i10 = marginLayoutParams.leftMargin;
        Integer num = (Integer) pairM30211a.first;
        if (num != null && i10 == num.intValue()) {
            int i11 = marginLayoutParams.rightMargin;
            Integer num2 = (Integer) pairM30211a.second;
            if (num2 != null && i11 == num2.intValue()) {
                return;
            }
        }
        Object obj = pairM30211a.first;
        obj.getClass();
        marginLayoutParams.leftMargin = ((Number) obj).intValue();
        Object obj2 = pairM30211a.second;
        obj2.getClass();
        marginLayoutParams.rightMargin = ((Number) obj2).intValue();
        BMTalosRootContainer bMTalosRootContainer2 = this.f28820l;
        bMTalosRootContainer2.getClass();
        bMTalosRootContainer2.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final void m30207W() {
        BMTalosRootContainer bMTalosRootContainer = this.f28820l;
        if (bMTalosRootContainer == null || this.f28819k == null) {
            return;
        }
        bMTalosRootContainer.clearAnimation();
        ViewGroup viewGroup = this.f28819k;
        viewGroup.getClass();
        viewGroup.setVisibility(8);
        BMTalosRootContainer bMTalosRootContainer2 = this.f28820l;
        bMTalosRootContainer2.getClass();
        bMTalosRootContainer2.setVisibility(8);
    }

    /* JADX INFO: renamed from: X */
    private final void m30208X() {
        this.f28207i.m20786j().m19141e("RGHighwayPanelService").m19123a(800001).m19124a(Boolean.TRUE).m19126a();
    }

    /* JADX INFO: renamed from: Y */
    private final void m30209Y() {
        ViewGroup viewGroup = this.f28819k;
        if (viewGroup != null) {
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(viewGroup, "backgroundColor", this.f28822n, this.f28821m);
            objectAnimatorOfInt.getClass();
            objectAnimatorOfInt.setDuration(200L);
            objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
            objectAnimatorOfInt.start();
        }
    }

    /* JADX INFO: renamed from: Z */
    private final void m30210Z() {
        ViewGroup viewGroup = this.f28819k;
        if (viewGroup != null) {
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(viewGroup, "backgroundColor", this.f28821m, this.f28822n);
            objectAnimatorOfInt.getClass();
            objectAnimatorOfInt.setDuration(200L);
            objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
            objectAnimatorOfInt.start();
        }
    }

    /* JADX INFO: renamed from: a0 */
    private final void m30215a0() {
        C5466i c5466i = (C5466i) this.f28207i.m25968b(C5466i.class);
        c5466i.getClass();
        c5466i.m26473b().removeObserver(this.f28824p);
    }

    /* JADX INFO: renamed from: b */
    private final BMTalosRootContainer m30216b(String str) {
        TalosContainerViewInitParams talosContainerViewInitParamsBuild = new TalosContainerViewInitParams.Builder().packageName("bdmap.aide.yfPage").moudleName("BMNavTalosYFPage").keepLoading(false).stateListener(new b()).build();
        Bundle bundle = new Bundle();
        this.f28823o = C7080b.m37800b();
        bundle.putString("yuanfang_page", "serviceArea");
        bundle.putString("dayNightStyle", String.valueOf(this.f28823o ? 1 : 0));
        if (str != null) {
            bundle.putString("id", str);
        }
        EnumC7268i enumC7268i = EnumC7268i.TALOS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMHighwaySubscribeView", "createTalosView mIsCurDayStyle:" + this.f28823o + ", bundle:" + bundle);
        }
        BMTalosRootContainer bMTalosRootContainerCreateTalosContainer = TalosManager.getTalosContainerViewManager().createTalosContainer(this.f28207i.mo20781e(), talosContainerViewInitParamsBuild, bundle);
        C5959d.a aVarM29036a = new C5959d.a().m29036a("");
        C5978b c5978b = this.f28207i;
        c5978b.getClass();
        C5959d c5959dM29037a = aVarM29036a.m29035a(c5978b).m29037a();
        if (bMTalosRootContainerCreateTalosContainer == null) {
            return bMTalosRootContainerCreateTalosContainer;
        }
        bMTalosRootContainerCreateTalosContainer.setEventListener(c5959dM29037a);
        return bMTalosRootContainerCreateTalosContainer;
    }

    /* JADX INFO: renamed from: c */
    private final void m30217c(String str) {
        ViewParent parent;
        ViewGroup viewGroup = (ViewGroup) this.f34375b.findViewById(C4662R.id.navi_rg_highway_subscript_layout);
        this.f28819k = viewGroup;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(C4814h.m21694c());
        }
        ViewGroup viewGroup2 = this.f28819k;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(this);
        }
        if (this.f28820l == null) {
            this.f28820l = m30216b(str);
        }
        BMTalosRootContainer bMTalosRootContainer = this.f28820l;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.setOnClickListener(this);
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f28820l;
        if (bMTalosRootContainer2 != null && (parent = bMTalosRootContainer2.getParent()) != null) {
            ((ViewGroup) parent).removeView((View) this.f28820l);
        }
        ViewGroup viewGroup3 = this.f28819k;
        if (viewGroup3 != null) {
            viewGroup3.addView((View) this.f28820l, m30205U());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m30218d(String str) {
        if (str != null) {
            HashMap map = new HashMap();
            map.put("id", str);
            TalosEventUtil.sendEvent(this.f28820l, "rgsa_anchorService", map);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m30220R() {
        BMTalosRootContainer.OnEventListener eventListener;
        BMTalosRootContainer bMTalosRootContainer = this.f28820l;
        if (bMTalosRootContainer != null && (eventListener = bMTalosRootContainer.getEventListener()) != null) {
            ((C5959d) eventListener).m29032b();
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f28820l;
        if (bMTalosRootContainer2 != null) {
            bMTalosRootContainer2.destroy();
        }
        this.f28820l = null;
    }

    /* JADX INFO: renamed from: S */
    public final void m30221S() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMHighwaySubscribeView", "updateData-> isVisibility= " + mo23778f());
        }
        TalosEventUtil.sendEvent(this.f28820l, "rgsa_dataUpdate", (Map) null);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public boolean mo23858a(Bundle bundle) {
        String string;
        BMTalosRootContainer.OnEventListener eventListener;
        super.mo23858a(bundle);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMHighwaySubscribeView", "show()->");
        }
        C4338e.m19198E().m19219a(1);
        m30208X();
        if (bundle == null || (string = bundle.getString("id")) == null) {
            string = null;
        }
        if (this.f28819k == null) {
            m30217c(string);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        BMTalosRootContainer bMTalosRootContainer = this.f28820l;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.onResume(this.f28207i.mo20781e(), (ParamMap) null);
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f28820l;
        if (bMTalosRootContainer2 != null && (eventListener = bMTalosRootContainer2.getEventListener()) != null) {
            ((C5959d) eventListener).m29033c();
        }
        m30204T();
        ViewGroup viewGroup = this.f28819k;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        BMTalosRootContainer bMTalosRootContainer3 = this.f28820l;
        if (bMTalosRootContainer3 != null) {
            bMTalosRootContainer3.clearAnimation();
        }
        BMTalosRootContainer bMTalosRootContainer4 = this.f28820l;
        if (bMTalosRootContainer4 != null) {
            bMTalosRootContainer4.setVisibility(0);
        }
        if (!m37700N() && C7050b.m37613u()) {
            m30206V();
        }
        Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_IN, 0L, 300L);
        BMTalosRootContainer bMTalosRootContainer5 = this.f28820l;
        bMTalosRootContainer5.getClass();
        bMTalosRootContainer5.startAnimation(animationM39143a);
        m30209Y();
        C7424a.m39137c(new d(string));
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getClass();
        if (view.getId() == C4662R.id.navi_rg_highway_subscript_layout) {
            mo23851a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    public void onPause() {
        BMTalosRootContainer.OnEventListener eventListener;
        super.onPause();
        BMTalosRootContainer bMTalosRootContainer = this.f28820l;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.onPause((ParamMap) null);
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f28820l;
        if (bMTalosRootContainer2 == null || (eventListener = bMTalosRootContainer2.getEventListener()) == null) {
            return;
        }
        ((C5959d) eventListener).m29032b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    public void onResume() {
        BMTalosRootContainer.OnEventListener eventListener;
        super.onResume();
        BMTalosRootContainer bMTalosRootContainer = this.f28820l;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.onResume(this.f28207i.mo20781e(), (ParamMap) null);
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f28820l;
        if (bMTalosRootContainer2 == null || (eventListener = bMTalosRootContainer2.getEventListener()) == null) {
            return;
        }
        ((C5959d) eventListener).m29033c();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.view.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        this.f28819k = null;
        if (mo23778f()) {
            mo23858a((Bundle) null);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMHighwaySubscribeView", "updateStyle day:" + z10 + ", mIsCurDayStyle:" + this.f28823o);
        }
        if (this.f28823o == z10) {
            return;
        }
        this.f28823o = z10;
        HashMap map = new HashMap();
        map.put(StyleAttr.NAME_STYLE, new Integer(z10 ? 1 : 0));
        TalosEventUtil.sendEvent(this.f28820l, "com_onDayNightChange", map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30214a(ViewOnClickListenerC6187a viewOnClickListenerC6187a, ArrayList arrayList) {
        viewOnClickListenerC6187a.getClass();
        viewOnClickListenerC6187a.m30221S();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        BMTalosRootContainer.OnEventListener eventListener;
        super.mo23851a();
        m30215a0();
        BMTalosRootContainer bMTalosRootContainer = this.f28820l;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.onPause((ParamMap) null);
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f28820l;
        if (bMTalosRootContainer2 != null && (eventListener = bMTalosRootContainer2.getEventListener()) != null) {
            C5959d c5959d = (C5959d) eventListener;
            c5959d.m29032b();
            c5959d.m29031a();
        }
        if (this.f28819k == null || this.f28820l == null) {
            return;
        }
        Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_OUT, 0L, 300L);
        animationM39143a.setFillAfter(true);
        animationM39143a.setAnimationListener(new c());
        BMTalosRootContainer bMTalosRootContainer3 = this.f28820l;
        bMTalosRootContainer3.getClass();
        bMTalosRootContainer3.clearAnimation();
        BMTalosRootContainer bMTalosRootContainer4 = this.f28820l;
        bMTalosRootContainer4.getClass();
        bMTalosRootContainer4.startAnimation(animationM39143a);
        m30210Z();
    }

    /* JADX INFO: renamed from: a */
    private final Pair<Integer, Integer> m30211a(int i10, int i11) {
        int iM37607o;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMHighwaySubscribeView", "getLandContentViewLeftRight: " + i10 + ',' + i11);
        }
        if (i10 == 2) {
            iM37607o = C7050b.m37607o();
        } else if (i10 != 3) {
            i11 = C7050b.m37578a(false, m37701O());
            iM37607o = C7050b.m37578a(false, m37701O());
        } else {
            i11 = C7050b.m37598f();
            iM37607o = C7050b.m37607o() + i11;
        }
        if (C6854a.m35415c().m35423b()) {
            int statusBarHeight = ScreenUtil.getInstance().getStatusBarHeight(this.f28207i.mo20781e());
            iM37607o += statusBarHeight;
            if (i10 != 2) {
                i11 += statusBarHeight;
            }
        }
        return new Pair<>(Integer.valueOf(iM37607o), Integer.valueOf(i11));
    }
}
