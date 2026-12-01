package com.baidu.navisdk.p159ui.routeguide.navicenter.impl;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4715c;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4719g;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4726k;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4734o;
import com.baidu.navisdk.model.datastruct.C4904j;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.offlinedata.BNOfflineDataManager;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.p159ui.routeguide.routeplan.C7028a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.data.p138vm.C5498d;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7015e implements InterfaceC4715c {

    /* JADX INFO: renamed from: a */
    private final WeakReference<BNavigatorLogic> f34123a;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.e$a */
    public class a extends AbstractC7013c {
        public a(AbstractC7015e abstractC7015e) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.impl.AbstractC7013c
        /* JADX INFO: renamed from: a */
        public boolean mo34120a() {
            return true;
        }
    }

    public AbstractC7015e(BNavigatorLogic bNavigatorLogic) {
        this.f34123a = new WeakReference<>(bNavigatorLogic);
    }

    /* JADX INFO: renamed from: d */
    private boolean m37283d(int i10, boolean z10) {
        C6784b.m34169g0().m34233j().m20786j().m19141e("BNVoiceService").m19123a(1).m19124a(Integer.valueOf(i10)).m19131b(Boolean.valueOf(z10)).m19126a();
        return true;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: A */
    public InterfaceC4726k mo21275A() {
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        if (c7008cM34236m != null) {
            return c7008cM34236m.m37255k();
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public InterfaceC4719g m37284B() {
        return new a(this);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: a */
    public boolean mo21284a(boolean z10) {
        C5978b c5978bM34245v;
        BNMapController bNMapController = BNMapController.getInstance();
        C6378a c6378a = C6378a.f29433a;
        GeoPoint geoPosByScreenPos = bNMapController.getGeoPosByScreenPos(c6378a.m31101e() / 2, c6378a.m31099d() / 2);
        C4904j c4904jM26017a = (geoPosByScreenPos != null && C4820j.m21710e() && BNOfflineDataManager.getInstance().isProvinceDataDownload(0)) ? C5412c.m26017a(geoPosByScreenPos, 0) : null;
        Context contextM20959a = C4665a.m20958c().m20959a();
        boolean zIsRoadCondOnOrOff = BNCommSettingManager.getInstance().isRoadCondOnOrOff();
        if (!z10 || zIsRoadCondOnOrOff) {
            if (!z10 && zIsRoadCondOnOrOff) {
                BNMapController.getInstance().showTrafficMap(false);
                BNCommSettingManager.getInstance().setRoadCondOnOff(false);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BaseProNaviImpl", "setRoadConditionEnable showTrafficMap false");
                }
                if (C4820j.m21710e()) {
                    TipTool.onCreateToastDialog(contextM20959a, C7080b.m37807g(C4662R.string.nsdk_string_rg_its_is_off));
                }
            }
        } else if (BNCommSettingManager.getInstance().isNaviRealHistoryITS()) {
            if (BNCommSettingManager.getInstance().isFirstItsOn() && !C7257c0.m38015b(contextM20959a, 1)) {
                BNCommSettingManager.getInstance().setFirstItsOn(false);
                if (C4820j.m21710e() && (c5978bM34245v = C6784b.m34169g0().m34245v()) != null) {
                    c5978bM34245v.m20786j().m19141e("RGDialogsComponent").m19123a(10007).m19126a();
                }
            }
            if (C7257c0.m38017d(contextM20959a)) {
                BNMapController.getInstance().showTrafficMap(true);
                BNCommSettingManager.getInstance().setRoadCondOnOff(true);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BaseProNaviImpl", "setRoadConditionEnable showTrafficMap true");
                }
                if (c4904jM26017a == null || BNMapController.getInstance().checkRoadConditionSupport(c4904jM26017a.f23348b)) {
                    if (C4820j.m21710e()) {
                        TipTool.onCreateToastDialog(contextM20959a, C7080b.m37807g(C4662R.string.nsdk_string_rg_its_real_is_on));
                    }
                    return true;
                }
                TipTool.onCreateToastDialog(contextM20959a, JarUtils.getResources().getString(C4662R.string.nsdk_string_its_online_missing_data));
            } else {
                TipTool.onCreateToastDialog(contextM20959a, C7080b.m37807g(C4662R.string.nsdk_string_rg_its_real_offline));
            }
        }
        return true;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: b */
    public boolean mo21288b(int i10) {
        if (i10 == 1 || i10 == 0 || i10 == 7 || i10 == 6) {
            BNCommSettingManager.getInstance().setDiyVoiceMode(i10);
            C6784b.m34169g0().m34228e0();
        }
        return true;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: c */
    public boolean mo21290c() {
        LogUtil.m37974e("BaseProNaviImpl", "refreshRoute ->");
        BNRouteGuider.getInstance().calcOtherRoute(2, 1);
        return true;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: e */
    public void mo21294e(boolean z10) {
        C6741d.m33915k().m33923b(1, z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: f */
    public int mo21295f() {
        return C6784b.m34169g0().m34243t();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: g */
    public boolean mo21297g() {
        return C6784b.m34169g0().m34242s();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: h */
    public boolean mo21298h() {
        LogUtil.m37974e("BaseProNaviImpl", "offlineToOnline ->");
        BNRouteGuider.getInstance().calcOtherRoute(2);
        return true;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: i */
    public String mo21299i() {
        C5498d c5498d;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5498d = (C5498d) c5978bM34245v.mo25969c(C5498d.class)) == null) {
            return null;
        }
        return c5498d.m26779d();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: j */
    public void mo21300j() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: k */
    public boolean mo21301k() {
        return C6741d.m33915k().m33922a(1);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: l */
    public void mo21302l() {
        if (this.f34123a.get() != null) {
            this.f34123a.get().m37193o();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: m */
    public void mo21303m() {
        if (this.f34123a.get() != null) {
            this.f34123a.get().m37128F0();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: n */
    public boolean mo21304n() {
        return C7050b.m37611s();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: o */
    public void mo21305o() {
        if (this.f34123a.get() != null) {
            this.f34123a.get().m37212x0();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: p */
    public boolean mo21306p() {
        return C6741d.m33915k().m33922a(1);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: q */
    public boolean mo21307q() {
        return C6929b0.m36405D().m36448q();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: r */
    public String mo21308r() {
        return RouteGuideFSM.getInstance().getLatestMap2DOr3DState();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: s */
    public Bundle mo21309s() {
        return C6929b0.m36405D().m36435g();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: t */
    public Bundle mo21310t() {
        return C6929b0.m36405D().m36437h();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: u */
    public int mo21311u() {
        return C6929b0.m36405D().m36441j();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: v */
    public void mo21312v() {
        C6741d.m33915k().m33921a();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: w */
    public void mo21313w() {
        if (this.f34123a.get() != null) {
            this.f34123a.get().m37122C0();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: x */
    public int mo21314x() {
        return C6929b0.m36405D().m36439i();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: y */
    public void mo21315y() {
        if (this.f34123a.get() != null) {
            this.f34123a.get().m37130G0();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: z */
    public InterfaceC4728m mo21316z() {
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        if (c7008cM34236m != null) {
            return c7008cM34236m.m37256l();
        }
        return null;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: e */
    public void mo21293e() {
        C6784b.m34169g0().m34219b0();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: f */
    public void mo21296f(boolean z10) {
        C6784b.m34169g0().m34221c(z10);
    }

    /* JADX INFO: renamed from: c */
    public boolean mo37266c(int i10, boolean z10) {
        return m37283d(i10, z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: c */
    public void mo21289c(boolean z10) {
        C6784b.m34169g0().m34224d(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: b */
    public void mo21285b(int i10, boolean z10) {
        C6784b.m34169g0().m34215b(i10, z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: b */
    public boolean mo21287b() {
        return C6741d.m33915k().m33929e();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: b */
    public void mo21286b(boolean z10) {
        C6741d.m33915k().m33916a(1, z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: d */
    public void mo21292d(boolean z10) {
        if (this.f34123a.get() != null) {
            this.f34123a.get().m37181g(z10);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: d */
    public Bitmap mo21291d() {
        return C6851a.m35113X1().m35337q();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: a */
    public void mo21279a(InterfaceC4734o interfaceC4734o) {
        C6784b.m34169g0().m34208a(interfaceC4734o);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: a */
    public boolean mo21281a(Bundle bundle) {
        return C6784b.m34169g0().m34218b(bundle);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: a */
    public Activity mo21276a() {
        return C6784b.m34169g0().m34220c();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: a */
    public void mo21277a(int i10, InterfaceC4719g interfaceC4719g) {
        if (interfaceC4719g == null) {
            interfaceC4719g = m37284B();
        }
        new C7028a().m37437a(i10, interfaceC4719g);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: a */
    public boolean mo21282a(RoutePlanNode routePlanNode, int i10) {
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("changeDestByOnline -> endNode=");
            sb2.append(routePlanNode != null ? routePlanNode.toString() : null);
            sb2.append(", entry= ");
            sb2.append(i10);
            LogUtil.m37974e("BaseProNaviImpl", sb2.toString());
        }
        return m37282a(routePlanNode, i10, 1);
    }

    /* JADX INFO: renamed from: a */
    private boolean m37282a(RoutePlanNode routePlanNode, int i10, int i11) {
        RGBaseLogicFrame rGBaseLogicFrameM34234k;
        RGRoutePlanFunc rGRoutePlanFunc;
        try {
            if (!C6784b.m34170h0() || (rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k()) == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) {
                return false;
            }
            return rGRoutePlanFunc.m28232a(routePlanNode, i10, i11);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("changeDestImpl -> ", e10);
                e10.printStackTrace();
            }
            return false;
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: a */
    public boolean mo21283a(String str, ArrayList<String> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add(str);
        if (arrayList == null || arrayList.size() == 0) {
            arrayList = new ArrayList<>();
            arrayList.add(C7269i0.m38129a(mo21276a().getApplicationContext()).m38134a(str, ""));
        }
        return C6822r.m34746h().m34755a(arrayList2, arrayList, 20, 0);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: a */
    public void mo21278a(int i10, boolean z10) {
        C6741d.m33915k().m33923b(i10, z10);
    }
}
