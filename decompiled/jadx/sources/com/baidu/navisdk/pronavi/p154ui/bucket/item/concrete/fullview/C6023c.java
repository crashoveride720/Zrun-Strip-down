package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.fullview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.mapapi.UIMsg;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.module.pronavi.model.C5248d;
import com.baidu.navisdk.p159ui.roadcondition.view.BNSmartRoadConditionLayout;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6875h0;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.data.p138vm.C5612w;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.fullview.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6023c extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private C6875h0 f28347i;

    /* JADX INFO: renamed from: j */
    private C5612w f28348j;

    /* JADX INFO: renamed from: k */
    private LifecycleOwner f28349k;

    /* JADX INFO: renamed from: l */
    private int f28350l;

    /* JADX INFO: renamed from: m */
    private boolean f28351m;

    /* JADX INFO: renamed from: n */
    private boolean f28352n;

    /* JADX INFO: renamed from: o */
    private InterfaceC1017b0 f28353o;

    /* JADX INFO: renamed from: p */
    private InterfaceC1017b0 f28354p;

    /* JADX INFO: renamed from: q */
    private InterfaceC1017b0 f28355q;

    /* JADX INFO: renamed from: r */
    private InterfaceC1017b0 f28356r;

    /* JADX INFO: renamed from: s */
    private InterfaceC1017b0 f28357s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.fullview.c$a */
    public class a implements InterfaceC1017b0<Boolean> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a("RoadConditionView", "hasRoadConditionData: " + C6023c.this.f28351m + "->" + bool);
            }
            if (C6023c.this.f28351m) {
                return;
            }
            C6023c.this.f28351m = true;
            C6023c.this.refreshVisible();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.fullview.c$b */
    public class b implements InterfaceC1017b0<Integer> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (num != null) {
                C6023c.this.f28350l = num.intValue();
            }
            C6023c.this.refreshVisible();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.fullview.c$c */
    public class c implements InterfaceC1017b0<Double> {
        public c() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Double d10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RoadConditionView", "bindRoadConditionVM: carProgress = " + d10);
            }
            if (C6023c.this.f28347i != null) {
                C6023c.this.f28347i.m35663a(d10.doubleValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.fullview.c$d */
    public class d implements InterfaceC1017b0<List<C4912r>> {
        public d() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<C4912r> list) {
            if (C6023c.this.f28347i != null) {
                C6023c.this.f28347i.m35666b(list);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.fullview.c$e */
    public class e implements InterfaceC1017b0<List<C5248d>> {
        public e() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<C5248d> list) {
            if (C6023c.this.f28347i != null) {
                C6023c.this.f28347i.m35665a(list);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.fullview.c$f */
    public class f implements InterfaceC1017b0<C5248d> {
        public f() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5248d c5248d) {
            if (C6023c.this.f28347i == null) {
                return;
            }
            C6023c c6023c = C6023c.this;
            if (c5248d == null) {
                c6023c.f28347i.m35662S();
            } else {
                c6023c.f28347i.m35664a(c5248d);
            }
        }
    }

    public C6023c(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        this.f28350l = BNCommSettingManager.getInstance().getIsShowMapSwitch();
        this.f28351m = false;
        this.f28352n = false;
        this.f28353o = new b();
        this.f28354p = new c();
        this.f28355q = new d();
        this.f28356r = new e();
        this.f28357s = new f();
        this.f28348j = (C5612w) c5978b.mo25969c(C5612w.class);
        this.f28349k = C6784b.m34169g0().m34231h();
        this.f28348j.m27365h().observe(this.f28349k, this.f28353o);
        this.f28348j.m27364g().observe(this.f28349k, new a());
    }

    /* JADX INFO: renamed from: e */
    private boolean m29367e(int i10) {
        int isShowMapSwitch = BNCommSettingManager.getInstance().getIsShowMapSwitch();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoadConditionView", "isShowRoadBar:mapSwitch " + isShowMapSwitch);
        }
        return isShowMapSwitch == i10;
    }

    /* JADX INFO: renamed from: y */
    private void m29368y() {
        this.f28348j.m27362e().observe(this.f28349k, this.f28354p);
        this.f28348j.m27366i().observe(this.f28349k, this.f28355q);
        this.f28348j.m27367j().observe(this.f28349k, this.f28356r);
        this.f28348j.m27368k().observe(this.f28349k, this.f28357s);
    }

    /* JADX INFO: renamed from: z */
    private void m29369z() {
        this.f28348j.m27362e().removeObserver(this.f28354p);
        this.f28348j.m27366i().removeObserver(this.f28355q);
        this.f28348j.m27367j().removeObserver(this.f28356r);
        this.f28348j.m27367j().removeObserver(this.f28357s);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        BNSmartRoadConditionLayout bNSmartRoadConditionLayout = new BNSmartRoadConditionLayout(context);
        bNSmartRoadConditionLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f28347i = new C6875h0(this.f28270a, context, bNSmartRoadConditionLayout);
        List<C4912r> value = this.f28348j.m27366i().getValue();
        if (value != null && !value.isEmpty()) {
            this.f28347i.m35666b(value);
        }
        bNSmartRoadConditionLayout.setTag("RoadConditionView");
        return bNSmartRoadConditionLayout;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        if (i10 != 2) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_left);
        }
        return 0;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoadConditionView", "visibility start: " + this.f28270a.m26197m());
        }
        if (!this.f28351m) {
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a("RoadConditionView", "visibility: not hasRoadConditionData");
            }
            return 8;
        }
        if (this.f28352n) {
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a("RoadConditionView", "visibility: isNeedHide4Height");
            }
            return 8;
        }
        if (this.f28350l != 1) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RoadConditionView", "visibility: not roadbar");
            }
            return 8;
        }
        if (C6828x.m34987a().f32543A) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RoadConditionView", "visibility: mIsForceSwitchPanelShow");
            }
            return 8;
        }
        if (m29266i()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RoadConditionView", "visibility: isHideRoadConditionMiniMap");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y() || C6929b0.m36405D().m36445n() || this.f28270a.m29115f0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RoadConditionView", "showMapSwitchOrRoadBar-> return ! isBrowseState: " + RouteGuideFSM.getInstance().isBrowseState() + ", isEnlargeOrColladaShow:" + C6828x.m34987a().m35354u0() + ", isYawing: " + C6929b0.m36405D().m36456y() + ", isFakeYawing: " + C6929b0.m36405D().m36445n() + ", isRoused: " + this.f28270a.m29115f0());
            }
            return 8;
        }
        if (!C6784b.m34169g0().m34171A()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RoadConditionView", "showMapSwitchOrRoadBar: hasCalcRoute not ok");
            }
            return 8;
        }
        if (C6828x.m34987a().m35366y0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RoadConditionView", "visibility:isFuzzyMode ");
            }
            return 8;
        }
        if (C6828x.m34987a().m35184N0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RoadConditionView", "visibility: isVdrFuzzyMode");
            }
            return 8;
        }
        if (m29257a(RGFSMTable.FsmState.Fullview)) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RoadConditionView", "visibility: Fullview");
            }
            return 8;
        }
        C5701c c5701c = (C5701c) this.f28270a.mo25969c(C5701c.class);
        if (c5701c != null && Boolean.TRUE.equals(c5701c.m27854e().getValue())) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RoadConditionView", "getVisibility: isShowJPanelView");
            }
            return 8;
        }
        if (this.f28350l != 1) {
            return 8;
        }
        if (!enumC7268i.m38120d()) {
            return 0;
        }
        enumC7268i.m38122e("RoadConditionView", "visibility: set road bar");
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public void m29370d(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoadConditionView", "updateHeight: " + i10);
        }
        if (this.f28347i == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RoadConditionView", "updateHeight: mRoadConditionView null");
                return;
            }
            return;
        }
        View view = getView();
        if (view == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RoadConditionView", "updateHeight: view == null");
                return;
            }
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoadConditionView", "updateHeight: curHeight:" + marginLayoutParams.height + ", need:" + i10);
        }
        if (marginLayoutParams.height != i10) {
            marginLayoutParams.height = i10;
            view.requestLayout();
            boolean z10 = i10 < 100;
            this.f28352n = z10;
            if (z10) {
                if (isVisible()) {
                    refreshVisible();
                }
            } else {
                if (isVisible()) {
                    return;
                }
                refreshVisible();
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: m */
    public boolean mo29270m() {
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        super.onVisibleChange(i10);
        if (i10 != 8) {
            m29368y();
            if (i10 == 0 && this.f28270a.m26186K() && this.f28270a.m29105a("RGNormalLaneLineComponent", 10001)) {
                this.f28270a.m20786j().m19141e("RGBucketGroupComponent").m19123a(UIMsg.m_AppUI.V_WM_PERMCHECK).m19126a();
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoadConditionView", "onVisibleChange gone");
        }
        this.f28352n = false;
        if (m29367e(1)) {
            return;
        }
        removeFromParent();
        C6875h0 c6875h0 = this.f28347i;
        if (c6875h0 != null) {
            c6875h0.mo23860b();
            this.f28347i = null;
        }
        setView(null);
        m29369z();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.BrowseMap, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }

    /* JADX INFO: renamed from: x */
    public boolean m29371x() {
        return this.f28347i != null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public void mo29255a(boolean z10) {
        super.mo29255a(z10);
        C6875h0 c6875h0 = this.f28347i;
        if (c6875h0 != null) {
            c6875h0.mo23857a(z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo29251a() {
        C6875h0 c6875h0 = this.f28347i;
        if (c6875h0 != null) {
            return c6875h0.m35661R();
        }
        return null;
    }
}
