package com.baidu.navisdk.pronavi.p154ui.bucket;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.module.park.C5203a;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6901o;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.widget.bucket.BNViewPriorityBucket;
import com.baidu.navisdk.pronavi.data.C5443e;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.data.p138vm.C5609v;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5502b;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5503c;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.logic.service.parkrec.C5863a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6008a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6016b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6017c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6024g;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6025h;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6040k;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6048p;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace.C6010b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6056a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6085b;
import com.baidu.navisdk.pronavi.truck.p153ui.bucket.item.C5971a;
import com.baidu.navisdk.pronavi.util.C6380c;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.ugc.report.C6558c;
import com.baidu.navisdk.uiframe.UiModule;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes2.dex */
public class RGLeftBucketComponent extends RGBaseBucketComponent {

    /* JADX INFO: renamed from: E */
    private Runnable f28229E;

    /* JADX INFO: renamed from: F */
    private View f28230F;

    /* JADX INFO: renamed from: G */
    protected C5548c f28231G;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGLeftBucketComponent$a */
    public class C5985a implements InterfaceC1017b0<C5502b> {
        public C5985a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5502b c5502b) {
            RGLeftBucketComponent.this.m29173e0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGLeftBucketComponent$b */
    public class C5986b implements InterfaceC1017b0<C5203a> {
        public C5986b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5203a c5203a) {
            RGLeftBucketComponent.this.m29155a(c5203a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGLeftBucketComponent$c */
    public class C5987c implements InterfaceC1017b0<C5443e> {
        public C5987c() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5443e c5443e) {
            boolean zM26281d = c5443e.m26281d();
            RGLeftBucketComponent.this.m29189j(zM26281d);
            if (zM26281d) {
                C7411b.m39083r().m39089b("38.0.21.1460");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGLeftBucketComponent$d */
    public class C5988d implements InterfaceC1017b0<Boolean> {
        public C5988d() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (((RGUiComponent) RGLeftBucketComponent.this).f28203q != 2) {
                C4723c c4723cM26204t = ((C5978b) ((Func) RGLeftBucketComponent.this).f22320i).m26204t();
                RGLeftBucketComponent rGLeftBucketComponent = RGLeftBucketComponent.this;
                rGLeftBucketComponent.m29142g(rGLeftBucketComponent.mo29138a(c4723cM26204t.f22389c, C7050b.m37577a(true, c4723cM26204t), c4723cM26204t));
            }
            RGLeftBucketComponent.this.m29190j0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGLeftBucketComponent$e */
    public class RunnableC5989e implements Runnable {
        public RunnableC5989e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((UiModule) RGLeftBucketComponent.this).f34646k == null) {
                return;
            }
            int iM29150W = RGLeftBucketComponent.this.m29150W();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) RGLeftBucketComponent.this).f22318g, "refreshBucketMarginTop: " + iM29150W);
            }
            ViewGroup.LayoutParams layoutParams = ((UiModule) RGLeftBucketComponent.this).f34646k.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams.topMargin != iM29150W) {
                    marginLayoutParams.topMargin = iM29150W;
                    ((UiModule) RGLeftBucketComponent.this).f34646k.requestLayout();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGLeftBucketComponent$f */
    public class ViewOnLayoutChangeListenerC5990f implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC5990f() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int i18 = i13 - i11;
            int i19 = i17 - i15;
            if (i18 == i19) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) RGLeftBucketComponent.this).f22318g, "spaceView mTopPriorityBucket onLayoutChange: " + i19 + "->" + i18);
            }
            RGLeftBucketComponent.this.m29179g0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGLeftBucketComponent$g */
    public class ViewOnLayoutChangeListenerC5991g implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC5991g() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int i18 = i13 - i11;
            int i19 = i17 - i15;
            if (i18 == i19) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) RGLeftBucketComponent.this).f22318g, "spaceView mBottomPriorityBucket onLayoutChange: " + i19 + "->" + i18);
            }
            RGLeftBucketComponent.this.m29176f0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGLeftBucketComponent$h */
    public class RunnableC5992h implements Runnable {
        public RunnableC5992h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RGLeftBucketComponent rGLeftBucketComponent = RGLeftBucketComponent.this;
            rGLeftBucketComponent.m29160a(rGLeftBucketComponent.f28220u);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGLeftBucketComponent$i */
    public class RunnableC5993i implements Runnable {
        public RunnableC5993i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RGLeftBucketComponent rGLeftBucketComponent = RGLeftBucketComponent.this;
            rGLeftBucketComponent.m29160a(rGLeftBucketComponent.f28221v);
        }
    }

    public RGLeftBucketComponent(C5978b c5978b) {
        super(c5978b, 0, true);
        this.f28231G = null;
        this.f28231G = (C5548c) ((C5978b) this.f22320i).mo25969c(C5548c.class);
    }

    /* JADX INFO: renamed from: T */
    private View m29147T() {
        C6016b c6016b = (C6016b) m29139a(41, C6016b.class);
        if (c6016b != null) {
            return c6016b.m29338x();
        }
        return null;
    }

    /* JADX INFO: renamed from: U */
    private int m29148U() {
        if (((C5978b) this.f22320i).m26186K()) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_width_new);
        }
        return (mo27578J() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_land_btn_size) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_width)) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_24dp);
    }

    /* JADX INFO: renamed from: V */
    private int m29149V() {
        C5543m c5543m = (C5543m) ((C5978b) this.f22320i).mo25969c(C5543m.class);
        if (c5543m != null) {
            return c5543m.m27001d();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: W */
    public int m29150W() {
        boolean z10;
        int iM29107b = 0;
        Object[] objArr = C6938i.m36542u().m36568l() && ((C5978b) this.f22320i).m29106a0();
        boolean z11 = ((C5978b) this.f22320i).mo26199o() == 1;
        if (z11) {
            int iM29196S = m29196S();
            boolean zM35369z0 = C6828x.m34987a().m35369z0();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "getLeftTopLayoutMarginTop isSimpeModeGuidePanelShowing: " + zM35369z0);
            }
            if (zM35369z0 && C6828x.m34987a().m35363x0()) {
                zM35369z0 = false;
            }
            boolean z12 = (zM35369z0 && C4338e.m19198E().m19259t() && C6741d.m33915k().m33927c()) ? false : zM35369z0;
            if (z12) {
                iM29196S = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_simple_model_guide_panel_height) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
                if (m29170d0()) {
                    iM29196S += JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_26dp);
                }
            }
            if (objArr != false) {
                iM29196S = C6901o.m36004a(((C5978b) this.f22320i).mo20781e());
                if (((C5978b) this.f22320i).m29108b(2)) {
                    iM29196S -= JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_3d_guide_panel_height);
                }
            }
            int i10 = iM29196S;
            z10 = z12;
            iM29107b = i10;
        } else {
            z10 = false;
        }
        if (((C5978b) this.f22320i).m29105a("RGNormalLaneLineComponent", 10001) && ((objArr == false || !z11) && m29175f(z10))) {
            iM29107b += ((C5978b) this.f22320i).m29107b("RGNormalLaneLineComponent", 10002);
            if (!z10) {
                iM29107b += JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_hw_simple_board_margin_top);
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(this.f22318g, "getLeftTopLayoutMarginTop-> marginTop= " + iM29107b);
        }
        return iM29107b;
    }

    /* JADX INFO: renamed from: X */
    private View m29151X() {
        C6024g c6024g = (C6024g) m29139a(6, C6024g.class);
        if (c6024g == null) {
            return null;
        }
        return c6024g.getView();
    }

    /* JADX INFO: renamed from: Y */
    private int m29152Y() {
        if (((C5978b) this.f22320i).m26186K()) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_left);
        }
        return 0;
    }

    /* JADX INFO: renamed from: Z */
    private C4330h m29153Z() {
        C6010b c6010b = (C6010b) m29139a(38, C6010b.class);
        return c6010b != null ? C4330h.m19157a().m19159a(Boolean.valueOf(c6010b.m29327D())) : C4330h.m19157a().m19159a(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: a0 */
    private boolean m29162a0() {
        return ((C6016b) m29139a(41, C6016b.class)) != null;
    }

    /* JADX INFO: renamed from: b */
    private void m29164b(boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "setScaleLeveLogoLocation: " + z10 + SystemInfoUtil.COMMA + z11);
        }
        int iM29131K = m29131K();
        if (((C5978b) this.f22320i).m26194c(RGFSMTable.FsmState.NearbySearch)) {
            return;
        }
        ((C5978b) this.f22320i).m20786j().m19141e("RGScaleLogoComponent").m19123a(10003).m19124a(Integer.valueOf(iM29131K > 0 ? m29148U() : m29152Y())).m19126a();
    }

    /* JADX INFO: renamed from: b0 */
    private boolean m29165b0() {
        C6040k c6040k = (C6040k) m29139a(10, C6040k.class);
        if (c6040k != null) {
            return c6040k.m29418x();
        }
        C6016b c6016b = (C6016b) m29139a(41, C6016b.class);
        return c6016b != null && c6016b.m29339y();
    }

    /* JADX INFO: renamed from: c0 */
    private boolean m29167c0() {
        C6040k c6040k = (C6040k) m29139a(10, C6040k.class);
        if (c6040k != null) {
            return c6040k.m29418x() || c6040k.m29419y();
        }
        C6016b c6016b = (C6016b) m29139a(41, C6016b.class);
        return c6016b != null && (c6016b.m29339y() || c6016b.m29340z());
    }

    /* JADX INFO: renamed from: d */
    private void m29168d(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onSwitchModeNotice: " + message);
        }
        boolean z10 = message.arg2 > 0;
        C6008a c6008a = (C6008a) m29139a(9, C6008a.class);
        if (c6008a != null) {
            c6008a.m29298b(z10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d0 */
    private boolean m29170d0() {
        C5502b value;
        C5503c c5503c = (C5503c) ((C5978b) m21129l()).mo25969c(C5503c.class);
        return c5503c != null && (value = c5503c.m26832e().getValue()) != null && value.m26794c() && value.m26795d();
    }

    /* JADX INFO: renamed from: e */
    private int m29171e(boolean z10) {
        if (!z10 || mo27578J()) {
            return 0;
        }
        return C6828x.m34987a().m35345s() - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_land_left_panel_width_new);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public void m29173e0() {
        if (((C5978b) this.f22320i).mo26199o() == 1 && C6828x.m34987a().m35369z0()) {
            m29186i(true);
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m29175f(boolean z10) {
        Rect rectM31120a;
        boolean z11;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "isLaneViewCollision: " + z10);
        }
        if (z10) {
            z11 = m29149V() > 6;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g + " Collision", "isLaneViewCollision -> " + z11);
            }
            return z11;
        }
        View firstVisibleView = this.f28220u.getFirstVisibleView();
        if (firstVisibleView == null) {
            return false;
        }
        if (this.f28220u.isSpaceView(firstVisibleView)) {
            rectM31120a = C6380c.f29443a.m31120a(this.f28220u);
            rectM31120a.right = rectM31120a.left + RGImageTextBtn.f29492c.m31178a(((C5978b) this.f22320i).mo26199o()).m95608c().intValue();
        } else {
            rectM31120a = C6380c.f29443a.m31120a(firstVisibleView);
        }
        C4330h c4330hM19126a = ((C5978b) this.f22320i).m20786j().m19141e("RGNormalLaneLineComponent").m19123a(10006).m19126a();
        Rect rect = c4330hM19126a != null ? (Rect) c4330hM19126a.m19160a("resultA") : null;
        if (rect == null || rect.isEmpty()) {
            return false;
        }
        z11 = rectM31120a.right + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_3dp) > rect.left;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g + " Collision", "isLaneViewCollision -> " + z11 + ", topLeftRect = " + rectM31120a + ", laneLineRect = " + rect);
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public void m29176f0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "postBottomHandleViewGlandRunnable: ");
        }
        BNViewPriorityBucket bNViewPriorityBucket = this.f28221v;
        if (bNViewPriorityBucket != null) {
            Runnable runnable = this.f28225z;
            if (runnable != null) {
                bNViewPriorityBucket.removeCallbacks(runnable);
            }
            if (this.f28225z == null) {
                this.f28225z = new RunnableC5993i();
            }
            this.f28221v.postDelayed(this.f28225z, 500L);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m29178g(boolean z10) {
        if (((C5978b) this.f22320i).m26186K()) {
            m29186i(false);
        } else {
            m29161a(false, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public void m29179g0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "postTopHandleViewGlandRunnable: ");
        }
        BNViewPriorityBucket bNViewPriorityBucket = this.f28220u;
        if (bNViewPriorityBucket != null) {
            Runnable runnable = this.f28224y;
            if (runnable != null) {
                bNViewPriorityBucket.removeCallbacks(runnable);
            }
            if (this.f28224y == null) {
                this.f28224y = new RunnableC5992h();
            }
            this.f28220u.postDelayed(this.f28224y, 500L);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m29182h(boolean z10) {
        if (((C5978b) this.f22320i).m26186K()) {
            m29186i(false);
        } else {
            m29161a(true, z10);
        }
    }

    /* JADX INFO: renamed from: h0 */
    private void m29183h0() {
        C6017c c6017c = (C6017c) m29139a(40, C6017c.class);
        if (c6017c != null) {
            c6017c.refreshVisible();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m29186i(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshBucketMarginTop: " + z10);
        }
        View view = this.f34646k;
        if (view == null) {
            return;
        }
        Runnable runnable = this.f28229E;
        if (runnable == null) {
            this.f28229E = new RunnableC5989e();
        } else {
            view.removeCallbacks(runnable);
        }
        if (z10) {
            this.f34646k.post(this.f28229E);
        } else {
            this.f28229E.run();
        }
    }

    /* JADX INFO: renamed from: i0 */
    private void m29187i0() {
        C6040k c6040k = (C6040k) m29139a(10, C6040k.class);
        if (c6040k != null) {
            c6040k.refreshVisible();
        }
        C6016b c6016b = (C6016b) m29139a(41, C6016b.class);
        if (c6016b != null) {
            c6016b.m29335A();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public void m29189j(boolean z10) {
        C6085b c6085b;
        if (!m29162a0() || (c6085b = (C6085b) ((C5978b) m21129l()).mo25969c(C6085b.class)) == null) {
            return;
        }
        c6085b.m29656g(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public void m29190j0() {
        C6056a c6056a = (C6056a) m29139a(2, C6056a.class);
        if (c6056a != null) {
            c6056a.refreshVisible();
        }
        C6010b c6010b = (C6010b) m29139a(38, C6010b.class);
        if (c6010b != null) {
            c6010b.refreshVisible();
        }
        C6010b c6010b2 = (C6010b) m29139a(3, C6010b.class);
        if (c6010b2 != null) {
            c6010b2.refreshVisible();
        }
        C6010b c6010b3 = (C6010b) m29139a(48, C6010b.class);
        if (c6010b3 != null) {
            c6010b3.refreshVisible();
        }
        C6010b c6010b4 = (C6010b) m29139a(49, C6010b.class);
        if (c6010b4 != null) {
            c6010b4.refreshVisible();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    private void m29192k(boolean z10) {
        C6085b c6085b;
        if (C7255b0.m38005s()) {
            return;
        }
        C6048p c6048p = (C6048p) m29139a(8, C6048p.class);
        if (c6048p != null) {
            c6048p.m29458b(z10);
        }
        if (!m29162a0() || (c6085b = (C6085b) ((C5978b) m21129l()).mo25969c(C6085b.class)) == null) {
            return;
        }
        c6085b.m29643a(z10);
    }

    /* JADX INFO: renamed from: k0 */
    private void m29193k0() {
        C6040k c6040k = (C6040k) m29139a(10, C6040k.class);
        if (c6040k != null) {
            c6040k.m29420z();
        }
        C6016b c6016b = (C6016b) m29139a(41, C6016b.class);
        if (c6016b != null) {
            c6016b.m29336B();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: G */
    public void mo29080G() {
        super.mo29080G();
        m29187i0();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent
    /* JADX INFO: renamed from: O */
    public void mo29134O() {
        super.mo29134O();
        BNViewPriorityBucket bNViewPriorityBucket = this.f28220u;
        if (bNViewPriorityBucket != null) {
            bNViewPriorityBucket.addBucketLayoutChangeListener(new ViewOnLayoutChangeListenerC5990f());
        }
        BNViewPriorityBucket bNViewPriorityBucket2 = this.f28221v;
        if (bNViewPriorityBucket2 != null) {
            bNViewPriorityBucket2.addBucketLayoutChangeListener(new ViewOnLayoutChangeListenerC5991g());
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent
    /* JADX INFO: renamed from: P */
    public void mo29135P() {
        super.mo29135P();
        m29164b(((C5978b) this.f22320i).m26186K(), C6938i.m36542u().m36568l());
        m29179g0();
    }

    /* JADX INFO: renamed from: S */
    public int m29196S() {
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bucket_margin_top);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute: " + c4323a);
        }
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 2017) {
            return m29153Z();
        }
        if (iM19143f == 2020) {
            return C4330h.m19157a().m19159a(m29147T());
        }
        if (iM19143f == 2661) {
            C5971a c5971a = (C5971a) m29139a(110, C5971a.class);
            if (c5971a != null) {
                c5971a.m29054d(c4323a.m19135c("paramA"), c4323a.m19135c("paramB"));
                c5971a.refreshVisible();
            }
            return null;
        }
        switch (iM19143f) {
            case 1004:
                return C4330h.m19157a().m19159a(this);
            case 1005:
                mo29137R();
                return null;
            case 1006:
                m29192k(c4323a.m19134b("paramA"));
                return null;
            case 1007:
                return C4330h.m19157a().m19159a(Boolean.valueOf(m29165b0()));
            case 1008:
                return C4330h.m19157a().m19159a(Boolean.valueOf(m29167c0()));
            case 1009:
                m29193k0();
                return null;
            case 1010:
                C6010b c6010b = (C6010b) m29139a(38, C6010b.class);
                if (c6010b != null) {
                    c6010b.m29328E();
                }
                return null;
            default:
                switch (iM19143f) {
                    case 1017:
                        m29154a(c4323a.m19135c("paramA"), c4323a);
                        return null;
                    case 1018:
                        m29186i(true);
                        return null;
                    case 1019:
                        return C4330h.m19157a().m19159a(m29151X());
                    case 1020:
                        m29184i(c4323a.m19135c("paramA"));
                        return null;
                    default:
                        switch (iM19143f) {
                            case 1024:
                                C6025h c6025h = (C6025h) m29139a(17, C6025h.class);
                                if (c6025h != null) {
                                    c6025h.m29380b(c4323a.m19134b("paramA"));
                                }
                                return null;
                            case 1025:
                                m29197b(c4323a);
                                return null;
                            case 1026:
                                C5476q c5476q = (C5476q) ((C5978b) this.f22320i).m25968b(C5476q.class);
                                if (c5476q != null) {
                                    C5863a value = c5476q.m26581g().getValue();
                                    m29189j((value == null || !value.m28559c() || value.m28557a() == null) ? false : true);
                                }
                                return null;
                            case 1027:
                                m29155a((C5203a) c4323a.m19127a("paramA"));
                                return null;
                            default:
                                return super.mo19154a(c4323a);
                        }
                }
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGLeftBucketComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: n */
    public boolean mo27919n() {
        return false;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        C5476q c5476q = (C5476q) ((C5978b) this.f22320i).m25968b(C5476q.class);
        C5609v c5609v = (C5609v) ((C5978b) this.f22320i).mo25969c(C5609v.class);
        if (c5476q != null) {
            c5476q.m26579e().observe(this, new C5986b());
        }
        if (c5609v != null) {
            c5609v.m27343e().observe(this, new C5987c());
        }
        this.f28231G.m27093e().observe(this, new C5988d());
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.comapi.base.InterfaceC4542b
    public void update(C4543c c4543c, int i10, int i11, Object obj) {
        C6017c c6017c;
        super.update(c4543c, i10, i11, obj);
        if (i10 == 2 && i11 == 518 && (c6017c = (C6017c) m29139a(40, C6017c.class)) != null) {
            c6017c.m29342x();
        }
    }

    /* JADX INFO: renamed from: h */
    private void m29181h(int i10) {
        C6017c c6017c;
        if (i10 != 11 || (c6017c = (C6017c) m29139a(40, C6017c.class)) == null) {
            return;
        }
        c6017c.m29343y();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent, com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        View view;
        super.mo19427e();
        Runnable runnable = this.f28229E;
        if (runnable == null || (view = this.f34646k) == null) {
            return;
        }
        view.removeCallbacks(runnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent, com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        C6016b c6016b = (C6016b) m29139a(41, C6016b.class);
        if (c6016b != null) {
            c6016b.m29337a(this);
        }
        C5503c c5503c = (C5503c) ((C5978b) m21129l()).mo25969c(C5503c.class);
        if (c5503c != null) {
            c5503c.m26832e().observe(this, new C5985a());
        }
    }

    /* JADX INFO: renamed from: i */
    private void m29184i(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "reloadItem: " + C7050b.m37580a(i10));
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (view != null) {
            View viewFindViewById = view.findViewById(C4662R.id.nsdk_rg_left_bucket);
            this.f28230F = view.findViewById(C4662R.id.bnav_rg_right_panel);
            this.f28220u = (BNViewPriorityBucket) viewFindViewById.findViewById(C4662R.id.nsdk_rg_left_top_bucket);
            if (this.f28215A) {
                this.f28221v = (BNViewPriorityBucket) viewFindViewById.findViewById(C4662R.id.nsdk_rg_left_bottom_bucket);
            }
            return viewFindViewById;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38117c()) {
            return null;
        }
        enumC7268i.m38116c(this.f22318g, "onContentViewCreate: parentModuleContentView is null ");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m29197b(C4323a c4323a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleEnlargeMapVisibleChange:" + c4323a);
        }
        boolean zM19134b = c4323a.m19134b("paramA");
        boolean zM19134b2 = c4323a.m19134b("paramB");
        if (zM19134b) {
            m29182h(zM19134b2);
        } else {
            m29178g(zM19134b2);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent, com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        m29186i(true);
        if (((C5978b) this.f22320i).m26186K() || !((C5978b) this.f22320i).m29106a0()) {
            return;
        }
        m29161a(true, false);
    }

    /* JADX INFO: renamed from: a */
    private void m29154a(int i10, C4323a c4323a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshBtnVisible: " + C7050b.m37580a(i10) + SystemInfoUtil.COMMA + c4323a);
        }
        if (i10 != 2) {
            if (i10 == 10) {
                m29187i0();
                return;
            } else {
                if (i10 != 40) {
                    return;
                }
                m29183h0();
                return;
            }
        }
        C6056a c6056a = (C6056a) m29139a(2, C6056a.class);
        if (c6056a != null) {
            c6056a.refreshVisible();
        }
        C6010b c6010b = (C6010b) m29139a(38, C6010b.class);
        if (c6010b != null) {
            c6010b.refreshVisible();
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.module.pronavi.msg.InterfaceC5259c
    /* JADX INFO: renamed from: a */
    public int[] mo25026a() {
        return new int[]{4464, 4415, 4432, 4172};
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.module.pronavi.msg.InterfaceC5259c
    /* JADX INFO: renamed from: a */
    public void mo25025a(Message message) {
        super.mo25025a(message);
        int i10 = message.what;
        if (i10 == 4172) {
            m29181h(message.arg1);
        } else if (i10 == 4415) {
            m29192k(C6558c.m32713a().m32715a(message.arg1 == 1));
        } else {
            if (i10 != 4464) {
                return;
            }
            m29168d(message);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent
    /* JADX INFO: renamed from: a */
    public int mo29138a(int i10, int i11, C4723c c4723c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "getMarginBottom: " + i10 + SystemInfoUtil.COMMA + i11 + ", " + c4723c);
        }
        int dimensionPixelSize = C7255b0.m38005s() ? 0 : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_control_panel_bottom_margin);
        if (((C5978b) this.f22320i).m26186K()) {
            dimensionPixelSize += C7050b.m37588c((C5978b) this.f22320i);
        }
        int iM35320m = dimensionPixelSize + C6851a.m35113X1().m35320m();
        if (i10 == 2) {
            if (!c4723c.m21267b()) {
                if (c4723c.f22387a == 3) {
                    return i11;
                }
                return i11 + (c4723c.m21273g(true) ? C7050b.m37606n() : 0);
            }
        } else if (i10 == 3 && c4723c.m21273g(true)) {
            return C7050b.m37606n();
        }
        return iM35320m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m29160a(BNViewPriorityBucket bNViewPriorityBucket) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleViewGland: " + bNViewPriorityBucket);
        }
        if (bNViewPriorityBucket == null) {
            return;
        }
        int bottomVisibleSize = bNViewPriorityBucket.getBottomVisibleSize();
        int goneByPrioritySize = bNViewPriorityBucket.getGoneByPrioritySize();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleViewGland bottomVisibleSize: " + bottomVisibleSize + ",goneByPrioritySize: " + goneByPrioritySize);
        }
        if (bottomVisibleSize == 0 && goneByPrioritySize == 0) {
            return;
        }
        int iIntValue = RGImageTextBtn.f29492c.m31178a(((C5978b) this.f22320i).mo26199o()).m95609d().intValue();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleViewGland: itemHeight:" + iIntValue);
        }
        int height = (this.f34646k.getHeight() - this.f34646k.getPaddingTop()) - this.f34646k.getPaddingBottom();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleViewGland bucketRemainHeight: " + height);
        }
        int childCount = bNViewPriorityBucket.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = bNViewPriorityBucket.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                Object tag = childAt.getTag();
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
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(this.f22318g, "handleViewGland bucketRemainHeight: " + height);
        }
        if (height < 0) {
            if (enumC7268i2.m38120d()) {
                int i11 = (-height) / iIntValue;
                if (height % iIntValue != 0) {
                    i11++;
                }
                enumC7268i2.m38122e(this.f22318g, "handleViewGland goneSize : " + i11);
            }
            bNViewPriorityBucket.goneBottomItemByPriority();
            return;
        }
        if (height > iIntValue) {
            int i12 = height / iIntValue;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "handleViewGland visibleSize : " + i12);
            }
            bNViewPriorityBucket.recoverBottomForPriorityGone(i12);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m29161a(boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "setBucketMarginLeftForLandEnlarge: " + z10 + ", " + z11);
        }
        if (this.f34646k == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(this.f22318g, "setBucketMarginLeftForLandEnlarge: mContentView is null");
                return;
            }
            return;
        }
        int iM29171e = m29171e(z10);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "setBucketMarginLeftForLandEnlarge: " + iM29171e);
        }
        View view = this.f28230F;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams.leftMargin != iM29171e) {
                    marginLayoutParams.leftMargin = iM29171e;
                    this.f28230F.requestLayout();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m29155a(C5203a c5203a) {
        C6085b c6085b;
        if (!m29162a0() || (c6085b = (C6085b) ((C5978b) m21129l()).mo25969c(C6085b.class)) == null) {
            return;
        }
        c6085b.m29640a(c5203a);
    }
}
