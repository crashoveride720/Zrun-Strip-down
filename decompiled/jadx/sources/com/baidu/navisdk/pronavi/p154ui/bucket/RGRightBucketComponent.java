package com.baidu.navisdk.pronavi.p154ui.bucket;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.mapapi.UIMsg;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4721a;
import com.baidu.navisdk.p159ui.roadcondition.view.BNSmartRoadConditionLayout;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.widget.bucket.BNViewPriorityBucket;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6025h;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6026i;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6039j;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6041l;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6054r;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6055s;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ViewOnClickListenerC6053q;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ViewOnClickListenerC6062t;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.fullview.C6021a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.fullview.C6022b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.fullview.C6023c;
import com.baidu.navisdk.uiframe.UiModule;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.common.VoiceErrorCode;

/* JADX INFO: loaded from: classes2.dex */
public class RGRightBucketComponent extends RGBaseBucketComponent {

    /* JADX INFO: renamed from: E */
    private View.OnLayoutChangeListener f28241E;

    /* JADX INFO: renamed from: F */
    private Rect f28242F;

    /* JADX INFO: renamed from: G */
    private Runnable f28243G;

    /* JADX INFO: renamed from: H */
    private C5548c f28244H;

    /* JADX INFO: renamed from: I */
    private final InterfaceC1017b0<Boolean> f28245I;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGRightBucketComponent$a */
    public class C5994a implements InterfaceC1017b0<Boolean> {
        public C5994a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (((UiModule) RGRightBucketComponent.this).f34646k != null) {
                ((UiModule) RGRightBucketComponent.this).f34646k.setVisibility(bool.booleanValue() ? 8 : 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGRightBucketComponent$b */
    public class ViewOnLayoutChangeListenerC5995b implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC5995b() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int i18 = i13 - i11;
            if (i18 == i17 - i15 || !RGRightBucketComponent.this.m29208Y()) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) RGRightBucketComponent.this).f22318g, "onLayoutChange: updateRoadConditionHeight:" + i18);
            }
            RGRightBucketComponent.this.m29217c0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGRightBucketComponent$c */
    public class RunnableC5996c implements Runnable {
        public RunnableC5996c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RGRightBucketComponent.this.m29224f0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGRightBucketComponent$d */
    public class RunnableC5997d implements Runnable {
        public RunnableC5997d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) RGRightBucketComponent.this).f22318g, "refreshBucketMarginTop run: ");
            }
            RGRightBucketComponent.this.m29221e0();
        }
    }

    public RGRightBucketComponent(C5978b c5978b) {
        super(c5978b, 1, false);
        this.f28243G = null;
        this.f28244H = null;
        C5994a c5994a = new C5994a();
        this.f28245I = c5994a;
        C5548c c5548c = (C5548c) c5978b.mo25969c(C5548c.class);
        this.f28244H = c5548c;
        c5548c.m27093e().observe(this, c5994a);
    }

    /* JADX INFO: renamed from: S */
    private void m29202S() {
        m29212a0();
        m29207X();
        if (this.f34646k != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "addBucketLayoutListener: ");
            }
            this.f34646k.addOnLayoutChangeListener(this.f28241E);
        }
    }

    /* JADX INFO: renamed from: T */
    private void m29203T() {
        View view;
        Runnable runnable = this.f28243G;
        if (runnable == null || (view = this.f34646k) == null) {
            return;
        }
        view.removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: U */
    private void m29204U() {
        ViewOnClickListenerC6053q viewOnClickListenerC6053q = (ViewOnClickListenerC6053q) m29139a(12, ViewOnClickListenerC6053q.class);
        if (viewOnClickListenerC6053q != null) {
            viewOnClickListenerC6053q.m29498x();
        }
    }

    /* JADX INFO: renamed from: V */
    private InterfaceC4721a m29205V() {
        C6041l c6041l = (C6041l) m29139a(19, C6041l.class);
        if (c6041l != null) {
            return c6041l.m29437y();
        }
        return null;
    }

    /* JADX INFO: renamed from: W */
    private void m29206W() {
        C6041l c6041l = (C6041l) m29139a(19, C6041l.class);
        if (c6041l != null) {
            c6041l.m29438z();
        }
    }

    /* JADX INFO: renamed from: X */
    private void m29207X() {
        if (this.f28241E == null) {
            this.f28241E = new ViewOnLayoutChangeListenerC5995b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public boolean m29208Y() {
        C6023c c6023c = (C6023c) m29139a(23, C6023c.class);
        return c6023c != null && c6023c.m29371x();
    }

    /* JADX INFO: renamed from: Z */
    private void m29209Z() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshBucketMarginTop: ");
        }
        View view = this.f34646k;
        if (view == null) {
            return;
        }
        view.post(new RunnableC5997d());
    }

    /* JADX INFO: renamed from: a0 */
    private void m29212a0() {
        View.OnLayoutChangeListener onLayoutChangeListener;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "removeBucketLayoutListener: ");
        }
        View view = this.f34646k;
        if (view == null || (onLayoutChangeListener = this.f28241E) == null) {
            return;
        }
        view.removeOnLayoutChangeListener(onLayoutChangeListener);
    }

    /* JADX INFO: renamed from: b */
    private void m29214b(C4323a c4323a) {
        int iM19135c = c4323a.m19135c("paramA");
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshBtnVisible: " + C7050b.m37580a(iM19135c));
        }
        if (iM19135c == 18) {
            C6055s c6055s = (C6055s) m29139a(iM19135c, C6055s.class);
            if (c6055s != null) {
                c6055s.m29502x();
                return;
            }
            return;
        }
        switch (iM19135c) {
            case 22:
                C6021a c6021a = (C6021a) m29139a(iM19135c, C6021a.class);
                if (c6021a != null) {
                    c6021a.refreshVisible();
                }
                break;
            case 23:
                C6023c c6023c = (C6023c) m29139a(iM19135c, C6023c.class);
                if (c6023c != null) {
                    c6023c.refreshVisible();
                }
                break;
            case 24:
                C6022b c6022b = (C6022b) m29139a(iM19135c, C6022b.class);
                if (c6022b != null) {
                    c6022b.refreshVisible();
                }
                break;
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m29215b0() {
        C6041l c6041l = (C6041l) m29139a(19, C6041l.class);
        if (c6041l != null) {
            c6041l.m29435c(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public void m29217c0() {
        if (!m29208Y()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "submitUpdateRoadHeightRunnable: not show road bar");
                return;
            }
            return;
        }
        if (this.f28243G == null) {
            this.f28243G = new RunnableC5996c();
        } else {
            m29203T();
        }
        View view = this.f34646k;
        if (view != null) {
            view.post(this.f28243G);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d0 */
    private boolean m29219d0() {
        Rect rect = this.f28242F;
        if (rect == null) {
            this.f28242F = new Rect();
        } else {
            rect.setEmpty();
        }
        View childAt = null;
        for (int i10 = 0; i10 < this.f28220u.getChildCount(); i10++) {
            childAt = this.f28220u.getChildAt(i10);
            if (!this.f28220u.isSpaceView(childAt) && childAt.getVisibility() == 0 && childAt.getWidth() > 0) {
                break;
            }
        }
        boolean z10 = childAt instanceof BNSmartRoadConditionLayout;
        Rect rect2 = this.f28242F;
        if (z10) {
            ((BNSmartRoadConditionLayout) childAt).m33825a(rect2);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "topRightPanelWhetherTheCollision: 路况条：" + this.f28242F);
            }
        } else {
            m29211a(childAt, rect2);
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "topRightPanelWhetherTheCollision: 其他：" + this.f28242F);
            }
        }
        if (this.f28242F.top >= (((C5978b) m21129l()).m26186K() ? ((C5978b) m21129l()).m26201q() : ((C5978b) m21129l()).m26202r())) {
            return false;
        }
        C4330h c4330hM19126a = ((C5978b) this.f22320i).m20786j().m19141e("RGNormalLaneLineComponent").m19123a(10006).m19126a();
        Rect rect3 = c4330hM19126a != null ? (Rect) c4330hM19126a.m19160a("resultA") : null;
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(this.f22318g, "topRightPanelWhetherTheCollision:laneLineLocation: " + rect3);
        }
        if (rect3 != null && this.f28242F.left > 0) {
            if (rect3.right + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_1dp) >= this.f28242F.left) {
                if (!enumC7268i3.m38120d()) {
                    return true;
                }
                enumC7268i3.m38122e(this.f22318g, "topRightPanelWhetherTheCollision -> return true");
                return true;
            }
        }
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(this.f22318g, "topRightPanelWhetherTheCollision -> return false");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public void m29221e0() {
        if (this.f34646k == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateBucketMarginTop: ");
        }
        try {
            boolean zM26186K = ((C5978b) this.f22320i).m26186K();
            int dimensionPixelSize = zM26186K ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_bottom) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_assist_panel_margin_top_land);
            boolean zM29105a = ((C5978b) this.f22320i).m29105a("RGNormalLaneLineComponent", 10001);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "refreshTopRightPanelMarginTop -> isLaneLineViewVisible : " + zM29105a + ",isAnyEnlargeRoadMapShowing: " + C6938i.m36542u().m36568l() + ", isShowEnlargeRoadMap : " + ((C5978b) this.f22320i).m29106a0());
            }
            if (zM29105a && (!C6938i.m36542u().m36568l() || !((C5978b) this.f22320i).m29106a0())) {
                boolean z10 = zM26186K && C6828x.m34987a().m35369z0();
                if (z10 || m29219d0()) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(this.f22318g, "refreshTopRightPanelMarginTop-> 高速面板出现，与车道线发生碰撞！needCalcCollision : " + z10);
                    }
                    dimensionPixelSize = dimensionPixelSize + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_hw_simple_board_margin_top) + ((C5978b) this.f22320i).m29107b("RGNormalLaneLineComponent", 10002);
                } else if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "refreshTopRightPanelMarginTop->车道线，高速面板出现，未发生碰撞！");
                }
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "refreshTopRightPanelMarginTop --> marginTop= " + dimensionPixelSize);
            }
            ViewGroup.LayoutParams layoutParams = this.f34646k.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams.topMargin != dimensionPixelSize) {
                    marginLayoutParams.topMargin = dimensionPixelSize;
                    this.f34646k.requestLayout();
                }
            }
        } catch (Exception e10) {
            LogUtil.printException("refreshTopRightPanelMarginTop()", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m29223f(boolean z10) {
        C6041l c6041l = (C6041l) m29139a(19, C6041l.class);
        if (c6041l != null) {
            c6041l.m29434b(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public void m29224f0() {
        if (this.f34646k == null || !m29208Y()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "updateRoadConditionHeight:mPriorityBucket null: " + m29208Y());
                return;
            }
            return;
        }
        int height = (this.f34646k.getHeight() - this.f34646k.getPaddingTop()) - this.f34646k.getPaddingBottom();
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(this.f22318g, "updateRoadConditionHeight--1: " + height);
        }
        int childCount = this.f28220u.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = this.f28220u.getChildAt(i10);
            if (childAt == null || childAt.getVisibility() == 8) {
                EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e(this.f22318g, "updateRoadConditionHeight: " + childAt);
                }
            } else {
                Object tag = childAt.getTag();
                EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
                if (enumC7268i4.m38120d()) {
                    enumC7268i4.m38122e(this.f22318g, "updateRoadConditionHeight tag: " + tag + ", childCount:" + childCount);
                }
                if (!(tag instanceof String) || (!BNViewPriorityBucket.SPACE_VIEW_TAG.equals(tag) && !"RoadConditionView".equals(tag))) {
                    int measuredHeight = childAt.getMeasuredHeight();
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                    if (marginLayoutParams != null) {
                        measuredHeight += marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                    }
                    height -= measuredHeight;
                }
            }
        }
        int dimensionPixelSize = height - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp);
        EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
        if (enumC7268i5.m38120d()) {
            enumC7268i5.m38122e(this.f22318g, "updateRoadConditionHeight--2: " + dimensionPixelSize);
        }
        C6023c c6023c = (C6023c) m29139a(23, C6023c.class);
        if (c6023c != null) {
            c6023c.m29370d(dimensionPixelSize);
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m29226g0() {
        ViewOnClickListenerC6062t viewOnClickListenerC6062t = (ViewOnClickListenerC6062t) m29139a(16, ViewOnClickListenerC6062t.class);
        if (viewOnClickListenerC6062t != null) {
            viewOnClickListenerC6062t.m29531x();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent
    /* JADX INFO: renamed from: O */
    public void mo29134O() {
        super.mo29134O();
        m29202S();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent
    /* JADX INFO: renamed from: P */
    public void mo29135P() {
        super.mo29135P();
        if (this.f34646k == null || !m29208Y()) {
            return;
        }
        m29217c0();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute: " + c4323a);
        }
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1005) {
            mo29137R();
            return null;
        }
        if (iM19143f == 1017) {
            m29214b(c4323a);
            return null;
        }
        if (iM19143f == 1024) {
            C6025h c6025h = (C6025h) m29139a(17, C6025h.class);
            if (c6025h != null) {
                c6025h.m29380b(c4323a.m19134b("paramA"));
            }
            return null;
        }
        if (iM19143f == 2006) {
            m29226g0();
            return null;
        }
        if (iM19143f == 2018) {
            C6054r c6054r = (C6054r) m29139a(21, C6054r.class);
            if (c6054r != null) {
                c6054r.m29499A();
            }
            return null;
        }
        if (iM19143f == 2015) {
            return C4330h.m19157a().m19159a(m29205V());
        }
        if (iM19143f == 2016) {
            m29223f(c4323a.m19134b("paramA"));
            return null;
        }
        if (iM19143f == 2022) {
            C6041l c6041l = (C6041l) m29139a(19, C6041l.class);
            if (c6041l != null) {
                c6041l.m29436x();
            }
            return null;
        }
        if (iM19143f == 2023) {
            C6041l c6041l2 = (C6041l) m29139a(19, C6041l.class);
            return C4330h.m19157a().m19164b("resultA", Boolean.valueOf(c6041l2 != null ? c6041l2.m29432A() : false));
        }
        switch (iM19143f) {
            case 2001:
                C6026i c6026i = (C6026i) m29139a(15, C6026i.class);
                if (c6026i != null) {
                    c6026i.m29381b(c4323a.m19134b("paramA"));
                }
                return null;
            case 2002:
                C6039j c6039j = (C6039j) m29139a(14, C6039j.class);
                if (c6039j != null) {
                    c6039j.m29416b(c4323a.m19134b("paramA"));
                }
                return null;
            case VoiceErrorCode.ASR_RECOGNITION_FAILED /* 2003 */:
                C6054r c6054r2 = (C6054r) m29139a(21, C6054r.class);
                if (c6054r2 != null) {
                    c6054r2.m29500b(c4323a.m19134b("paramA"));
                }
                return null;
            case 2004:
                return C4330h.m19157a().m19159a(this);
            default:
                switch (iM19143f) {
                    case UIMsg.m_AppUI.V_WM_PERMCHECK /* 2010 */:
                        m29209Z();
                        return null;
                    case 2011:
                        m29215b0();
                        return null;
                    case com.baidu.platform.comapi.UIMsg.MsgDefine.MSG_ONLINE_UPDATA /* 2012 */:
                        m29206W();
                        return null;
                    case com.baidu.platform.comapi.UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD /* 2013 */:
                        m29217c0();
                        return null;
                    default:
                        return null;
                }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
        if (RGFSMTable.FsmState.IndoorPark.equals(str2)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "onEnter: IndoorPark");
            }
            m29206W();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m29228e(boolean z10) {
        AbstractC6005a abstractC6005a = (AbstractC6005a) m29139a(22, C6021a.class);
        if (abstractC6005a != null) {
            abstractC6005a.refreshVisible();
        }
        AbstractC6005a abstractC6005a2 = (AbstractC6005a) m29139a(23, C6023c.class);
        if (abstractC6005a2 != null) {
            abstractC6005a2.refreshVisible();
        }
        AbstractC6005a abstractC6005a3 = (AbstractC6005a) m29139a(24, C6022b.class);
        if (abstractC6005a3 != null) {
            abstractC6005a3.refreshVisible();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        C6041l c6041l = (C6041l) m29139a(19, C6041l.class);
        if (c6041l != null) {
            c6041l.mo29273s();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGRightBucketComponent";
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.comapi.base.InterfaceC4542b
    public void update(C4543c c4543c, int i10, int i11, Object obj) {
        super.update(c4543c, i10, i11, obj);
        if (i10 == 2 && i11 == 518) {
            m29204U();
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo28924c() {
        super.mo28924c();
        C6041l c6041l = (C6041l) m29139a(19, C6041l.class);
        if (c6041l != null) {
            c6041l.mo29274t();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent, com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        m29212a0();
        m29203T();
        super.mo19427e();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (view != null) {
            View viewFindViewById = view.findViewById(C4662R.id.nsdk_rg_right_bucket);
            this.f34646k = viewFindViewById;
            this.f28220u = (BNViewPriorityBucket) viewFindViewById.findViewById(C4662R.id.nsdk_rg_right_top_bucket);
            if (this.f28215A) {
                this.f28221v = (BNViewPriorityBucket) this.f34646k.findViewById(C4662R.id.nsdk_rg_right_bottom_bucket);
            }
            return this.f34646k;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38117c()) {
            return null;
        }
        enumC7268i.m38116c(this.f22318g, "onContentViewCreate: parentModuleContentView is null ");
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent, com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        m29212a0();
        m29203T();
        super.mo27504a(configuration);
        C6041l c6041l = (C6041l) m29139a(19, C6041l.class);
        if (c6041l != null) {
            c6041l.m29433a(configuration);
        }
        C5548c c5548c = this.f28244H;
        if (c5548c != null && this.f34646k != null) {
            this.f34646k.setVisibility(c5548c.m27099k() ? 8 : 0);
        }
        m29209Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent
    /* JADX INFO: renamed from: a */
    public int mo29138a(int i10, int i11, C4723c c4723c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "getMarginBottom: " + i10 + "，" + c4723c);
        }
        int dimensionPixelSize = (C7255b0.m38005s() ? 0 : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_control_panel_bottom_margin)) + C6851a.m35113X1().m35320m();
        if (i10 == 2) {
            return i11;
        }
        if (i10 != 3 || (c4723c.f22387a == 1 && !c4723c.m21273g(((C5978b) m21129l()).m26186K()))) {
            return dimensionPixelSize;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private void m29211a(View view, Rect rect) {
        if (view == null) {
            return;
        }
        view.getGlobalVisibleRect(rect);
        while (rect.left < 100 && (view instanceof ViewGroup) && (view = ((ViewGroup) view).getChildAt(0)) != null && view.getVisibility() == 0) {
            view.getGlobalVisibleRect(rect);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "topRightPanelWhetherTheCollision: " + rect);
            }
        }
    }
}
