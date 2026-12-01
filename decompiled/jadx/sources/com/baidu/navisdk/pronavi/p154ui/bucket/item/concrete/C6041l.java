package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.mapapi.UIMsg;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4721a;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.ViewOnClickListenerC6887l;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.pronavi.data.p138vm.C5534j;
import com.baidu.navisdk.pronavi.data.p138vm.C5537k;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.l */
/* JADX INFO: loaded from: classes2.dex */
public class C6041l extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private boolean f28386i;

    /* JADX INFO: renamed from: j */
    private ViewGroup f28387j;

    /* JADX INFO: renamed from: k */
    private ViewOnClickListenerC6887l f28388k;

    /* JADX INFO: renamed from: l */
    private final C5537k f28389l;

    /* JADX INFO: renamed from: m */
    private final C5534j f28390m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC1017b0<Boolean> f28391n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC1017b0<ArrayList<C5249e>> f28392o;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.l$a */
    public class a implements InterfaceC1017b0<Boolean> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            C6041l.this.m29430d(bool != null && bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.l$b */
    public class b implements InterfaceC1017b0<ArrayList<C5249e>> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<C5249e> arrayList) {
            boolean z10;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ServiceAreaPanel", "onChanged ServiceAreaPanel showdata: " + arrayList);
            }
            if (C6041l.this.f28388k == null && C6041l.this.f28387j != null) {
                C6041l c6041l = C6041l.this;
                c6041l.f28388k = new ViewOnClickListenerC6887l(((AbstractC6005a) c6041l).f28270a, C6041l.this.f28387j, C5121a.m23683e().m23689b());
            }
            boolean zIsEmpty = arrayList.isEmpty();
            C6041l c6041l2 = C6041l.this;
            if (zIsEmpty) {
                c6041l2.m29438z();
                return;
            }
            if (c6041l2.f28390m == null || !C6041l.this.f28390m.m26956f()) {
                if (C6041l.this.f28388k != null) {
                    C6041l.this.f28388k.m35801a(new ArrayList());
                }
                z10 = false;
            } else {
                C6041l.this.m29423D();
                if (C6041l.this.f28388k != null) {
                    C6041l.this.f28388k.m35801a(arrayList);
                    C6041l.this.f28388k.m35800V();
                }
                z10 = true;
            }
            C6041l.this.m29435c(z10);
        }
    }

    public C6041l(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        this.f28386i = false;
        this.f28391n = new a();
        this.f28392o = new b();
        C5537k c5537k = (C5537k) c5978b.mo25969c(C5537k.class);
        this.f28389l = c5537k;
        if (c5537k != null) {
            this.f28386i = c5537k.m26962e();
        }
        this.f28390m = (C5534j) c5978b.mo25969c(C5534j.class);
    }

    /* JADX INFO: renamed from: B */
    private boolean m29421B() {
        if (BNCommSettingManager.getInstance().isShowHighSpeedPanel() && BNSettingManager.isHighwayEnable() && !C6813d.m34556K().m34633l()) {
            return !RouteGuideFSM.getInstance().isBrowseState();
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    private boolean m29422C() {
        return this.f28274e != 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m29423D() {
        ArrayList<C5249e> arrayListM26468a;
        C5466i c5466i = (C5466i) this.f28270a.m25968b(C5466i.class);
        try {
            arrayListM26468a = c5466i.m26468a(true);
        } catch (Exception e10) {
            if (EnumC7268i.PRO_NAV.m38117c()) {
                EnumC7268i.PRO_NAV.m38108a("showArriveServiceAreaRemind", e10);
            }
            arrayListM26468a = null;
        }
        if (c5466i == null || arrayListM26468a == null || arrayListM26468a.isEmpty()) {
            return;
        }
        C5249e c5249e = arrayListM26468a.get(0);
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("showArriveServiceAreaRemind-> isSubscribed: ");
            sb2.append(c5249e.m24893w());
            sb2.append(", RemainDist= ");
            sb2.append(c5249e.m24883m());
            sb2.append(", bean.getId()= ");
            sb2.append(c5249e.m24878i());
            sb2.append(", mAlreadyRemindAreaId= ");
            sb2.append(c5466i.m26479c() == null ? "null" : c5466i.m26479c());
            LogUtil.m37974e("ServiceAreaPanel", sb2.toString());
        }
        if (!c5249e.m24893w() || c5249e.m24883m() > 2000) {
            return;
        }
        if ((C7283p0.m38228d(c5466i.m26479c()) || !c5466i.m26479c().equals(c5249e.m24878i())) && C6784b.m34169g0().m34236m() != null && C6784b.m34169g0().m34236m().m37245b().m34516a(c5249e)) {
            c5466i.m26476b(c5249e.m24878i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m29430d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38116c("ServiceAreaPanel", "refreshVisible: " + z10);
        }
        this.f28386i = z10;
        if (z10 && isVisible()) {
            return;
        }
        refreshVisible();
    }

    /* JADX INFO: renamed from: A */
    public boolean m29432A() {
        ViewOnClickListenerC6887l viewOnClickListenerC6887l = this.f28388k;
        if (viewOnClickListenerC6887l != null) {
            return viewOnClickListenerC6887l.mo23778f();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m29433a(Configuration configuration) {
        C5534j c5534j;
        if (this.f28388k != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ServiceAreaPanel", "serviceAreaOrientationChange: " + configuration.orientation);
            }
            this.f28388k.mo23854a(this.f28387j, configuration.orientation);
            if (this.f28386i && (c5534j = this.f28390m) != null && c5534j.m26956f()) {
                ArrayList<C5249e> arrayListM26954d = this.f28390m.m26954d();
                if (arrayListM26954d == null) {
                    arrayListM26954d = new ArrayList<>();
                }
                ViewOnClickListenerC6887l viewOnClickListenerC6887l = this.f28388k;
                if (viewOnClickListenerC6887l != null) {
                    viewOnClickListenerC6887l.m35801a(arrayListM26954d);
                }
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        if (i10 != 2) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_9dp);
        }
        return 0;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        if (m29267j()) {
            return 8;
        }
        if (C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ServiceAreaPanel", "getVisibility: isYawing");
            }
            return 8;
        }
        if (this.f28270a.m29115f0()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("ServiceAreaPanel", "getVisibility: isRoused");
            }
            return 8;
        }
        C5701c c5701c = (C5701c) this.f28270a.mo25969c(C5701c.class);
        if (c5701c == null || !Boolean.TRUE.equals(c5701c.m27854e().getValue())) {
            return this.f28386i ? 0 : 8;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("ServiceAreaPanel", "getVisibility: isShowJPanelView");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: l */
    public boolean mo29269l() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: m */
    public boolean mo29270m() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        ViewGroup viewGroup;
        super.onVisibleChange(i10);
        if (i10 == 0 && this.f28270a.m26186K() && m29422C() && this.f28270a.m29105a("RGNormalLaneLineComponent", 10001)) {
            this.f28270a.m20786j().m19141e("RGBucketGroupComponent").m19123a(UIMsg.m_AppUI.V_WM_PERMCHECK).m19126a();
        }
        if (i10 != 0 || (viewGroup = (ViewGroup) getView()) == null || viewGroup.getChildCount() != 0 || this.f28388k == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ServiceAreaPanel", "showServiceAreaPanel：" + this.f28270a.mo26199o());
        }
        this.f28388k.mo23854a(viewGroup, this.f28270a.mo26199o());
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: p */
    public boolean mo28709p() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.BrowseMap, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: r */
    public void mo28711r() {
        super.mo28711r();
        C5537k c5537k = this.f28389l;
        if (c5537k != null && this.f28271b != null) {
            c5537k.m26961d().observe(this.f28271b, this.f28391n);
        }
        C5534j c5534j = this.f28390m;
        if (c5534j == null || this.f28271b == null) {
            return;
        }
        c5534j.m26955e().observe(this.f28271b, this.f28392o);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: s */
    public void mo29273s() {
        super.mo29273s();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ServiceAreaPanel", "onResume");
        }
        ViewOnClickListenerC6887l viewOnClickListenerC6887l = this.f28388k;
        if (viewOnClickListenerC6887l != null) {
            viewOnClickListenerC6887l.onResume();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: t */
    public void mo29274t() {
        super.mo29274t();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ServiceAreaPanel", "onSizeChange");
        }
        ViewOnClickListenerC6887l viewOnClickListenerC6887l = this.f28388k;
        if (viewOnClickListenerC6887l != null) {
            viewOnClickListenerC6887l.mo23840Q();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: u */
    public void mo28712u() {
        super.mo28712u();
        C5537k c5537k = this.f28389l;
        if (c5537k != null && this.f28391n != null) {
            c5537k.m26961d().removeObserver(this.f28391n);
        }
        C5534j c5534j = this.f28390m;
        if (c5534j == null || this.f28271b == null) {
            return;
        }
        c5534j.m26955e().removeObserver(this.f28392o);
    }

    /* JADX INFO: renamed from: x */
    public void m29436x() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ServiceAreaPanel", "clearFirstGuideTip");
        }
        ViewOnClickListenerC6887l viewOnClickListenerC6887l = this.f28388k;
        if (viewOnClickListenerC6887l != null) {
            viewOnClickListenerC6887l.m35796R();
        }
    }

    /* JADX INFO: renamed from: y */
    public InterfaceC4721a m29437y() {
        return this.f28388k;
    }

    /* JADX INFO: renamed from: z */
    public void m29438z() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ServiceAreaPanel", "hideServiceAreaView");
        }
        C5537k c5537k = (C5537k) this.f28270a.mo25969c(C5537k.class);
        if (c5537k != null) {
            c5537k.m26960a(false);
        }
        ViewOnClickListenerC6887l viewOnClickListenerC6887l = this.f28388k;
        if (viewOnClickListenerC6887l != null) {
            viewOnClickListenerC6887l.mo23851a();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: e */
    public boolean mo29262e() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m29434b(boolean z10) {
        ViewOnClickListenerC6887l viewOnClickListenerC6887l = this.f28388k;
        if (viewOnClickListenerC6887l != null) {
            viewOnClickListenerC6887l.m35802d(z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (i10 == 2) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_9dp);
            marginLayoutParams.leftMargin = dimensionPixelSize;
            marginLayoutParams.rightMargin = dimensionPixelSize;
            marginLayoutParams.topMargin = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_4dp);
        } else {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        }
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.f28387j = relativeLayout;
        relativeLayout.setLayoutParams(marginLayoutParams);
        return this.f28387j;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public int mo28703a(int i10, int i11) {
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp);
    }

    /* JADX INFO: renamed from: c */
    public void m29435c(boolean z10) {
        ViewGroup viewGroup;
        if (!m29421B()) {
            LogUtil.m37974e("ServiceAreaPanel", "showServiceAreaView->  not isCanShowServiceAreaView");
            return;
        }
        if (this.f28270a.m29106a0()) {
            LogUtil.m37974e("ServiceAreaPanel", "showServiceAreaView->  is showing enlarge road map");
            return;
        }
        C5537k c5537k = (C5537k) this.f28270a.mo25969c(C5537k.class);
        if (c5537k != null) {
            c5537k.m26960a(z10);
        }
        if (this.f28388k == null && (viewGroup = this.f28387j) != null) {
            this.f28388k = new ViewOnClickListenerC6887l(this.f28270a, viewGroup, C5121a.m23683e().m23689b());
        }
        ViewOnClickListenerC6887l viewOnClickListenerC6887l = this.f28388k;
        if (viewOnClickListenerC6887l == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ServiceAreaPanel", "showServiceAreaView: mHighwayServiceAreaView == null");
                return;
            }
            return;
        }
        if (!viewOnClickListenerC6887l.mo23778f()) {
            this.f28388k.mo23955g();
        } else {
            LogUtil.m37974e("ServiceAreaPanel", "showServiceAreaView->  mHighwayServiceAreaView.isVisibility , return!");
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28707c(int i10, int i11) {
        if (this.f28270a.m26182G()) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_8dp);
        }
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp);
    }
}
