package com.baidu.navisdk.pronavi.p154ui.multiRoute;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.data.C5442d;
import com.baidu.navisdk.pronavi.data.model.multiroute.C5472b;
import com.baidu.navisdk.pronavi.data.p138vm.C5612w;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiRoute3TabComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private ArrayList<C5442d> f28967s;

    /* JADX INFO: renamed from: t */
    private ArrayList<String> f28968t;

    /* JADX INFO: renamed from: u */
    private C5472b f28969u;

    /* JADX INFO: renamed from: v */
    private C5548c f28970v;

    /* JADX INFO: renamed from: w */
    private C6230b f28971w;

    /* JADX INFO: renamed from: x */
    private int f28972x;

    /* JADX INFO: renamed from: y */
    private final InterfaceC1017b0<ArrayList<C5442d>> f28973y;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multiRoute.MultiRoute3TabComponent$a */
    public static final class C6227a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f28975b;

        public C6227a(boolean z10) {
            this.f28975b = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) MultiRoute3TabComponent.this).f22318g, "multiTabAnimState onAnimationCancel");
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            animator.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) MultiRoute3TabComponent.this).f22318g, "multiTabAnimState onAnimationEnd");
            }
            MultiRoute3TabComponent.this.m30435f(this.f28975b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            animator.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) MultiRoute3TabComponent.this).f22318g, "multiTabAnimState onAnimationStart");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multiRoute.MultiRoute3TabComponent$b */
    public static final class C6228b extends AbstractC15528u implements InterfaceC16571p<Integer, C5442d, C20221e0> {
        public C6228b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m30439a(int i10, C5442d c5442d) {
            c5442d.getClass();
            if (C7086h.m37839a()) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) MultiRoute3TabComponent.this).f22318g, "onSwitchRoute, index:" + i10 + ", routeId:" + c5442d.m26268e() + ", mrsl:" + c5442d.m26269f());
            }
            if (MultiRoute3TabComponent.this.f28967s.size() <= MultiRoute3TabComponent.this.f28972x || !C15526s.m79938b(((C5442d) MultiRoute3TabComponent.this.f28967s.get(MultiRoute3TabComponent.this.f28972x)).m26268e(), c5442d.m26268e())) {
                C7411b.m39083r().m39089b("11.0.1.1633");
                if (BNRoutePlaner.getInstance().m20337a(c5442d.m26269f()) >= 0) {
                    int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
                    if (C6949t.m36781t().m36804j()) {
                        C6949t.m36781t().m36792a(((C5978b) ((Func) MultiRoute3TabComponent.this).f22320i).mo20774a(), selectRouteIdx, null);
                    }
                }
            }
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ C20221e0 invoke(Integer num, C5442d c5442d) {
            m30439a(num.intValue(), c5442d);
            return C20221e0.f100007a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiRoute3TabComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f28967s = new ArrayList<>();
        this.f28968t = new ArrayList<>();
        this.f28969u = (C5472b) c5978b.m25968b(C5472b.class);
        this.f28970v = (C5548c) c5978b.mo25969c(C5548c.class);
        this.f28973y = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.multiRoute.c
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                MultiRoute3TabComponent.m30422a(this.f28994a, (ArrayList) obj);
            }
        };
    }

    /* JADX INFO: renamed from: K */
    private final int m30408K() {
        return C7080b.m37805e(C4662R.dimen.nsdk_rg_eta_radius);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    private final int m30410L() {
        C5612w c5612w = (C5612w) ((C5978b) m21129l()).mo25969c(C5612w.class);
        if (c5612w == null || c5612w.m27363f() != 3) {
            return 0;
        }
        return C7080b.m37805e(C4662R.dimen.nsdk_rg_icar_tab_extra_margin_bottom_arc_road);
    }

    /* JADX INFO: renamed from: M */
    private final int m30411M() {
        return C7080b.m37805e(C4662R.dimen.nsdk_rg_multi_route_tab_top_shadow);
    }

    /* JADX INFO: renamed from: N */
    private final void m30413N() {
        ArrayList<String> arrayList = this.f28968t;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<C5442d> arrayList2 = this.f28967s;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        this.f28972x = 0;
        m30435f(false);
    }

    /* JADX INFO: renamed from: O */
    private final void m30415O() {
        if (mo27578J() && this.f28203q == 2) {
            C7080b.m37787a(this.f34645j, C4662R.drawable.nsdk_rg_icar_3tab_bg);
        } else {
            C7080b.m37787a(this.f34645j, C4662R.drawable.nsdk_navi_3tab_bg);
        }
    }

    /* JADX INFO: renamed from: P */
    private final void m30417P() {
        ViewGroup viewGroup = this.f34645j;
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = m30436g(this.f28203q);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.height = m30434f(this.f28203q);
        }
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
        if (!((C5978b) this.f22320i).m26182G() || ((C5978b) this.f22320i).m26186K()) {
            ViewGroup viewGroup2 = this.f34645j;
            if (viewGroup2 != null) {
                viewGroup2.setPadding(0, m30411M(), 0, m30408K());
            }
        } else {
            ViewGroup viewGroup3 = this.f34645j;
            if (viewGroup3 != null) {
                viewGroup3.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            }
        }
        m30415O();
        ViewGroup viewGroup4 = this.f34645j;
        if (viewGroup4 != null) {
            viewGroup4.requestLayout();
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30425a(ArrayList<C5442d> arrayList) {
        Object next;
        if (arrayList == null || arrayList.size() == 0) {
            m30413N();
            return;
        }
        int i10 = 0;
        boolean z10 = this.f28968t.size() != arrayList.size();
        String strM26268e = arrayList.get(0).m26268e();
        this.f28972x = 0;
        if (z10) {
            this.f28968t.clear();
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                this.f28968t.add(((C5442d) it.next()).m26268e());
            }
        }
        ArrayList<C5442d> arrayList2 = this.f28967s;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        for (String str : this.f28968t) {
            int i11 = i10 + 1;
            Iterator<T> it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!C15526s.m79938b(str, ((C5442d) next).m26268e()));
            C5442d c5442d = (C5442d) next;
            if (c5442d != null) {
                ArrayList<C5442d> arrayList3 = this.f28967s;
                (arrayList3 != null ? Boolean.valueOf(arrayList3.add(c5442d)) : null).getClass();
            }
            if (C15526s.m79938b(str, strM26268e)) {
                this.f28972x = i10;
            }
            i10 = i11;
        }
        if (this.f28967s.isEmpty() || this.f28967s.size() != arrayList.size()) {
            this.f28968t.clear();
            this.f28967s.clear();
            Iterator<T> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                this.f28968t.add(((C5442d) it3.next()).m26268e());
            }
            this.f28967s.addAll(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    /* JADX INFO: renamed from: b */
    public static final void m30428b(MultiRoute3TabComponent multiRoute3TabComponent, Boolean bool) {
        boolean z10;
        multiRoute3TabComponent.getClass();
        C5548c c5548c = multiRoute3TabComponent.f28970v;
        if (c5548c != null) {
            z10 = c5548c.m27098j();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(multiRoute3TabComponent.f22318g, "otherHideMultiTab change, hide:" + bool + ", isMultiRouteTabCanShow:" + z10);
        }
        m30424a(multiRoute3TabComponent, z10, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m30430c(MultiRoute3TabComponent multiRoute3TabComponent, Boolean bool) {
        ViewPropertyAnimator viewPropertyAnimatorM30433e;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        multiRoute3TabComponent.getClass();
        C5548c c5548c = multiRoute3TabComponent.f28970v;
        boolean z10 = c5548c != null && c5548c.m27098j();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(multiRoute3TabComponent.f22318g, "multiTabAnimState change, anim:" + bool + ", isMultiRouteTabShow:" + z10);
        }
        if (z10) {
            ViewGroup viewGroup = multiRoute3TabComponent.f34645j;
            if (viewGroup != null && (viewPropertyAnimatorAnimate = viewGroup.animate()) != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            ViewGroup viewGroup2 = multiRoute3TabComponent.f34645j;
            if (viewGroup2 != null && viewGroup2.getVisibility() != 0) {
                bool.getClass();
                if (bool.booleanValue()) {
                    multiRoute3TabComponent.m30435f(true);
                    ViewGroup viewGroup3 = multiRoute3TabComponent.f34645j;
                    if (viewGroup3 != null) {
                        viewGroup3.setAlpha(LlmConfig.TEMPERATURE_MIN);
                    }
                    ViewPropertyAnimator viewPropertyAnimatorM30433e2 = multiRoute3TabComponent.m30433e(true);
                    if (viewPropertyAnimatorM30433e2 != null) {
                        viewPropertyAnimatorM30433e2.start();
                    }
                }
            }
            ViewGroup viewGroup4 = multiRoute3TabComponent.f34645j;
            if (viewGroup4 == null || viewGroup4.getVisibility() != 0 || bool.booleanValue() || (viewPropertyAnimatorM30433e = multiRoute3TabComponent.m30433e(false)) == null) {
                return;
            }
            viewPropertyAnimatorM30433e.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m30432d(MultiRoute3TabComponent multiRoute3TabComponent, Boolean bool) {
        multiRoute3TabComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(multiRoute3TabComponent.f22318g, "multiRouteTab view state change: " + bool + ' ');
        }
        if (((C5978b) multiRoute3TabComponent.f22320i).m26186K()) {
            C6821q.m34723c().m34730b();
        }
    }

    /* JADX INFO: renamed from: e */
    private final ViewPropertyAnimator m30433e(boolean z10) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha = this.f34645j.animate().alpha(z10 ? 1.0f : LlmConfig.TEMPERATURE_MIN);
        viewPropertyAnimatorAlpha.getClass();
        viewPropertyAnimatorAlpha.setDuration(250L);
        viewPropertyAnimatorAlpha.setListener(new C6227a(z10));
        return viewPropertyAnimatorAlpha;
    }

    /* JADX INFO: renamed from: f */
    private final int m30434f(int i10) {
        int iM37589c = C7050b.m37589c(((C5978b) this.f22320i).m26186K(), ((C5978b) this.f22320i).m26182G());
        return (((C5978b) this.f22320i).m26182G() && i10 == 2) ? iM37589c : iM37589c + m30408K() + m30411M();
    }

    /* JADX INFO: renamed from: g */
    private final int m30436g(int i10) {
        int iM37805e;
        int iM35320m;
        if (i10 == 1) {
            iM37805e = C7080b.m37805e(C4662R.dimen.nsdk_rg_bottom_bar_new_eta_height) - m30408K();
            iM35320m = C6851a.m35113X1().m35320m();
        } else if (i10 != 2 || ((C5978b) this.f22320i).m26182G()) {
            iM37805e = C7080b.m37805e(C4662R.dimen.nsdk_rg_icar_multi_route_tab_margin_bottom) + m30410L();
            iM35320m = C6851a.m35113X1().m35320m();
        } else {
            iM37805e = C7080b.m37805e(C4662R.dimen.nsdk_rg_bottom_bar_new_eta_height_land) - m30408K();
            iM35320m = C6851a.m35113X1().m35320m();
        }
        return iM37805e + iM35320m;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: G */
    public void mo29080G() {
        super.mo29080G();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handlerReRouteComplete-----");
        }
        C5548c c5548c = this.f28970v;
        if (c5548c != null) {
            c5548c.m27100l();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: H */
    public void mo28738H() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handlerYawing-----");
        }
        C5548c c5548c = this.f28970v;
        if (c5548c != null) {
            c5548c.m27100l();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "MultiRoute3Tab";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bnav_3tab_container;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        C5612w c5612w;
        C4749c<Integer> c4749cM27365h;
        AbstractC1063x<Boolean> abstractC1063xM27093e;
        C1065y<Boolean> c1065yM27094f;
        C1065y<Boolean> c1065yM27097i;
        C1065y<Boolean> c1065yM27095g;
        C5548c c5548c = this.f28970v;
        if (c5548c != null && (c1065yM27095g = c5548c.m27095g()) != null) {
            c1065yM27095g.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.multiRoute.d
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    MultiRoute3TabComponent.m30420a(this.f28995a, (Boolean) obj);
                }
            });
        }
        C5548c c5548c2 = this.f28970v;
        if (c5548c2 != null && (c1065yM27097i = c5548c2.m27097i()) != null) {
            c1065yM27097i.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.multiRoute.e
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    MultiRoute3TabComponent.m30428b(this.f28996a, (Boolean) obj);
                }
            });
        }
        C5548c c5548c3 = this.f28970v;
        if (c5548c3 != null && (c1065yM27094f = c5548c3.m27094f()) != null) {
            c1065yM27094f.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.multiRoute.f
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    MultiRoute3TabComponent.m30430c(this.f28997a, (Boolean) obj);
                }
            });
        }
        C5548c c5548c4 = this.f28970v;
        if (c5548c4 != null && (abstractC1063xM27093e = c5548c4.m27093e()) != null) {
            abstractC1063xM27093e.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.multiRoute.g
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    MultiRoute3TabComponent.m30432d(this.f28998a, (Boolean) obj);
                }
            });
        }
        if (!mo27578J() || (c5612w = (C5612w) ((C5978b) m21129l()).mo25969c(C5612w.class)) == null || (c4749cM27365h = c5612w.m27365h()) == null) {
            return;
        }
        c4749cM27365h.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.multiRoute.h
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                MultiRoute3TabComponent.m30421a(this.f28999a, (Integer) obj);
            }
        });
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        ArrayList<C5442d> arrayList = this.f28967s;
        if (arrayList != null) {
            arrayList.clear();
        }
        C6230b c6230b = this.f28971w;
        if (c6230b != null) {
            c6230b.m30453a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m30435f(boolean z10) {
        ViewGroup viewGroup;
        if (z10 && (viewGroup = this.f34645j) != null) {
            viewGroup.setAlpha(1.0f);
        }
        ViewGroup viewGroup2 = this.f34645j;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(z10 ? 0 : 8);
        }
        C5548c c5548c = this.f28970v;
        if (c5548c != null) {
            c5548c.m27089b(z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30417P();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: d */
    public ViewGroup.LayoutParams mo30438d(int i10) {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        m30415O();
        C6230b c6230b = this.f28971w;
        if (c6230b != null) {
            c6230b.m30456a(z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public C6230b mo27505b(int i10, View view) {
        if (this.f28971w == null) {
            Context contextMo20774a = ((C5978b) this.f22320i).mo20774a();
            contextMo20774a.getClass();
            C6230b c6230b = new C6230b(contextMo20774a);
            this.f28971w = c6230b;
            c6230b.setMCurOrientation(i10);
            C6230b c6230b2 = this.f28971w;
            if (c6230b2 != null) {
                c6230b2.setTabItemSelectChangeListener(new C6228b());
            }
        }
        return this.f28971w;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        C5548c c5548c;
        super.mo26216c(str, str2, bundle);
        if (C15526s.m79938b(str, RGFSMTable.FsmState.NearbySearch)) {
            C5548c c5548c2 = this.f28970v;
            if (c5548c2 != null) {
                c5548c2.m27092d(false);
            }
        } else {
            C15526s.m79938b(str, RGFSMTable.FsmState.EnlargeRoadmap);
        }
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode == -502482441) {
                str2.equals(RGFSMTable.FsmState.North2D);
                return;
            }
            if (iHashCode == 64876837) {
                str2.equals(RGFSMTable.FsmState.Car3D);
                return;
            }
            if (iHashCode != 84718887) {
                if (iHashCode != 661670346) {
                    return;
                }
                str2.equals(RGFSMTable.FsmState.EnlargeRoadmap);
            } else if (str2.equals(RGFSMTable.FsmState.NearbySearch) && (c5548c = this.f28970v) != null) {
                c5548c.m27092d(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30422a(MultiRoute3TabComponent multiRoute3TabComponent, ArrayList arrayList) {
        C5548c c5548c;
        multiRoute3TabComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38106a(multiRoute3TabComponent.f22318g, "multiRouteTab data update", "3tab", arrayList);
            enumC7268i.m38106a(multiRoute3TabComponent.f22318g, "multiRouteTab old routeIds", "routeIds", multiRoute3TabComponent.f28968t);
        }
        if (arrayList != null && arrayList.size() != 0) {
            multiRoute3TabComponent.m30425a((ArrayList<C5442d>) arrayList);
            C6230b c6230b = multiRoute3TabComponent.f28971w;
            if (c6230b != null) {
                c6230b.m30455a(multiRoute3TabComponent.f28967s, multiRoute3TabComponent.f28972x);
            }
            C5548c c5548c2 = multiRoute3TabComponent.f28970v;
            if (c5548c2 == null || !c5548c2.m27098j() || (c5548c = multiRoute3TabComponent.f28970v) == null || c5548c.m27099k()) {
                return;
            }
            multiRoute3TabComponent.m30435f(true);
            return;
        }
        multiRoute3TabComponent.m30413N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30420a(MultiRoute3TabComponent multiRoute3TabComponent, Boolean bool) {
        multiRoute3TabComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(multiRoute3TabComponent.f22318g, "multiRouteTab new state is " + bool + ' ');
        }
        C5548c c5548c = multiRoute3TabComponent.f28970v;
        multiRoute3TabComponent.m30426a(c5548c != null && c5548c.m27098j(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30421a(MultiRoute3TabComponent multiRoute3TabComponent, Integer num) {
        multiRoute3TabComponent.getClass();
        multiRoute3TabComponent.m30417P();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m30424a(MultiRoute3TabComponent multiRoute3TabComponent, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        multiRoute3TabComponent.m30426a(z10, z11);
    }

    /* JADX INFO: renamed from: a */
    private final void m30426a(boolean z10, boolean z11) {
        C4750d<ArrayList<C5442d>> c4750dM26537b;
        C4750d<ArrayList<C5442d>> c4750dM26537b2;
        C4750d<ArrayList<C5442d>> c4750dM26537b3;
        C5472b c5472b = this.f28969u;
        if (z10) {
            ArrayList<C5442d> value = (c5472b == null || (c4750dM26537b3 = c5472b.m26537b()) == null) ? null : c4750dM26537b3.getValue();
            if (value != null && value.size() != 0) {
                m30425a(value);
                C6230b c6230b = this.f28971w;
                if (c6230b != null) {
                    c6230b.m30455a(this.f28967s, this.f28972x);
                }
                m30435f(true);
            } else {
                m30413N();
            }
            C5472b c5472b2 = this.f28969u;
            if (c5472b2 == null || (c4750dM26537b2 = c5472b2.m26537b()) == null) {
                return;
            }
            c4750dM26537b2.observe(this, this.f28973y);
            return;
        }
        if (c5472b != null && (c4750dM26537b = c5472b.m26537b()) != null) {
            c4750dM26537b.removeObserver(this.f28973y);
        }
        m30435f(false);
        if (z11) {
            ArrayList<String> arrayList = this.f28968t;
            if (arrayList != null) {
                arrayList.clear();
            }
            ArrayList<C5442d> arrayList2 = this.f28967s;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0040  */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        ViewGroup viewGroup;
        C4750d<ArrayList<C5442d>> c4750dM26537b;
        super.mo27504a(configuration);
        C5548c c5548c = this.f28970v;
        if (c5548c != null) {
            if (c5548c.m27099k()) {
                C5472b c5472b = this.f28969u;
                ArrayList<C5442d> value = (c5472b == null || (c4750dM26537b = c5472b.m26537b()) == null) ? null : c4750dM26537b.getValue();
                ViewGroup viewGroup2 = this.f34645j;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility((value != null ? value.size() : 0) > 0 ? 0 : 8);
                }
            } else {
                viewGroup = this.f34645j;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
            }
        } else {
            viewGroup = this.f34645j;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }
        C6230b c6230b = this.f28971w;
        if (c6230b != null) {
            c6230b.m30454a(this.f28203q);
        }
        m30417P();
    }
}
