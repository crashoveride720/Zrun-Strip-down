package com.baidu.navisdk;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import com.baidu.baidunavis.baseline.BNOuterMapViewManager;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.navcore.p121ui.FragmentC4258a;
import com.baidu.navcore.p121ui.FragmentC4259b;
import com.baidu.navcore.p121ui.FragmentC4260c;
import com.baidu.navcore.tts.BaseTTSPlayer;
import com.baidu.navisdk.adapter.BNRoutePlanNode;
import com.baidu.navisdk.adapter.IBNRouteGuideManager;
import com.baidu.navisdk.adapter.IBNaviListener;
import com.baidu.navisdk.adapter.IBNaviViewListener;
import com.baidu.navisdk.adapter.impl.C4289c;
import com.baidu.navisdk.adapter.impl.base.BNaviAuthManager;
import com.baidu.navisdk.adapter.impl.base.EnumC4285a;
import com.baidu.navisdk.adapter.struct.BNavLineItem;
import com.baidu.navisdk.adapter.struct.BNaviLocation;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.model.datastruct.AbstractC4903i;
import com.baidu.navisdk.model.datastruct.C4874b0;
import com.baidu.navisdk.model.datastruct.C4875c;
import com.baidu.navisdk.model.datastruct.C4901g;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.module.pronavi.model.C5245a;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6799c;
import com.baidu.navisdk.p159ui.routeguide.model.RGLineItem;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7007b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comjni.tools.JNITools;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4520c implements InterfaceC4704l {

    /* JADX INFO: renamed from: a */
    private InterfaceC4704l.a f21695a;

    /* JADX INFO: renamed from: b */
    private InterfaceC4704l.b f21696b;

    /* JADX INFO: renamed from: com.baidu.navisdk.c$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ArrayList f21697a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4520c c4520c, String str, String str2, ArrayList arrayList) {
            super(str, str2);
            this.f21697a = arrayList;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4363b.m19402i().onLaneInfoUpdate(IBNaviListener.Action.SHOW, this.f21697a);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.c$b */
    public class b extends AbstractC7421f<String, String> {
        public b(C4520c c4520c, String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4363b.m19402i().onLaneInfoUpdate(IBNaviListener.Action.HIDE, null);
            return null;
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: A */
    public void mo19948A() {
        C4664f.m20956a().onBottomBarClick(IBNaviViewListener.Action.ContinueNavi);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: C */
    public void mo19949C() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: D */
    public void mo19950D() {
        EnumC4285a.INSTANCE.m18867a(43, 0, 0, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: E */
    public void mo19951E() {
        IBNRouteGuideManager.RefreshRouteListener refreshRouteListenerM18905c = C4289c.m18889f().m18905c();
        if (refreshRouteListenerM18905c != null) {
            refreshRouteListenerM18905c.onFail();
            C4289c.m18889f().m18901a((IBNRouteGuideManager.RefreshRouteListener) null);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: F */
    public int mo19952F() {
        return BNSettingManager.getViaPointCount();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: G */
    public void mo19953G() {
        C4363b.m19402i().onMapStateChange(IBNaviListener.MapStateMode.BROWSE);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: H */
    public void mo19954H() {
        C4363b.m19402i().onArriveDestination();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: J */
    public boolean mo19955J() {
        return false;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: L */
    public void mo19956L() {
        C4664f.m20956a().onRefreshBtnClick();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: N */
    public long mo19957N() {
        return BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().getMapId();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: Q */
    public boolean mo19958Q() {
        return false;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: S */
    public String mo19959S() {
        return BNaviAuthManager.getInstance().getToken();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: T */
    public boolean mo19960T() {
        return false;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: U */
    public boolean mo19961U() {
        if (C4820j.m21710e()) {
            return true;
        }
        return BNaviAuthManager.getInstance().hasNewEnergyPermission();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: V */
    public boolean mo19962V() {
        return false;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: W */
    public void mo19963W() {
        C4363b.m19402i().onHighWayInfoUpdate(IBNaviListener.Action.HIDE, C4363b.m19402i().m19403a());
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: X */
    public void mo19964X() {
        C4664f.m20956a().onMapMoved();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: Y */
    public boolean mo19965Y() {
        return false;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19980a(List<RGLineItem> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(new BNavLineItem(list.get(i10)));
        }
        C7418c.m39119a().mo18732a((AbstractC7421f) new a(this, "onLaneInfoShow-".concat(getClass().getSimpleName()), null, arrayList), new C7420e(99, 0));
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: b */
    public long[] mo19986b(boolean z10) {
        if (C6799c.m34298f().m34302b() == 0 && C6799c.m34298f().m34305d() == 0) {
            return null;
        }
        return new long[]{C6799c.m34298f().m34302b(), C6799c.m34298f().m34305d()};
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: b0 */
    public void mo19987b0() {
        C4664f.m20956a().onBottomBarClick(IBNaviViewListener.Action.OpenSetting);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: c */
    public void mo19989c(Activity activity, String str, Bundle bundle) {
        C4363b.m19402i().m19405a(activity, str, bundle, IBNaviListener.Action.SHOW);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: d */
    public void mo19993d(String str) {
        C4363b.m19402i().onStartYawing(str);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: e */
    public void mo19997e(boolean z10) {
        C4664f.m20956a().onFullViewWindowClick(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: e0 */
    public Rect mo19998e0() {
        return null;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: f */
    public void mo20000f(boolean z10) {
        C4363b.m19402i().onAutoScaleChanged(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: g */
    public void mo20001g() {
        IBNRouteGuideManager.ChangeRouteListener changeRouteListenerM18904b = C4289c.m18889f().m18904b();
        if (changeRouteListenerM18904b != null) {
            changeRouteListenerM18904b.onFail();
            C4289c.m18889f().m18900a((IBNRouteGuideManager.ChangeRouteListener) null);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: h */
    public void mo20003h(boolean z10) {
        C4363b.m19402i().onCarLogoToEndRedLineChanged(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: h0 */
    public boolean mo20004h0() {
        return false;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: i */
    public void mo20006i(boolean z10) {
        C4664f.m20956a().onFullViewButtonClick(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    public boolean isNodeClick() {
        return BNSettingManager.isNodeClick();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: j */
    public void mo20007j() {
        IBNRouteGuideManager.RefreshRouteListener refreshRouteListenerM18905c = C4289c.m18889f().m18905c();
        if (refreshRouteListenerM18905c != null) {
            refreshRouteListenerM18905c.onSuccess();
            C4289c.m18889f().m18901a((IBNRouteGuideManager.RefreshRouteListener) null);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: j0 */
    public boolean mo20010j0() {
        return false;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: k */
    public boolean mo20011k() {
        return BaseTTSPlayer.m18755j().m18764c() != null;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: k0 */
    public void mo20012k0() {
        this.f21695a = null;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: l */
    public void mo20013l() {
        C4363b.m19402i().onHighWayInfoUpdate(IBNaviListener.Action.UPDATE, C4363b.m19402i().m19403a());
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: l0 */
    public boolean mo20015l0() {
        if (C4820j.m21710e()) {
            return true;
        }
        return BNaviAuthManager.getInstance().hasMapTrafficLightPermission();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: m */
    public boolean mo20017m() {
        if (C4820j.m21710e()) {
            return true;
        }
        return BNaviAuthManager.getInstance().hasDynamicDataPermission();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: m0 */
    public void mo20018m0() {
        IBNRouteGuideManager.ChangeRouteListener changeRouteListenerM18904b = C4289c.m18889f().m18904b();
        if (changeRouteListenerM18904b != null) {
            changeRouteListenerM18904b.onSuccess();
            C4289c.m18889f().m18900a((IBNRouteGuideManager.ChangeRouteListener) null);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: n */
    public void mo20019n(int i10) {
        C4363b.m19402i().onVoiceModeChanged(i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: n0 */
    public InterfaceC4704l.b mo20020n0() {
        return this.f21696b;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: o */
    public void mo20021o(int i10) {
        C4363b.m19402i().onMainSideBridgeUpdate(i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: o0 */
    public InterfaceC4704l.a mo20022o0() {
        return this.f21695a;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    public boolean onBackPressed() {
        if (C7007b.m37235b().m37239a(FragmentC4260c.class.getName())) {
            C7007b.m37235b().m37237a();
            return true;
        }
        if (C7007b.m37235b().m37239a(FragmentC4259b.class.getName())) {
            C7007b.m37235b().m37237a();
            return true;
        }
        if (!C7007b.m37235b().m37239a(FragmentC4258a.class.getName())) {
            return false;
        }
        C7007b.m37235b().m37237a();
        return true;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    public void onLocationChange(C4906l c4906l) {
        if (c4906l != null) {
            BNaviLocation bNaviLocation = new BNaviLocation();
            if (SDKInitializer.getCoordType().equals(CoordType.BD09LL)) {
                LatLng latLngWgsToBaidu = CoordTrans.wgsToBaidu(new LatLng(c4906l.f23358a, c4906l.f23359b));
                bNaviLocation.latitude = latLngWgsToBaidu.latitude;
                bNaviLocation.longitude = latLngWgsToBaidu.longitude;
            } else {
                Bundle bundleWgs84ToGcj02 = JNITools.Wgs84ToGcj02(c4906l.f23359b, c4906l.f23358a);
                bNaviLocation.latitude = bundleWgs84ToGcj02.getDouble("LLy");
                bNaviLocation.longitude = bundleWgs84ToGcj02.getDouble("LLx");
            }
            bNaviLocation.accuracy = c4906l.f23363f;
            bNaviLocation.altitude = c4906l.f23365h;
            bNaviLocation.direction = c4906l.f23362e;
            bNaviLocation.speed = c4906l.f23360c;
            bNaviLocation.time = c4906l.f23367j;
            C4363b.m19402i().onLocationChange(bNaviLocation);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    public void onNoNewRoute() {
        IBNRouteGuideManager.RefreshRouteListener refreshRouteListenerM18905c = C4289c.m18889f().m18905c();
        if (refreshRouteListenerM18905c != null) {
            refreshRouteListenerM18905c.onNoNewRoute();
            C4289c.m18889f().m18901a((IBNRouteGuideManager.RefreshRouteListener) null);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    public void onRemainInfoUpdate(int i10, int i11) {
        C4363b.m19402i().onRemainInfoUpdate(i10, i11);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    public void onRoadNameUpdate(String str) {
        C4363b.m19402i().onRoadNameUpdate(str);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: p */
    public boolean mo20023p() {
        return false;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: q */
    public void mo20024q() {
        C4363b.m19402i().onHeavyTraffic();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: q0 */
    public boolean mo20025q0() {
        return false;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: r */
    public void mo20026r() {
        C4664f.m20956a().onNaviTurnClick();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: r0 */
    public void mo20027r0() {
        C4363b.m19402i().onHighWayInfoUpdate(IBNaviListener.Action.SHOW, C4363b.m19402i().m19403a());
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: s */
    public void mo20028s() {
        C4664f.m20956a().onMainInfoPanCLick();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: s0 */
    public void mo20029s0() {
        C4363b.m19402i().onMapStateChange(IBNaviListener.MapStateMode.NAVING);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: t */
    public void mo20030t() {
        C4363b.m19402i().onHighWayPanelUpdate(IBNaviListener.Action.UPDATE, C4363b.m19402i().m19411b());
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: t0 */
    public boolean mo20031t0() {
        return BNSettingManager.isViaPreferRoutePlanEnable();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: u */
    public void mo20032u() {
        C4664f.m20956a().onNaviSettingClick();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: v */
    public void mo20033v() {
        IBNRouteGuideManager.RefreshRouteListener refreshRouteListenerM18905c = C4289c.m18889f().m18905c();
        if (refreshRouteListenerM18905c != null) {
            refreshRouteListenerM18905c.onRefreshTimeout();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: v0 */
    public void mo20034v0() {
        C4363b.m19402i().onHighWayPanelUpdate(IBNaviListener.Action.HIDE, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: w */
    public boolean mo20035w() {
        return false;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: w0 */
    public void mo20036w0() {
        C4363b.m19402i().m19416f();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: x */
    public void mo20037x() {
        C4363b.m19402i().onYawingSuccess();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: x0 */
    public void mo20038x0() {
        C4664f.m20956a().onNaviBackClick();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: z */
    public void mo20039z() {
        C7418c.m39119a().mo18732a((AbstractC7421f) new b(this, "onLaneInfoHide-".concat(getClass().getSimpleName()), null), new C7420e(99, 0));
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: d */
    public void mo19992d(int i10) {
        C4363b.m19402i().onPreferChanged(i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: e */
    public void mo19996e(ArrayList<C4901g> arrayList) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: f */
    public void mo19999f(ArrayList<C5249e> arrayList) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: i */
    public void mo20005i(int i10) {
        C4363b.m19402i().onGuideModeChanged(i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: d */
    public void mo19994d(boolean z10) {
        C4363b.m19402i().onRoadEnlargeViewChanged(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: e */
    public void mo19995e(int i10) {
        C4363b.m19402i().onDiyVoiceModeChanged(i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: c */
    public void mo19990c(String str) {
        C4363b.m19402i().onNotificationShow(str);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: c */
    public void mo19991c(ArrayList<C5245a> arrayList) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: c */
    public void mo19988c(int i10) {
        C4363b.m19402i().onGuideViewModeChanged(i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: m */
    public void mo20016m(int i10) {
        C4363b.m19402i().onYawingArriveViaPoint(i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: l */
    public void mo20014l(int i10) {
        C4664f.m20956a().onZoomLevelChange(i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: g */
    public void mo20002g(int i10) {
        C4363b.m19402i().onArrivedWayPoint(i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: j */
    public void mo20009j(boolean z10) {
        C4363b.m19402i().m19410a(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: j */
    public void mo20008j(int i10) {
        C4363b.m19402i().onFullViewModeChanged(i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: b */
    public void mo19985b(ArrayList<AbstractC4903i> arrayList) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: b */
    public void mo19983b(Message message) {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getViaListRemainInfo(bundle);
        C4363b.m19402i().onViaListRemainInfoUpdate(bundle.getIntArray("remainDist"), bundle.getIntArray("remainTime"));
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: b */
    public void mo19982b(Activity activity, String str, Bundle bundle) {
        C4363b.m19402i().m19405a(activity, str, bundle, IBNaviListener.Action.HIDE);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: b */
    public void mo19981b(int i10) {
        C4363b.m19402i().m19404a(i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: b */
    public void mo19984b(String str) {
        C4363b.m19402i().m19407a(str);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19969a(long j10, float f10, float f11, double d10, double d11, double d12, double d13, float f12) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19974a(C4875c c4875c) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19975a(C4906l c4906l) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19979a(ArrayList<C4874b0> arrayList) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19976a(String str, int i10) {
        int i11;
        try {
            i11 = Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            if (EnumC7268i.OPEN_SDK.m38117c()) {
                EnumC7268i.OPEN_SDK.m38116c("BNOpenSdkInterfaceBaseImpl", e10.toString());
            }
            i11 = -1;
        }
        C4363b.m19402i().onSpeedUpdate(i11, i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19978a(String str, int i10, String str2, int i11) {
        C4363b.m19402i().m19409a(str, i10, str2, i11);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19967a(double d10) {
        C4363b.m19402i().onRoadConditionInfoUpdate(d10, C4363b.m19402i().m19413c());
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19977a(String str, int i10, String str2) {
        C4363b.m19402i().m19408a(str, i10, str2);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19970a(Activity activity, String str, Bundle bundle) {
        C4363b.m19402i().m19405a(activity, str, bundle, IBNaviListener.Action.UPDATE);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19966a() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19971a(InterfaceC4704l.a aVar) {
        this.f21695a = aVar;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19972a(InterfaceC4704l.b bVar) {
        this.f21696b = bVar;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19968a(int i10, int i11) {
        C4363b.m19402i().onRemainLightsUpdate(i10, i11);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l
    /* JADX INFO: renamed from: a */
    public void mo19973a(RoutePlanNode routePlanNode) {
        C4664f.m20956a().onViaDeleteClicked(new BNRoutePlanNode.Builder().name(routePlanNode.mName).longitude(((double) routePlanNode.mGeoPoint.getLongitudeE6()) / 100000.0d).latitude(((double) routePlanNode.mGeoPoint.getLatitudeE6()) / 100000.0d).build());
    }
}
