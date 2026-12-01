package com.baidu.navisdk.adapter.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.baidunavis.baseline.BNOuterMapViewManager;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.navisdk.C4363b;
import com.baidu.navisdk.C4664f;
import com.baidu.navisdk.C4815i;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.C6410r;
import com.baidu.navisdk.C6432s;
import com.baidu.navisdk.GpsRealTime;
import com.baidu.navisdk.adapter.BNRoutePlanNode;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.adapter.IBNRouteGuideManager;
import com.baidu.navisdk.adapter.IBNaviListener;
import com.baidu.navisdk.adapter.IBNaviViewListener;
import com.baidu.navisdk.adapter.impl.base.BNaviAuthManager;
import com.baidu.navisdk.adapter.impl.base.EnumC4285a;
import com.baidu.navisdk.adapter.p122sl.BNCarPoolManager;
import com.baidu.navisdk.adapter.p122sl.BNShareLocationManager;
import com.baidu.navisdk.adapter.struct.BNGuideConfig;
import com.baidu.navisdk.adapter.struct.BNRoutePlanInfo;
import com.baidu.navisdk.adapter.struct.BNSearchPoi;
import com.baidu.navisdk.adapter.struct.BNaviResultInfo;
import com.baidu.navisdk.adapter.struct.RoadEventItem;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.NavMapManager;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.trajectory.C4600d;
import com.baidu.navisdk.comapi.trajectory.EnumC4608l;
import com.baidu.navisdk.comapi.trajectory.NaviTrajectory;
import com.baidu.navisdk.comapi.trajectory.NaviTrajectoryStatusInfo;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4734o;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.asr.C4977g;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.module.offlinedownload.InterfaceC5197a;
import com.baidu.navisdk.module.pronavi.InterfaceC5237d;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.module.viewbound.C5378a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.routeplan.C7029b;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.data.model.C5460c;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.util.common.C7254b;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.core.C7388a;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.MapItem;
import com.jieli.component.audio.AudioConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4289c implements IBNRouteGuideManager, LifecycleOwner {

    /* JADX INFO: renamed from: n */
    private static final String f21093n = "c";

    /* JADX INFO: renamed from: o */
    private static volatile C4289c f21094o;

    /* JADX INFO: renamed from: c */
    private volatile boolean f21097c;

    /* JADX INFO: renamed from: d */
    private volatile boolean f21098d;

    /* JADX INFO: renamed from: e */
    private volatile boolean f21099e;

    /* JADX INFO: renamed from: f */
    private AbstractC4714b f21100f;

    /* JADX INFO: renamed from: h */
    private GpsRealTime f21102h;

    /* JADX INFO: renamed from: i */
    private boolean f21103i;

    /* JADX INFO: renamed from: k */
    private IBNRouteGuideManager.RefreshRouteListener f21105k;

    /* JADX INFO: renamed from: l */
    private IBNRouteGuideManager.ChangeRouteListener f21106l;

    /* JADX INFO: renamed from: a */
    private final C1051r f21095a = new C1051r(this);

    /* JADX INFO: renamed from: b */
    private final Object f21096b = new Object();

    /* JADX INFO: renamed from: g */
    private Bundle f21101g = null;

    /* JADX INFO: renamed from: j */
    private Context f21104j = null;

    /* JADX INFO: renamed from: m */
    private InterfaceC5237d f21107m = new f();

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.c$b */
    public class b implements InterfaceC5197a {
        public b(C4289c c4289c) {
        }

        @Override // com.baidu.navisdk.module.offlinedownload.InterfaceC5197a
        /* JADX INFO: renamed from: a */
        public void mo18913a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.c$c */
    public class c implements EnumC4285a.a {
        public c(C4289c c4289c) {
        }

        @Override // com.baidu.navisdk.adapter.impl.base.EnumC4285a.a
        /* JADX INFO: renamed from: a */
        public void mo18869a(int i10, int i11, int i12, Bundle bundle) {
            BNShareLocationManager.getInstance().onCommonMessageCallback(Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), bundle);
            BNCarPoolManager.getInstance().onCommonMessageCallback(Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), bundle);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.c$d */
    public class d implements InterfaceC4704l.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IBNRouteGuideManager.RoutePlanCallbackListener f21108a;

        public d(C4289c c4289c, IBNRouteGuideManager.RoutePlanCallbackListener routePlanCallbackListener) {
            this.f21108a = routePlanCallbackListener;
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l.b
        /* JADX INFO: renamed from: a */
        public void mo18914a(int i10, RoutePlanNode routePlanNode, int i11) {
            if (this.f21108a != null) {
                this.f21108a.onSuccess(i10, routePlanNode != null ? new BNRoutePlanInfo(routePlanNode, i11) : null);
            }
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l.b
        /* JADX INFO: renamed from: b */
        public void mo18915b(int i10, RoutePlanNode routePlanNode, int i11) {
            if (this.f21108a != null) {
                this.f21108a.onFail(i10, routePlanNode != null ? new BNRoutePlanInfo(routePlanNode, i11) : null);
            }
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l.b
        public void onStart() {
            IBNRouteGuideManager.RoutePlanCallbackListener routePlanCallbackListener = this.f21108a;
            if (routePlanCallbackListener != null) {
                routePlanCallbackListener.onStart();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.c$e */
    public class e implements InterfaceC4704l.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IBNRouteGuideManager.ISearchPoiListener f21109a;

        public e(C4289c c4289c, IBNRouteGuideManager.ISearchPoiListener iSearchPoiListener) {
            this.f21109a = iSearchPoiListener;
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l.a
        /* JADX INFO: renamed from: a */
        public void mo18823a(ArrayList<C4918x> arrayList) {
            ArrayList arrayList2 = new ArrayList();
            for (C4918x c4918x : arrayList) {
                BNSearchPoi bNSearchPoi = new BNSearchPoi();
                bNSearchPoi.mAddress = c4918x.f23487g;
                bNSearchPoi.mDistrictId = c4918x.f23492l;
                bNSearchPoi.mGuidePoint = c4918x.f23490j;
                bNSearchPoi.mName = c4918x.f23485e;
                bNSearchPoi.mUid = c4918x.f23496p;
                bNSearchPoi.mPhone = c4918x.f23489i;
                bNSearchPoi.mPoiTag = c4918x.f23500t;
                bNSearchPoi.mRouteCost = c4918x.f23501u;
                arrayList2.add(bNSearchPoi);
            }
            this.f21109a.onSearchSuccess(arrayList2);
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l.a
        public void onSearchExit() {
            this.f21109a.onSearchExit();
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l.a
        public void onSearchFailed() {
            this.f21109a.onSearchExit();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.c$f */
    public class f implements InterfaceC5237d {
        public f() {
        }

        @Override // com.baidu.navisdk.module.pronavi.InterfaceC5237d
        /* JADX INFO: renamed from: a */
        public int mo18916a(AudioManager audioManager, int i10) {
            return C4289c.this.m18897a(audioManager, i10);
        }

        @Override // com.baidu.navisdk.module.pronavi.InterfaceC5237d
        /* JADX INFO: renamed from: b */
        public int mo18917b(AudioManager audioManager, int i10) {
            return C4289c.this.m18903b(audioManager, i10);
        }
    }

    private C4289c() {
    }

    /* JADX INFO: renamed from: c */
    private boolean m18887c(AudioManager audioManager, int i10) {
        if (C7254b.m37981b().m37982a() != 2 && C7254b.m37981b().m37982a() != 1) {
            return false;
        }
        audioManager.adjustStreamVolume(0, i10, 1);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static C4289c m18889f() {
        if (f21094o == null) {
            synchronized (C4289c.class) {
                try {
                    if (f21094o == null) {
                        f21094o = new C4289c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        f21094o.m18890g();
        return f21094o;
    }

    /* JADX INFO: renamed from: g */
    private void m18890g() {
        if (this.f21100f == null) {
            this.f21100f = C4678c.m21147p().m21157g();
        }
    }

    /* JADX INFO: renamed from: h */
    private void m18891h() {
        LogUtil.out(f21093n, "onLifecycleCreate");
        if (this.f21097c) {
            return;
        }
        synchronized (this.f21096b) {
            try {
                if (!this.f21097c) {
                    m18899a(AbstractC1035j.a.ON_CREATE);
                    this.f21097c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m18892i() {
        LogUtil.out(f21093n, "onLifecycleDestroy");
        if (this.f21098d) {
            m18896m();
        }
        if (this.f21097c) {
            synchronized (this.f21096b) {
                try {
                    if (this.f21097c) {
                        m18899a(AbstractC1035j.a.ON_DESTROY);
                        this.f21097c = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m18893j() {
        LogUtil.out(f21093n, "onLifecyclePause");
        if (this.f21099e) {
            synchronized (this.f21096b) {
                try {
                    if (this.f21099e) {
                        m18899a(AbstractC1035j.a.ON_PAUSE);
                        this.f21099e = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m18894k() {
        LogUtil.out(f21093n, "onLifecycleResume");
        if (!this.f21098d) {
            m18895l();
        }
        if (this.f21099e) {
            return;
        }
        synchronized (this.f21096b) {
            try {
                if (!this.f21099e) {
                    m18899a(AbstractC1035j.a.ON_RESUME);
                    this.f21099e = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m18895l() {
        LogUtil.out(f21093n, "onLifecycleStart");
        if (!this.f21097c) {
            m18891h();
        }
        if (this.f21098d) {
            return;
        }
        synchronized (this.f21096b) {
            try {
                if (!this.f21098d) {
                    m18899a(AbstractC1035j.a.ON_START);
                    this.f21098d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private void m18896m() {
        LogUtil.out(f21093n, "onLifecycleStop");
        if (this.f21099e) {
            m18893j();
        }
        if (this.f21098d) {
            synchronized (this.f21096b) {
                try {
                    if (this.f21098d) {
                        m18899a(AbstractC1035j.a.ON_STOP);
                        this.f21098d = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int m18897a(AudioManager audioManager, int i10) {
        m18886a(audioManager);
        int streamVolume = audioManager.getStreamVolume(3);
        audioManager.adjustStreamVolume(3, -1, 4);
        int streamVolume2 = audioManager.getStreamVolume(3);
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGDialogsComponent").m19123a(10018).m19124a(Integer.valueOf(streamVolume2)).m19131b(Integer.valueOf(streamVolume)).m19136c(Integer.valueOf(i10)).m19138d(Integer.valueOf(TTSPlayerControl.getCurrentVolume())).m19132b("volumeUp", Boolean.FALSE).m19126a();
        }
        return streamVolume2;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void addViaNodes(List<BNRoutePlanNode> list) {
        RGRoutePlanFunc rGRoutePlanFunc;
        C4815i.m21698b().m21701a("addViaNodes");
        if (list == null) {
            return;
        }
        C6929b0.f33537E = 1;
        ArrayList<RoutePlanNode> arrayList = new ArrayList<>();
        for (BNRoutePlanNode bNRoutePlanNode : list) {
            RoutePlanNode routePlanNode = new RoutePlanNode(C4290d.m18929d().m18936b(bNRoutePlanNode).mGeoPoint, 1, null, null);
            routePlanNode.mName = bNRoutePlanNode.getName();
            routePlanNode.mNodeType = 1;
            arrayList.add(routePlanNode);
        }
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) {
            return;
        }
        rGRoutePlanFunc.m28247a(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public int m18903b(AudioManager audioManager, int i10) {
        m18886a(audioManager);
        int streamVolume = audioManager.getStreamVolume(3);
        audioManager.adjustStreamVolume(3, 1, 4);
        int streamVolume2 = audioManager.getStreamVolume(3);
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGDialogsComponent").m19123a(10018).m19124a(Integer.valueOf(streamVolume2)).m19131b(Integer.valueOf(streamVolume)).m19136c(Integer.valueOf(i10)).m19138d(Integer.valueOf(TTSPlayerControl.getCurrentVolume())).m19132b("volumeUp", Boolean.TRUE).m19126a();
        }
        return streamVolume2;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void changeRouteByMainSideBridge(int i10, IBNRouteGuideManager.ChangeRouteListener changeRouteListener) {
        C4815i.m21698b().m21701a("changeRouteByMainSideBridge");
        m18900a(changeRouteListener);
        BNRouteGuider.getInstance().onlineChangeRoute(i10);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void continueNavi() {
        C4815i.m21698b().m21701a("continueNavi");
        C6784b.m34169g0().m34244u().m37278o();
    }

    /* JADX INFO: renamed from: d */
    public void m18906d() {
        BNCommSettingManager.getInstance().setHdNaviEnable(true);
        BNCommSettingManager.getInstance().setNormalHdNaviEnable(false);
        EnumC4802b.FUNC_HD_NAVI_SETTING_ITEM.m21673a(true);
        EnumC4802b.FUNC_NORMAL_HD_NAVI_SETTING_ITEM.m21673a(false);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void deleteViaNodes() {
        RGRoutePlanFunc rGRoutePlanFunc;
        C4815i.m21698b().m21701a("deleteViaNodes");
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
            rGRoutePlanFunc.m28255t();
        }
        C6929b0.m36405D();
        C6929b0.f33537E = 6;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void forceQuitNaviWithoutDialog() {
        C4815i.m21698b().m21701a("forceQuitNaviWithoutDialog");
        LogUtil.out(f21093n, "f q nwd");
        AbstractC4714b abstractC4714b = this.f21100f;
        if (abstractC4714b != null) {
            abstractC4714b.mo21247B().mo21285b(0, false);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void fullView(boolean z10) {
        C4815i.m21698b().m21701a("fullView");
        if (z10) {
            C6784b.m34169g0().m34244u().m37276m();
        } else {
            C6784b.m34169g0().m34244u().m37277n();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public List<RoadEventItem> getForwardRoadEvent() {
        C4815i.m21698b().m21701a("getForwardRoadEvent");
        List<Bundle> leftRoadEventForYaw = BNRouteGuider.getInstance().getLeftRoadEventForYaw();
        if (leftRoadEventForYaw == null || leftRoadEventForYaw.size() == 0) {
            return null;
        }
        LogUtil.out(f21093n, "偏航事件 size:" + leftRoadEventForYaw.size());
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < leftRoadEventForYaw.size(); i10++) {
            Bundle bundle = leftRoadEventForYaw.get(i10);
            LogUtil.out(f21093n, "偏航事件 Bundle:" + bundle);
            if (bundle != null && bundle.containsKey("roadEventType") && bundle.containsKey("x") && bundle.containsKey("y")) {
                int i11 = bundle.getInt("roadEventType");
                if (C6432s.m31358b(i11)) {
                    double d10 = bundle.getDouble("x");
                    double d11 = bundle.getDouble("y");
                    if (SDKInitializer.getCoordType() == CoordType.BD09LL) {
                        LatLng latLngGcjToBaidu = CoordTrans.gcjToBaidu(new LatLng(d10, d11));
                        d10 = latLngGcjToBaidu.longitude;
                        d11 = latLngGcjToBaidu.latitude;
                    }
                    arrayList.add(new RoadEventItem(i11, C6432s.m31357a(i11), d10, d11));
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return this.f21095a;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public int getMainSideBridgeType() {
        C4815i.m21698b().m21701a("getMainSideBridgeType");
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        int iM26405c = (c5978bM34245v == null || c5978bM34245v.m25968b(C5460c.class) == null) ? 0 : ((C5460c) c5978bM34245v.m25968b(C5460c.class)).m26405c();
        int i10 = 1;
        if (iM26405c != 1) {
            i10 = 2;
            if (iM26405c != 2) {
                i10 = 4;
                if (iM26405c != 4) {
                    i10 = 8;
                    if (iM26405c != 8) {
                        return -1;
                    }
                }
            }
        }
        return i10;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public BNaviResultInfo getNaviResultInfo() {
        C4815i.m21698b().m21701a("getNaviResultInfo");
        if (!C5098a.m23421a()) {
            LogUtil.out(f21093n, "getNaviResultInfo --> init is failed.");
            return null;
        }
        String strM20628a = C4600d.m20641c().m20643a().m20628a();
        NaviTrajectoryStatusInfo naviTrajectoryStatusInfo = new NaviTrajectoryStatusInfo();
        JNITrajectoryControl.sInstance.getTrajectoryStatusById(strM20628a, naviTrajectoryStatusInfo);
        NaviTrajectory naviTrajectoryM20627a = C4600d.m20641c().m20643a().m20627a(strM20628a);
        BNaviResultInfo bNaviResultInfo = new BNaviResultInfo();
        bNaviResultInfo.setTotalTime(naviTrajectoryM20627a.mDuration);
        bNaviResultInfo.setTotalDistance(naviTrajectoryM20627a.mDistance);
        bNaviResultInfo.setMaxSpeed((float) (((double) naviTrajectoryM20627a.mMaxSpeed) * 3.6d));
        bNaviResultInfo.setAverageSpeed((float) (((double) naviTrajectoryM20627a.mAverageSpeed) * 3.6d));
        bNaviResultInfo.setSpeedNum(naviTrajectoryStatusInfo.mOverSpeedCnt);
        return bNaviResultInfo;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public String getNextGuideText() {
        C4815i.m21698b().m21701a("getNextGuideText");
        if (C6851a.m35113X1().m35366y0()) {
            return C6929b0.m36405D().m36432f();
        }
        return JarUtils.getResources().getString(C4662R.string.asr_rg_answer_forward, C6929b0.m36405D().m36412a(C6929b0.m36405D().m36435g().getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist, 0)), C6929b0.m36405D().m36443l());
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void minimize() {
        AbstractC4714b abstractC4714b = this.f21100f;
        if (abstractC4714b != null) {
            abstractC4714b.mo21248B0();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void onActivityResult(int i10, int i11, Intent intent) {
        C4815i.m21698b().m21701a("BNRouteGuideManager --> onActivityResult");
        C6784b.m34169g0().m34200a(i10, i11, intent);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void onBackPressed(boolean z10, boolean z11) {
        C4815i.m21698b().m21701a("BNRouteGuideManager --> onBackPressed");
        AbstractC4714b abstractC4714b = this.f21100f;
        if (z11) {
            if (abstractC4714b != null) {
                abstractC4714b.onBackPressed();
            }
        } else if (abstractC4714b != null) {
            abstractC4714b.mo21247B().mo21285b(0, false);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void onBackground() {
        C4815i.m21698b().m21701a("onBackground");
        AbstractC4714b abstractC4714b = this.f21100f;
        if (abstractC4714b != null) {
            abstractC4714b.onBackground();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void onConfigurationChanged(Configuration configuration) {
        C4815i.m21698b().m21701a("BNRouteGuideManager --> onConfigurationChanged");
        AbstractC4714b abstractC4714b = this.f21100f;
        if (abstractC4714b != null) {
            abstractC4714b.onConfigurationChanged(configuration);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public View onCreate(Activity activity, BNGuideConfig bNGuideConfig) {
        IBNRouteGuideManager.NaviAddViewCallback belowBottomView;
        IBNRouteGuideManager.NaviAddViewCallback aboveBottomView;
        IBNRouteGuideManager.NaviAddViewCallback bottomBarView;
        boolean z10;
        AbstractC4714b abstractC4714b;
        C4815i.m21698b().m21701a("BNRouteGuideManager --> onCreate");
        m18890g();
        if (!BNaviAuthManager.getInstance().isAuthSuccess()) {
            LogUtil.out(f21093n, "onCreate --> auth failed");
            return null;
        }
        AbstractC4714b abstractC4714b2 = this.f21100f;
        if (abstractC4714b2 != null) {
            abstractC4714b2.mo21249a((C1015a1) null, this);
        }
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f == null) {
            return null;
        }
        if (c4927f.m22523o() == null || c4927f.m22508g() == null) {
            LogUtil.out(f21093n, "node == null");
            return null;
        }
        C5254j.m24998g().m25003a(true);
        Bundle params = bNGuideConfig != null ? bNGuideConfig.getParams() : null;
        m18902a(params != null ? params.getBoolean(BNaviCommonParams.ProGuideKey.IS_REALNAVI, true) : true, (Handler) null);
        if (this.f21101g == null || activity == null) {
            LogUtil.m37974e(f21093n, "启动参数为空.");
            return null;
        }
        m18891h();
        this.f21104j = activity.getApplicationContext();
        BNRoutePlaner.getInstance().setObserver(new C7029b(activity, new b(this)));
        EnumC4285a enumC4285a = EnumC4285a.INSTANCE;
        enumC4285a.m18868a(null);
        enumC4285a.m18868a(new c(this));
        if (bNGuideConfig != null) {
            aboveBottomView = bNGuideConfig.getAboveBottomView();
            bottomBarView = bNGuideConfig.getBottomBarView();
            belowBottomView = bNGuideConfig.getBelowBottomView();
        } else {
            belowBottomView = null;
            aboveBottomView = null;
            bottomBarView = null;
        }
        if (aboveBottomView != null) {
            C6828x.m34987a().m35234a(aboveBottomView.getAddedView(), aboveBottomView.getViewHeight());
            m18898a();
        }
        if (bottomBarView != null) {
            C6828x.m34987a().m35252b(bottomBarView.getAddedView());
        }
        if (belowBottomView != null) {
            C6828x.m34987a().m35253b(belowBottomView.getAddedView(), belowBottomView.getViewHeight());
            m18898a();
        }
        if (params != null) {
            this.f21101g.putAll(params);
            z10 = params.getBoolean(BNaviCommonParams.ProGuideKey.ADD_MAP, true);
        } else {
            z10 = true;
        }
        if (params == null || !params.containsKey(BNaviCommonParams.ProGuideKey.IS_SUPPORT_FULL_SCREEN)) {
            this.f21101g.putBoolean(BNaviCommonParams.ProGuideKey.IS_SUPPORT_FULL_SCREEN, false);
        }
        this.f21101g.putInt("page_from_vehicle", BNRoutePlaner.getInstance().m20511m());
        AbstractC4714b abstractC4714b3 = this.f21100f;
        if (abstractC4714b3 != null) {
            abstractC4714b3.mo21221a(activity, this.f21101g);
        }
        View viewM18885a = m18885a(activity, this.f21101g, z10);
        if (viewM18885a != null && (abstractC4714b = this.f21100f) != null) {
            abstractC4714b.mo21247B().mo21281a((Bundle) null);
            C6410r.m31239c().m31243b();
            C4281b.m18864c().setRealRoadCondition(true);
        }
        NavMapManager.getInstance().addNaviMapListener();
        NavMapManager.getInstance().handleMapThemeAndScene(1);
        NavMapManager.getInstance().set3DGestureEnable(true);
        C6851a.m35113X1().m35235a(this.f21107m);
        C4547a.getInstance().m20138c(BNSettingManager.getNaviDayAndNightMode());
        C4600d.m20641c().m20643a().m20665a("", null, EnumC4608l.TRAJECTORY_FROM_SDK_NAVI, true);
        C7388a.m38962p().m38967a(c4927f.m22523o(), c4927f.m22508g(), MapItem.KEY_IS_MAP_ITEM, "online", "nav_nav", BNRoutePlaner.getInstance().m20511m());
        if (this.f21102h == null) {
            this.f21102h = new GpsRealTime();
        }
        this.f21102h.start();
        if (EnumC7268i.f34756h0) {
            C6433a.m31364m().m31369a(2048, 255, "导航SDK日志上传");
        }
        C7411b.m39083r().m39087a("49.0.4.1", null, null, null);
        return viewM18885a;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void onDestroy(boolean z10) {
        C4815i.m21698b().m21701a("BNRouteGuideManager --> onDestroy, isSwitchToLightNavi: " + z10);
        C5378a.m25801e().m25811c();
        GpsRealTime gpsRealTime = this.f21102h;
        if (gpsRealTime != null) {
            gpsRealTime.stop();
        }
        this.f21104j = null;
        if (!BNaviAuthManager.getInstance().isAuthSuccess()) {
            LogUtil.out(f21093n, "onDestroy --> auth failed");
            return;
        }
        AbstractC4714b abstractC4714b = this.f21100f;
        if (abstractC4714b != null) {
            abstractC4714b.mo21247B().mo21279a((InterfaceC4734o) null);
        }
        AbstractC4714b abstractC4714b2 = this.f21100f;
        if (abstractC4714b2 == null || !abstractC4714b2.mo21251y0()) {
            LogUtil.out(f21093n, "de f q 2");
        } else {
            LogUtil.out(f21093n, "de f q");
            forceQuitNaviWithoutDialog();
        }
        C4600d.m20641c().m20643a().m20664a(null, EnumC4608l.TRAJECTORY_FROM_NAVI);
        BNRoutePlaner.getInstance().setObserver(null);
        AbstractC4714b abstractC4714b3 = this.f21100f;
        if (abstractC4714b3 != null) {
            abstractC4714b3.onDestroy();
        }
        C4363b.m19402i().m19417g();
        C7411b.m39083r().m39087a("32.0.4.1560", null, null, null);
        m18892i();
        C6410r.m31239c().m31240a();
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void onForeground() {
        C4815i.m21698b().m21701a("onForeground");
        AbstractC4714b abstractC4714b = this.f21100f;
        if (abstractC4714b != null) {
            abstractC4714b.onForeground();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        C4815i.m21698b().m21701a("onKeyDown");
        Context context = this.f21104j;
        if (context == null) {
            return false;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        if (i10 == 24) {
            if (m18887c(audioManager, 1)) {
                return true;
            }
            AbstractC4714b abstractC4714b = this.f21100f;
            if (abstractC4714b == null || !abstractC4714b.mo21251y0()) {
                audioManager.adjustStreamVolume(3, 1, 1);
                audioManager.getStreamVolume(3);
            } else {
                m18903b(audioManager, streamMaxVolume);
            }
            C7411b.m39083r().m39090c("3.ka");
            return true;
        }
        if (i10 != 25) {
            return false;
        }
        if (m18887c(audioManager, -1)) {
            return true;
        }
        AbstractC4714b abstractC4714b2 = this.f21100f;
        if (abstractC4714b2 == null || !abstractC4714b2.mo21251y0()) {
            audioManager.adjustStreamVolume(3, -1, 1);
            audioManager.getStreamVolume(3);
        } else {
            m18897a(audioManager, streamMaxVolume);
        }
        C7411b.m39083r().m39090c("3.kb");
        return true;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void onPause() {
        C4815i.m21698b().m21701a("BNRouteGuideManager --> onPause");
        if (!BNaviAuthManager.getInstance().isAuthSuccess()) {
            LogUtil.out(f21093n, "onPause --> auth failed");
            return;
        }
        AbstractC4714b abstractC4714b = this.f21100f;
        if (abstractC4714b != null) {
            abstractC4714b.onPause();
        }
        C7411b.m39083r().m39087a("32.0.49.1559", null, null, null);
        m18893j();
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        C4815i.m21698b().m21701a("BNRouteGuideManager --> onRequestPermissionsResult");
        C7289s0.m38274b().m38278a(i10, strArr, iArr);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void onResume() {
        C4815i.m21698b().m21701a("BNRouteGuideManager --> onResume");
        if (!BNaviAuthManager.getInstance().isAuthSuccess()) {
            LogUtil.out(f21093n, "onResume --> auth failed");
            return;
        }
        AbstractC4714b abstractC4714b = this.f21100f;
        if (abstractC4714b != null) {
            abstractC4714b.onResume();
        }
        C6784b.m34169g0().m34244u().m37277n();
        C7411b.m39083r().m39087a("32.0.4.1558", null, null, null);
        m18894k();
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void onStart() {
        C4815i.m21698b().m21701a("BNRouteGuideManager --> onStart");
        if (this.f21103i) {
            BNMapController.getInstance().onResume();
            BNOuterMapViewManager.getInstance().onResume();
        }
        BNOuterMapViewManager.getInstance().setBaiduMapLogoVisible(false);
        AbstractC4714b abstractC4714b = this.f21100f;
        if (abstractC4714b != null) {
            abstractC4714b.onStart();
        }
        GpsRealTime gpsRealTime = this.f21102h;
        if (gpsRealTime != null) {
            gpsRealTime.setInBackground(false);
        }
        m18895l();
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void onStop() {
        C4815i.m21698b().m21701a("BNRouteGuideManager --> onStop");
        if (!BNaviAuthManager.getInstance().isAuthSuccess()) {
            LogUtil.out(f21093n, "onStop --> auth failed");
            return;
        }
        if (this.f21103i) {
            BNMapController.getInstance().onPause();
            BNOuterMapViewManager.getInstance().onPause();
        }
        BNOuterMapViewManager.getInstance().setBaiduMapLogoVisible(true);
        AbstractC4714b abstractC4714b = this.f21100f;
        if (abstractC4714b != null) {
            abstractC4714b.onStop();
        }
        GpsRealTime gpsRealTime = this.f21102h;
        if (gpsRealTime != null) {
            gpsRealTime.setInBackground(true);
        }
        m18896m();
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void pauseRouteGuide() {
        C4815i.m21698b().m21701a("pauseRouteGuide");
        BNRouteGuider.getInstance().pauseRouteGuide();
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void reCalcRouteWithPrefer(int i10) {
        RGRoutePlanFunc rGRoutePlanFunc;
        C4815i.m21698b().m21701a("reCalcRouteWithPrefer");
        C6784b.m34169g0().m34229f().m37353c(i10);
        C6741d.m33915k().m33924b(false);
        C6929b0.f33537E = 2;
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
            rGRoutePlanFunc.m28226C();
        }
        C6823s.m34780f0().m34862a(false, false, false);
        C7411b.m39083r().m39087a("3.5.a", Integer.toString(i10), "1", null);
        C7411b.m39083r().m39087a("2.i.1", i10 + "", "3", null);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void refreshRoute(IBNRouteGuideManager.RefreshRouteListener refreshRouteListener) {
        C4815i.m21698b().m21701a("refreshRoute");
        m18901a(refreshRouteListener);
        BNRouteGuider.getInstance().calcOtherRoute("", 1, 28);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void removeNaviListener(IBNaviListener iBNaviListener) {
        C4815i.m21698b().m21701a("removeNaviListener");
        C4363b.m19402i().m19406a(iBNaviListener);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public boolean resetEndNodeInNavi(BNRoutePlanNode bNRoutePlanNode, boolean z10) {
        RGRoutePlanFunc rGRoutePlanFunc;
        C4815i.m21698b().m21701a("resetEndNodeInNavi");
        if (BNaviAuthManager.getInstance().isAuthSuccess() && bNRoutePlanNode != null) {
            try {
                AbstractC4714b abstractC4714b = this.f21100f;
                if (abstractC4714b != null && abstractC4714b.mo21251y0()) {
                    C6929b0.f33537E = 10;
                    RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
                    if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                        return rGRoutePlanFunc.m28246a(bNRoutePlanNode.getName(), C4290d.m18929d().m18936b(bNRoutePlanNode).mGeoPoint, bNRoutePlanNode.getId(), z10);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void resumeRouteGuide() {
        C4815i.m21698b().m21701a("resumeRouteGuide");
        BNRouteGuider.getInstance().resumeRouteGuide();
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public boolean routeSearchPoi(String str, ArrayList<String> arrayList, IBNRouteGuideManager.ISearchPoiListener iSearchPoiListener) {
        C4815i.m21698b().m21701a("routeSearchPoi");
        if (C4977g.m22784a() || str == null) {
            return false;
        }
        if (arrayList == null || arrayList.size() == 0 || TextUtils.isEmpty(arrayList.get(0))) {
            arrayList = new ArrayList<>();
            arrayList.add(C7269i0.m38129a(this.f21104j).m38134a(str, ""));
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19971a(new e(this, iSearchPoiListener));
        }
        return C6784b.m34169g0().m34211a(str, arrayList);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void selectRoute(int i10) {
        C4815i.m21698b().m21701a("selectRoute");
        BNRoutePlaner.getInstance().m20362n(i10);
        BNMapController.getInstance().updateLayer(10);
        BNMapController.getInstance().clearLayer(23);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void setNaviListener(IBNaviListener iBNaviListener) {
        C4815i.m21698b().m21701a("setNaviListener");
        C4363b.m19402i().m19412b(iBNaviListener);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void setNaviViewListener(IBNaviViewListener iBNaviViewListener) {
        C4815i.m21698b().m21701a("setNaviViewListener");
        C4664f.m20956a().m20957a(iBNaviViewListener);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void setRoutePlanCallback(IBNRouteGuideManager.RoutePlanCallbackListener routePlanCallbackListener) {
        C4815i.m21698b().m21701a("setRoutePlanCallback");
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19972a(new d(this, routePlanCallbackListener));
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void stopNavi() {
        C4815i.m21698b().m21701a("stopNavi");
        C6784b.m34169g0().m34210a(false);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.c$a */
    public class a implements InterfaceC4734o {
        public a(C4289c c4289c) {
        }

        @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4734o
        /* JADX INFO: renamed from: a */
        public void mo18907a() {
            if (EnumC7268i.f34756h0) {
                EnumC7268i.OPEN_SDK.m38126f(C4289c.f21093n, "onNaviGuideEnd");
            }
            C4363b.m19402i().onNaviGuideEnd();
        }

        @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4734o
        /* JADX INFO: renamed from: b */
        public void mo18910b() {
        }

        @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4734o
        /* JADX INFO: renamed from: b */
        public void mo18911b(String str) {
        }

        @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4734o
        /* JADX INFO: renamed from: c */
        public void mo18912c() {
        }

        @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4734o
        /* JADX INFO: renamed from: a */
        public void mo18909a(String str) {
        }

        @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4734o
        /* JADX INFO: renamed from: a */
        public void mo18908a(int i10, int i11, int i12, Object obj) {
        }
    }

    /* JADX INFO: renamed from: c */
    public IBNRouteGuideManager.RefreshRouteListener m18905c() {
        return this.f21105k;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public void onBackPressed(boolean z10) {
        C4815i.m21698b().m21701a("BNRouteGuideManager --> onBackPressed");
        onBackPressed(z10, true);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteGuideManager
    public boolean resetEndNodeInNavi(BNRoutePlanNode bNRoutePlanNode) {
        C4815i.m21698b().m21701a("resetEndNodeInNavi");
        return resetEndNodeInNavi(bNRoutePlanNode, false);
    }

    /* JADX INFO: renamed from: a */
    public void m18902a(boolean z10, Handler handler) {
        this.f21101g = new Bundle();
        if (C4820j.m21714i()) {
            Bundle bundle = this.f21101g;
            if (!z10) {
                bundle.putInt("locate_mode", 2);
            } else {
                bundle.putInt("locate_mode", 5);
            }
        } else {
            Bundle bundle2 = this.f21101g;
            if (!z10) {
                bundle2.putInt("locate_mode", 2);
            } else {
                bundle2.putInt("locate_mode", 1);
            }
        }
        this.f21101g.putBoolean("net_refresh", false);
        this.f21101g.putBoolean("show_fullview", BNSettingManager.isStartByFullView());
        if (handler != null) {
            handler.sendEmptyMessage(8000);
        }
    }

    /* JADX INFO: renamed from: b */
    public IBNRouteGuideManager.ChangeRouteListener m18904b() {
        return this.f21106l;
    }

    /* JADX INFO: renamed from: a */
    public void m18898a() {
        BNCommSettingManager.getInstance().setHdNaviEnable(false);
        BNCommSettingManager.getInstance().setNormalHdNaviEnable(false);
        EnumC4802b.FUNC_HD_NAVI_SETTING_ITEM.m21673a(false);
        EnumC4802b.FUNC_NORMAL_HD_NAVI_SETTING_ITEM.m21673a(false);
    }

    /* JADX INFO: renamed from: a */
    public void m18901a(IBNRouteGuideManager.RefreshRouteListener refreshRouteListener) {
        this.f21105k = refreshRouteListener;
    }

    /* JADX INFO: renamed from: a */
    public void m18900a(IBNRouteGuideManager.ChangeRouteListener changeRouteListener) {
        this.f21106l = changeRouteListener;
    }

    /* JADX INFO: renamed from: a */
    private View m18885a(Activity activity, Bundle bundle, boolean z10) {
        AbstractC4714b abstractC4714b;
        if (!BNaviAuthManager.getInstance().isAuthSuccess() || activity == null || bundle == null || (abstractC4714b = this.f21100f) == null) {
            return null;
        }
        abstractC4714b.mo21247B().mo21279a(new a(this));
        MapView mapView = z10 ? BNOuterMapViewManager.getInstance().getMapView() : null;
        this.f21103i = z10;
        return this.f21100f.mo21220a(activity, bundle, mapView);
    }

    /* JADX INFO: renamed from: a */
    private void m18886a(AudioManager audioManager) {
        audioManager.adjustStreamVolume(3, 0, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m18899a(AbstractC1035j.a aVar) {
        this.f21095a.m5337i(aVar);
    }
}
