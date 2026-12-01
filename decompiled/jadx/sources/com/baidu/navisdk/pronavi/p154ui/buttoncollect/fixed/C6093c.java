package com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.navisdk.p159ui.widget.expandlayout.IExpandItemOnClickListener;
import com.baidu.navisdk.p159ui.widget.expandlayout.IExpandLayoutChangeListener;
import com.baidu.navisdk.p159ui.widget.expandlayout.IExpandLayoutStatusCallback;
import com.baidu.navisdk.pronavi.data.p138vm.C5568o;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.p154ui.base.C5977a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6085b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.multimapswitch.C6111a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.multimapswitch.RGMultiMapSwitchView;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.naviplay.C6117a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.naviplay.RGNaviPlayView;
import com.baidu.navisdk.pronavi.p154ui.naviplay.C6250a;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.AbstractC5951d;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p057b.C3582i;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.C20232n;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6093c extends C5977a implements IExpandItemOnClickListener, IExpandLayoutStatusCallback, IExpandLayoutChangeListener, RGNaviPlayView.InterfaceC6116b, RGMultiMapSwitchView.InterfaceC6110b {

    /* JADX INFO: renamed from: j */
    private BNExpandConstraintLayout f28546j;

    /* JADX INFO: renamed from: k */
    private C6091a f28547k;

    /* JADX INFO: renamed from: l */
    private RGNaviPlayView f28548l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC20227i f28549m;

    /* JADX INFO: renamed from: n */
    private RGMultiMapSwitchView f28550n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC20227i f28551o;

    /* JADX INFO: renamed from: p */
    private InterfaceC5953a f28552p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC20227i f28553q;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.c$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C6250a> {

        /* JADX INFO: renamed from: a */
        public static final b f28554a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C6250a invoke() {
            return new C6250a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.c$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<Runnable> {
        public c() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m29800a(C6093c c6093c) {
            c6093c.getClass();
            RGMultiMapSwitchView rGMultiMapSwitchView = c6093c.f28550n;
            if (rGMultiMapSwitchView == null || rGMultiMapSwitchView.getVisibility() != 0) {
                return;
            }
            c6093c.m29755Z();
        }

        @Override // no.InterfaceC16556a
        public final Runnable invoke() {
            final C6093c c6093c = C6093c.this;
            return new Runnable() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.q
                @Override // java.lang.Runnable
                public final void run() {
                    C6093c.c.m29800a(c6093c);
                }
            };
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.c$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<Runnable> {
        public d() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m29802a(C6093c c6093c) {
            c6093c.getClass();
            RGNaviPlayView rGNaviPlayView = c6093c.f28548l;
            if (rGNaviPlayView == null || rGNaviPlayView.getVisibility() != 0) {
                return;
            }
            c6093c.m29766a0();
        }

        @Override // no.InterfaceC16556a
        public final Runnable invoke() {
            final C6093c c6093c = C6093c.this;
            return new Runnable() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.r
                @Override // java.lang.Runnable
                public final void run() {
                    C6093c.d.m29802a(c6093c);
                }
            };
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.c$e */
    public static final class e extends AbstractC5950c {
        public e(Integer[] numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return "FixedBtnCollectView";
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
            C6093c.this.m29753X();
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
        }

        @Override // com.baidu.navisdk.pronavi.style.AbstractC5950c
        /* JADX INFO: renamed from: e */
        public boolean mo29000e() {
            return true;
        }

        @Override // com.baidu.navisdk.pronavi.style.AbstractC5950c
        /* JADX INFO: renamed from: f */
        public boolean mo29001f(String str, HashMap<String, ? super AbstractC5951d> map) {
            AbstractC5951d.d dVarM28988b;
            map.getClass();
            int iM28966a = AbstractC5950c.m28966a(this, "RGFixedBtnTitleColor", map, 0, 4, null);
            BNExpandConstraintLayout bNExpandConstraintLayout = C6093c.this.f28546j;
            if (bNExpandConstraintLayout != null) {
                AbstractC5951d.d dVarM28988b2 = m28988b("RGTopDynamicBg", map);
                AbstractC5951d.d dVarM28988b3 = m28988b("RGBottomFixedBg", map);
                if (dVarM28988b2 != null && dVarM28988b3 != null) {
                    bNExpandConstraintLayout.setDynamicLayoutBg(dVarM28988b2.m29011a());
                    bNExpandConstraintLayout.setBottomFixedLayoutBg(dVarM28988b3.m29011a());
                }
                bNExpandConstraintLayout.setFixedViewIcon(m28996d("RGDynamicHeadViewIcon", map));
            }
            int iM28996d = m28996d("RGFixedBtnRefreshIc", map);
            int iM28996d2 = m28996d("RGFixedBtnNPPlayIc", map);
            int iM28996d3 = m28996d("RGFixedBtnNPWarningIc", map);
            int iM28966a2 = AbstractC5950c.m28966a(this, "RGFixedBtnUgcIcTintColor", map, 0, 4, null);
            C6092b c6092b = (C6092b) ((C5977a) C6093c.this).f28207i.mo25969c(C6092b.class);
            if (c6092b != null) {
                c6092b.m29722a(iM28966a, JarUtils.getResources().getColor(iM28966a2));
                c6092b.m29727a("refresh", iM28966a, iM28996d);
                c6092b.m29723a(iM28966a, iM28996d2, iM28996d3);
                c6092b.m29742k();
            }
            RGNaviPlayView rGNaviPlayView = C6093c.this.f28548l;
            if (rGNaviPlayView == null || (dVarM28988b = m28988b("RGFixedNaviPlayBg", map)) == null) {
                return true;
            }
            C7080b.m37787a(rGNaviPlayView, dVarM28988b.m29011a());
            return true;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6093c(C5978b c5978b, ViewGroup viewGroup) {
        super(c5978b, viewGroup);
        c5978b.getClass();
        EnumC20229k enumC20229k = EnumC20229k.NONE;
        this.f28549m = C20228j.m95604b(enumC20229k, new d());
        this.f28551o = C20228j.m95604b(enumC20229k, new c());
        this.f28553q = C20228j.m95603a(b.f28554a);
    }

    /* JADX INFO: renamed from: T */
    private final C6250a m29749T() {
        return (C6250a) this.f28553q.getValue();
    }

    /* JADX INFO: renamed from: U */
    private final Runnable m29750U() {
        return (Runnable) this.f28551o.getValue();
    }

    /* JADX INFO: renamed from: V */
    private final Runnable m29751V() {
        return (Runnable) this.f28549m.getValue();
    }

    /* JADX INFO: renamed from: W */
    private final void m29752W() {
        if (this.f28552p == null) {
            e eVar = new e(new Integer[0]);
            this.f28552p = eVar;
            C5952e.f28160a.m29024a("FixedBtnCollectView", eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final void m29753X() {
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28546j;
        if (bNExpandConstraintLayout != null) {
            bNExpandConstraintLayout.setDynamicLayoutBg(C4662R.drawable.bnav_rg_btn_new_transparency_bg);
            bNExpandConstraintLayout.setBottomFixedLayoutBg(C4662R.drawable.bnav_rg_btn_new_opaque_bg);
            bNExpandConstraintLayout.setFixedViewIcon(m29756a(this.f34379f, bNExpandConstraintLayout.getCurState()));
        }
        RGNaviPlayView rGNaviPlayView = this.f28548l;
        if (rGNaviPlayView != null) {
            C7080b.m37787a(rGNaviPlayView, C4662R.drawable.bnav_rg_btn_new_transparency_bg);
        }
        RGMultiMapSwitchView rGMultiMapSwitchView = this.f28550n;
        if (rGMultiMapSwitchView != null) {
            C7080b.m37787a(rGMultiMapSwitchView, C4662R.drawable.bnav_rg_btn_new_transparency_bg);
        }
        C6092b c6092b = (C6092b) this.f28207i.mo25969c(C6092b.class);
        if (c6092b != null) {
            c6092b.m29743l();
        }
    }

    /* JADX INFO: renamed from: Y */
    private final void m29754Y() {
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28546j;
        if (bNExpandConstraintLayout != null) {
            bNExpandConstraintLayout.setFixedViewIcon(m29756a(this.f34379f, bNExpandConstraintLayout.getCurState()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public final void m29755Z() {
        RGMultiMapSwitchView rGMultiMapSwitchView = this.f28550n;
        if (rGMultiMapSwitchView != null) {
            ViewGroup.LayoutParams layoutParams = rGMultiMapSwitchView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            Rect layoutBgShadow = rGMultiMapSwitchView.getLayoutBgShadow();
            BNExpandConstraintLayout bNExpandConstraintLayout = this.f28546j;
            Rect bottomFixedLyBgPaddingRect = bNExpandConstraintLayout != null ? bNExpandConstraintLayout.getBottomFixedLyBgPaddingRect() : null;
            RGMultiMapSwitchView rGMultiMapSwitchView2 = this.f28550n;
            if (rGMultiMapSwitchView2 == null || rGMultiMapSwitchView2.getOrientation() != 0) {
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = 0;
                }
                if (marginLayoutParams != null) {
                    BNExpandConstraintLayout bNExpandConstraintLayout2 = this.f28546j;
                    marginLayoutParams.leftMargin = (bNExpandConstraintLayout2 != null ? bNExpandConstraintLayout2.getFixedViewLeftMargin("switch", this.f34379f) : 0) - (bottomFixedLyBgPaddingRect != null ? bottomFixedLyBgPaddingRect.right : 0);
                }
            } else {
                if (marginLayoutParams != null) {
                    BNExpandConstraintLayout bNExpandConstraintLayout3 = this.f28546j;
                    marginLayoutParams.bottomMargin = (bNExpandConstraintLayout3 != null ? bNExpandConstraintLayout3.getFixedViewBottomMargin("switch", this.f34379f) : 0) - (bottomFixedLyBgPaddingRect != null ? bottomFixedLyBgPaddingRect.top : 0);
                }
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = -layoutBgShadow.left;
                }
            }
            rGMultiMapSwitchView.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final void m29766a0() {
        RGNaviPlayView rGNaviPlayView = this.f28548l;
        if (rGNaviPlayView != null) {
            ViewGroup.LayoutParams layoutParams = rGNaviPlayView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            Rect layoutBgShadow = rGNaviPlayView.getLayoutBgShadow();
            RGNaviPlayView rGNaviPlayView2 = this.f28548l;
            if (rGNaviPlayView2 == null || rGNaviPlayView2.getOrientation() != 0) {
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = 0;
                }
                if (marginLayoutParams != null) {
                    BNExpandConstraintLayout bNExpandConstraintLayout = this.f28546j;
                    marginLayoutParams.leftMargin = bNExpandConstraintLayout != null ? bNExpandConstraintLayout.getViewXForParentView("naviPlay", this.f34379f) : 0;
                }
            } else {
                if (marginLayoutParams != null) {
                    BNExpandConstraintLayout bNExpandConstraintLayout2 = this.f28546j;
                    marginLayoutParams.topMargin = bNExpandConstraintLayout2 != null ? bNExpandConstraintLayout2.getViewYForParentView("naviPlay") : 0;
                }
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = -layoutBgShadow.left;
                }
            }
            rGNaviPlayView.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m29774c(C6093c c6093c, ArrayList arrayList) {
        c6093c.getClass();
        RGMultiMapSwitchView rGMultiMapSwitchView = c6093c.f28550n;
        if (rGMultiMapSwitchView != null) {
            arrayList.getClass();
            rGMultiMapSwitchView.m29814a((ArrayList<C6083a>) arrayList, c6093c.f34379f);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m29777f(int i10) {
        RGNaviPlayView rGNaviPlayView = this.f28548l;
        ViewGroup.LayoutParams layoutParams = rGNaviPlayView != null ? rGNaviPlayView.getLayoutParams() : null;
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) layoutParams;
        if (i10 == 1) {
            c0718b.f3371k = -1;
            c0718b.f3389t = -1;
            int i11 = C4662R.id.bnav_btn_collect_fixed_layout;
            c0718b.f3387s = i11;
            c0718b.f3367i = i11;
        } else if (i10 == 2) {
            int i12 = C4662R.id.bnav_btn_collect_fixed_layout;
            c0718b.f3371k = i12;
            c0718b.f3389t = i12;
            c0718b.f3387s = -1;
            c0718b.f3367i = -1;
        }
        RGNaviPlayView rGNaviPlayView2 = this.f28548l;
        if (rGNaviPlayView2 == null) {
            return;
        }
        rGNaviPlayView2.setLayoutParams(c0718b);
    }

    /* JADX INFO: renamed from: g */
    private final void m29779g(int i10) {
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28546j;
        bNExpandConstraintLayout.getClass();
        ViewGroup.LayoutParams layoutParams = bNExpandConstraintLayout.getLayoutParams();
        if (i10 == 2) {
            layoutParams.width = -2;
            layoutParams.height = this.f28207i.m26182G() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_land_btn_size) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_btn_land_height);
        } else {
            layoutParams.width = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_btn_port_width);
            layoutParams.height = -2;
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m29781h(int i10) {
        RGMultiMapSwitchView rGMultiMapSwitchView = this.f28550n;
        rGMultiMapSwitchView.getClass();
        ViewGroup.LayoutParams layoutParams = rGMultiMapSwitchView.getLayoutParams();
        if (i10 == 2) {
            layoutParams.width = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_collect_multi_btn_land_width);
            layoutParams.height = -2;
        } else {
            layoutParams.width = -2;
            layoutParams.height = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_collect_multi_btn_port_height);
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m29782i(int i10) {
        if (this.f28546j == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "setNaviPlayViewVisible: " + i10);
        }
        RGMultiMapSwitchView rGMultiMapSwitchView = this.f28550n;
        if (rGMultiMapSwitchView != null) {
            if (rGMultiMapSwitchView.getVisibility() != i10) {
                rGMultiMapSwitchView.setVisibility(i10);
                C6085b c6085b = (C6085b) this.f28207i.mo25969c(C6085b.class);
                if (c6085b != null) {
                    c6085b.m29644a(i10 == 0, this.f34379f);
                }
            }
            if (i10 == 0) {
                m29755Z();
            }
        }
        int i11 = this.f34379f;
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28546j;
        bNExpandConstraintLayout.getClass();
        m29758a(i11, bNExpandConstraintLayout.isOpen());
    }

    /* JADX INFO: renamed from: j */
    private final void m29784j(int i10) {
        RGNaviPlayView rGNaviPlayView = this.f28548l;
        rGNaviPlayView.getClass();
        ViewGroup.LayoutParams layoutParams = rGNaviPlayView.getLayoutParams();
        if (i10 == 2) {
            layoutParams.width = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_collect_multi_btn_land_width);
            layoutParams.height = -2;
        } else {
            layoutParams.width = -2;
            layoutParams.height = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_collect_multi_btn_port_height);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m29786k(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "setNaviPlayViewVisible: " + i10);
        }
        RGNaviPlayView rGNaviPlayView = this.f28548l;
        if (rGNaviPlayView != null) {
            if (rGNaviPlayView.getVisibility() != i10) {
                rGNaviPlayView.setVisibility(i10);
            }
            if (i10 == 0) {
                m29766a0();
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public final View m29793R() {
        return this.f28546j;
    }

    /* JADX INFO: renamed from: S */
    public final void m29794S() {
    }

    /* JADX INFO: renamed from: a */
    public final View m29795a(Context context, ViewGroup viewGroup, int i10) {
        context.getClass();
        viewGroup.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "onCreateView: " + this.f34379f + "->" + i10);
        }
        this.f34379f = i10;
        C5978b c5978b = this.f28207i;
        c5978b.getClass();
        this.f28547k = new C6091a(c5978b);
        View viewM37783a = C7080b.m37783a(context, C4662R.layout.bnav_layout_rg_fixed_btn_collect, viewGroup, false);
        BNExpandConstraintLayout bNExpandConstraintLayout = (BNExpandConstraintLayout) viewM37783a.findViewById(C4662R.id.bnav_btn_collect_fixed_layout);
        this.f28546j = bNExpandConstraintLayout;
        if (bNExpandConstraintLayout != null) {
            bNExpandConstraintLayout.setDynamicReverse(true);
        }
        m29779g(i10);
        BNExpandConstraintLayout bNExpandConstraintLayout2 = this.f28546j;
        if (bNExpandConstraintLayout2 != null) {
            bNExpandConstraintLayout2.setMType(i10 != 1 ? 1 : 0);
            bNExpandConstraintLayout2.initView(i10);
            BNExpandConstraintLayout bNExpandConstraintLayout3 = this.f28546j;
            bNExpandConstraintLayout2.updateMoveMargin(bNExpandConstraintLayout3 != null ? bNExpandConstraintLayout3.getMoveDownMargin() : 0);
            bNExpandConstraintLayout2.setOnClickItemListener(this);
            bNExpandConstraintLayout2.attachAdapter(this.f28547k, i10);
            bNExpandConstraintLayout2.setStatusChangeCallback(this);
            bNExpandConstraintLayout2.setLayoutChangeCallback(this);
        }
        RGNaviPlayView rGNaviPlayView = (RGNaviPlayView) viewM37783a.findViewById(C4662R.id.bnav_btn_collect_fixed_navi_play);
        this.f28548l = rGNaviPlayView;
        if (rGNaviPlayView != null) {
            rGNaviPlayView.setOnClickListener(this);
        }
        RGNaviPlayView rGNaviPlayView2 = this.f28548l;
        if (rGNaviPlayView2 != null) {
            rGNaviPlayView2.setOrientation(i10 == 1 ? 0 : 1);
        }
        m29784j(i10);
        m29777f(i10);
        RGMultiMapSwitchView rGMultiMapSwitchView = (RGMultiMapSwitchView) viewM37783a.findViewById(C4662R.id.bnav_btn_collect_fixed_switch_navi_play);
        this.f28550n = rGMultiMapSwitchView;
        if (rGMultiMapSwitchView != null) {
            rGMultiMapSwitchView.setOnClickListener(this);
        }
        RGMultiMapSwitchView rGMultiMapSwitchView2 = this.f28550n;
        if (rGMultiMapSwitchView2 != null) {
            rGMultiMapSwitchView2.setOrientation(i10 == 1 ? 0 : 1);
        }
        m29781h(i10);
        m29759a(this, i10, false, 2, null);
        m29752W();
        return viewM37783a;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.multimapswitch.RGMultiMapSwitchView.InterfaceC6110b
    /* JADX INFO: renamed from: b */
    public void mo29798b(C6083a c6083a, View view) {
        C6111a c6111a;
        C5568o c5568o;
        C6092b c6092b;
        c6083a.getClass();
        view.getClass();
        String string = c6083a.m29605i().toString();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "onClickMultiMapSwitchBtn: " + c6083a + ", " + string);
        }
        C5978b c5978b = this.f28207i;
        if (c5978b != null && (c6092b = (C6092b) c5978b.mo25969c(C6092b.class)) != null) {
            c6092b.m29744m();
            c6092b.m29721a(8);
        }
        C5978b c5978b2 = this.f28207i;
        if (c5978b2 != null && (c5568o = (C5568o) c5978b2.mo25969c(C5568o.class)) != null) {
            C5568o.m27112a(c5568o, EnumC5850a.valueOf(string), false, 2, null);
        }
        C5978b c5978b3 = this.f28207i;
        if (c5978b3 == null || (c6111a = (C6111a) c5978b3.mo25969c(C6111a.class)) == null) {
            return;
        }
        c6111a.m29820a(EnumC5850a.valueOf(string));
    }

    /* JADX INFO: renamed from: e */
    public final void m29799e(int i10) {
        C6092b c6092b;
        C6111a c6111a;
        AbstractC1063x<ArrayList<C6083a>> abstractC1063xM29821d;
        C6117a c6117a;
        AbstractC1063x<ArrayList<C6083a>> abstractC1063xM29845d;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "onOrientationChange: " + this.f34379f + "->" + i10);
        }
        this.f34379f = i10;
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28546j;
        if (bNExpandConstraintLayout != null) {
            m29779g(i10);
            bNExpandConstraintLayout.onOrientationChange(i10);
            bNExpandConstraintLayout.requestLayout();
        }
        RGNaviPlayView rGNaviPlayView = this.f28548l;
        ArrayList<C6083a> value = null;
        if (rGNaviPlayView != null) {
            rGNaviPlayView.setOrientation(i10 == 1 ? 0 : 1);
            m29784j(i10);
            m29777f(i10);
            rGNaviPlayView.m29832b(i10);
            C5978b c5978b = this.f28207i;
            ArrayList<C6083a> value2 = (c5978b == null || (c6117a = (C6117a) c5978b.mo25969c(C6117a.class)) == null || (abstractC1063xM29845d = c6117a.m29845d()) == null) ? null : abstractC1063xM29845d.getValue();
            value2.getClass();
            rGNaviPlayView.m29831a(value2, i10);
            if (rGNaviPlayView.getVisibility() == 0) {
                rGNaviPlayView.removeCallbacks(m29751V());
                rGNaviPlayView.post(m29751V());
            }
            rGNaviPlayView.requestLayout();
        }
        RGMultiMapSwitchView rGMultiMapSwitchView = this.f28550n;
        if (rGMultiMapSwitchView != null) {
            rGMultiMapSwitchView.setOrientation(i10 == 1 ? 0 : 1);
            m29781h(i10);
            m29759a(this, i10, false, 2, null);
            rGMultiMapSwitchView.m29813a(i10);
            C5978b c5978b2 = this.f28207i;
            if (c5978b2 != null && (c6111a = (C6111a) c5978b2.mo25969c(C6111a.class)) != null && (abstractC1063xM29821d = c6111a.m29821d()) != null) {
                value = abstractC1063xM29821d.getValue();
            }
            if (value != null) {
                rGMultiMapSwitchView.m29814a(value, i10);
            }
            if (rGMultiMapSwitchView.getVisibility() == 0) {
                rGMultiMapSwitchView.removeCallbacks(m29750U());
                rGMultiMapSwitchView.post(m29750U());
            }
            rGMultiMapSwitchView.requestLayout();
        }
        C5978b c5978b3 = this.f28207i;
        if (c5978b3 == null || (c6092b = (C6092b) c5978b3.mo25969c(C6092b.class)) == null) {
            return;
        }
        c6092b.m29721a(8);
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandLayoutStatusCallback
    public void onAnimStart4StatusChange(BNExpandConstraintLayout.State state) {
        C5978b c5978b;
        C6092b c6092b;
        state.getClass();
        if (state == BNExpandConstraintLayout.State.CLOSE && (c5978b = this.f28207i) != null && (c6092b = (C6092b) c5978b.mo25969c(C6092b.class)) != null) {
            c6092b.m29731b(8);
        }
        C7411b.m39083r().mo21702a("35.0.1.1425", state == BNExpandConstraintLayout.State.OPEN ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandItemOnClickListener
    public void onClickBottomFixedItem(String str, View view) {
        view.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "onClickBottomFixedItem: " + str);
        }
        C6092b c6092b = (C6092b) this.f28207i.mo25969c(C6092b.class);
        if (c6092b != null) {
            c6092b.m29728a(str, view);
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandItemOnClickListener
    public void onClickDynamicItem(String str, View view) {
        view.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "onClickDynamicItem: " + str);
        }
        C6092b c6092b = (C6092b) this.f28207i.mo25969c(C6092b.class);
        if (c6092b != null) {
            c6092b.m29732b(str, view);
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandItemOnClickListener
    public boolean onClickTopFixedItem(View view) {
        view.getClass();
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28546j;
        if (bNExpandConstraintLayout == null) {
            return false;
        }
        if (bNExpandConstraintLayout.isOpen()) {
            BNExpandConstraintLayout.close$default(bNExpandConstraintLayout, false, 1, null);
            C7411b.m39083r().m39086a("35.0.1.1426", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "1");
        } else {
            BNExpandConstraintLayout.open$default(bNExpandConstraintLayout, false, 1, null);
            C7411b.m39083r().m39086a("35.0.1.1426", "1", "1");
        }
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandLayoutChangeListener
    public void onDynamicLayoutChange() {
        RGNaviPlayView rGNaviPlayView = this.f28548l;
        if (rGNaviPlayView != null) {
            if (rGNaviPlayView.getVisibility() != 0) {
                rGNaviPlayView = null;
            }
            if (rGNaviPlayView != null) {
                rGNaviPlayView.removeCallbacks(m29751V());
                rGNaviPlayView.post(m29751V());
                rGNaviPlayView.removeCallbacks(m29750U());
                rGNaviPlayView.post(m29750U());
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandLayoutStatusCallback
    public void onFlingStatusChange(BNExpandConstraintLayout.State state) {
        state.getClass();
        if (state == BNExpandConstraintLayout.State.OPEN) {
            C7411b.m39083r().m39086a("35.0.1.1426", "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        } else {
            C7411b.m39083r().m39086a("35.0.1.1426", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandLayoutStatusCallback
    public void onStatusChange(BNExpandConstraintLayout.State state) {
        state.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "onStatusChange: " + state);
        }
        C6092b c6092b = (C6092b) this.f28207i.mo25969c(C6092b.class);
        if (c6092b != null) {
            c6092b.m29733b(state == BNExpandConstraintLayout.State.OPEN);
            c6092b.m29726a(state);
        }
        C6085b c6085b = (C6085b) this.f28207i.mo25969c(C6085b.class);
        if (c6085b != null) {
            c6085b.m29653e(state == BNExpandConstraintLayout.State.OPEN);
        }
        BNExpandConstraintLayout.State state2 = BNExpandConstraintLayout.State.CLOSE;
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28546j;
        if (state == state2) {
            if (bNExpandConstraintLayout != null) {
                bNExpandConstraintLayout.setFixedViewIcon(m29756a(this.f34379f, state));
            }
        } else if (bNExpandConstraintLayout != null) {
            bNExpandConstraintLayout.setFixedViewIcon(m29756a(this.f34379f, state));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m29770b(C6093c c6093c, C20232n c20232n) {
        c6093c.getClass();
        c20232n.getClass();
        c6093c.m29772b((C20232n<Boolean, Boolean>) c20232n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m29768b(C6093c c6093c, Integer num) {
        c6093c.getClass();
        num.getClass();
        c6093c.m29782i(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m29769b(C6093c c6093c, ArrayList arrayList) {
        c6093c.getClass();
        RGNaviPlayView rGNaviPlayView = c6093c.f28548l;
        if (rGNaviPlayView != null) {
            rGNaviPlayView.m29831a((ArrayList<C6083a>) arrayList, c6093c.f34379f);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m29771b(ArrayList<C6083a> arrayList) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "handleDynamicBtnList: " + arrayList);
        }
        C6091a c6091a = this.f28547k;
        if (c6091a != null) {
            c6091a.m29693b(arrayList);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m29772b(C20232n<Boolean, Boolean> c20232n) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "updateLayoutState: " + c20232n);
        }
        boolean zBooleanValue = c20232n.m95608c().booleanValue();
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28546j;
        if (zBooleanValue) {
            if (bNExpandConstraintLayout != null) {
                bNExpandConstraintLayout.open(c20232n.m95609d().booleanValue());
            }
        } else if (bNExpandConstraintLayout != null) {
            bNExpandConstraintLayout.close(c20232n.m95609d().booleanValue());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29796a(LifecycleOwner lifecycleOwner) {
        C6111a c6111a;
        AbstractC1063x<ArrayList<C6083a>> abstractC1063xM29821d;
        C6117a c6117a;
        AbstractC1063x<ArrayList<C6083a>> abstractC1063xM29845d;
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28546j;
        if (bNExpandConstraintLayout != null) {
            bNExpandConstraintLayout.setLifecycleOwner(lifecycleOwner);
        }
        C5978b c5978b = this.f28207i;
        C6092b c6092b = c5978b != null ? (C6092b) c5978b.mo25969c(C6092b.class) : null;
        if (c6092b != null) {
            final C6092b c6092b2 = lifecycleOwner != null ? c6092b : null;
            if (c6092b2 != null) {
                AbstractC1063x<ArrayList<C6083a>> abstractC1063xM29735d = c6092b2.m29735d();
                lifecycleOwner.getClass();
                abstractC1063xM29735d.observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.i
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C6093c.m29760a(this.f28563a, c6092b2, (ArrayList) obj);
                    }
                });
                c6092b2.m29737f().observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.j
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C6093c.m29762a(this.f28565a, (ArrayList) obj);
                    }
                });
                c6092b2.m29738g().observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.k
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C6093c.m29763a(this.f28566a, (C20232n) obj);
                    }
                });
                c6092b2.m29741j().observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.l
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C6093c.m29770b(this.f28567a, (C20232n) obj);
                    }
                });
                c6092b2.m29740i().observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.m
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C6093c.m29761a(this.f28568a, (Integer) obj);
                    }
                });
                c6092b2.m29739h().observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.n
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C6093c.m29768b(this.f28569a, (Integer) obj);
                    }
                });
                c6092b2.m29725a(this.f28207i, lifecycleOwner);
            }
        }
        if (lifecycleOwner != null) {
            C5978b c5978b2 = this.f28207i;
            if (c5978b2 != null && (c6117a = (C6117a) c5978b2.mo25969c(C6117a.class)) != null && (abstractC1063xM29845d = c6117a.m29845d()) != null) {
                abstractC1063xM29845d.observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.o
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C6093c.m29769b(this.f28570a, (ArrayList) obj);
                    }
                });
            }
            C5978b c5978b3 = this.f28207i;
            if (c5978b3 == null || (c6111a = (C6111a) c5978b3.mo25969c(C6111a.class)) == null || (abstractC1063xM29821d = c6111a.m29821d()) == null) {
                return;
            }
            abstractC1063xM29821d.observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.p
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C6093c.m29774c(this.f28571a, (ArrayList) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29760a(C6093c c6093c, C6092b c6092b, ArrayList arrayList) {
        c6093c.getClass();
        c6092b.getClass();
        arrayList.getClass();
        c6093c.m29764a((ArrayList<C6083a>) arrayList);
        c6092b.m29740i().setValue(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29762a(C6093c c6093c, ArrayList arrayList) {
        c6093c.getClass();
        arrayList.getClass();
        c6093c.m29771b((ArrayList<C6083a>) arrayList);
        if (c6093c.f34379f == 2) {
            c6093c.m29754Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29763a(C6093c c6093c, C20232n c20232n) {
        c6093c.getClass();
        c20232n.getClass();
        c6093c.m29765a((C20232n<C6083a, Integer>) c20232n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29761a(C6093c c6093c, Integer num) {
        c6093c.getClass();
        num.getClass();
        c6093c.m29786k(num.intValue());
    }

    /* JADX INFO: renamed from: a */
    private final void m29764a(ArrayList<C6083a> arrayList) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "handleBottomFixedBtn: " + arrayList);
        }
        C6091a c6091a = this.f28547k;
        if (c6091a != null) {
            c6091a.m29691a(arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m29765a(C20232n<C6083a, Integer> c20232n) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "updateDynamicBtn: " + c20232n);
        }
        C6091a c6091a = this.f28547k;
        if (c6091a != null) {
            c6091a.m29692a(c20232n);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29759a(C6093c c6093c, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        c6093c.m29758a(i10, z10);
    }

    /* JADX INFO: renamed from: a */
    private final void m29758a(int i10, boolean z10) {
        RGMultiMapSwitchView rGMultiMapSwitchView = this.f28550n;
        ViewGroup.LayoutParams layoutParams = rGMultiMapSwitchView != null ? rGMultiMapSwitchView.getLayoutParams() : null;
        if (layoutParams != null) {
            ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) layoutParams;
            if (i10 == 1) {
                c0718b.f3371k = -1;
                c0718b.f3389t = -1;
                int i11 = C4662R.id.bnav_btn_collect_fixed_layout;
                c0718b.f3387s = i11;
                c0718b.f3373l = i11;
            } else if (i10 == 2) {
                int i12 = C4662R.id.bnav_btn_collect_fixed_layout;
                c0718b.f3371k = i12;
                c0718b.f3389t = i12;
                c0718b.f3387s = -1;
                c0718b.f3367i = -1;
            }
            RGMultiMapSwitchView rGMultiMapSwitchView2 = this.f28550n;
            if (rGMultiMapSwitchView2 == null) {
                return;
            }
            rGMultiMapSwitchView2.setLayoutParams(c0718b);
            return;
        }
        C3582i.m15514a("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    /* JADX INFO: renamed from: a */
    private final int m29756a(int i10, BNExpandConstraintLayout.State state) {
        if (i10 == 2) {
            if (state == BNExpandConstraintLayout.State.CLOSE) {
                return C4662R.drawable.bnav_rg_2_whippletree_land;
            }
            return C4662R.drawable.bnav_rg_2_whippletree_close_land;
        }
        if (state == BNExpandConstraintLayout.State.CLOSE) {
            return C4662R.drawable.bnav_rg_2_whippletree;
        }
        return C4662R.drawable.bnav_rg_2_whippletree_close;
    }

    /* JADX INFO: renamed from: a */
    public final void m29797a(String str, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "enterFSMState " + str2 + " -> " + str + ": ");
        }
        C6092b c6092b = (C6092b) this.f28207i.mo25969c(C6092b.class);
        if (c6092b != null) {
            c6092b.m29729a(str, str2);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.naviplay.RGNaviPlayView.InterfaceC6116b
    /* JADX INFO: renamed from: a */
    public void mo27567a(C6083a c6083a, View view) {
        C6092b c6092b;
        c6083a.getClass();
        view.getClass();
        int i10 = Integer.parseInt(view.getTag().toString());
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectView", "onClickNaviPlayView: " + c6083a + ", " + i10);
        }
        C5978b c5978b = this.f28207i;
        if (c5978b != null && (c6092b = (C6092b) c5978b.mo25969c(C6092b.class)) != null) {
            c6092b.m29744m();
            c6092b.m29731b(8);
        }
        C7411b.m39083r().m39087a("3.5.7.2", C7054f.f34366a.m37684b(i10), null, "3");
        InterfaceC7030a interfaceC7030aM26210z = this.f28207i.m26210z();
        if (interfaceC7030aM26210z != null) {
            interfaceC7030aM26210z.mo37326a(6, 0, i10, null);
            if (i10 == 0 || i10 == 1) {
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_play"));
            } else if (i10 == 2) {
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_quiet"));
            } else if (i10 == 3) {
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_justwarning"));
            }
            m29749T().m30519a(i10, this.f28207i);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        C6092b c6092b = (C6092b) this.f28207i.mo25969c(C6092b.class);
        if (c6092b != null) {
            c6092b.m29746o();
            c6092b.m29747p();
        }
    }
}
