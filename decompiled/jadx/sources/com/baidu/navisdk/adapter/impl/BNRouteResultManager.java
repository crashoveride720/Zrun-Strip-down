package com.baidu.navisdk.adapter.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.baidunavis.baseline.BNOuterMapViewManager;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.map.InfoWindow;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.navisdk.C4263a;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.C4815i;
import com.baidu.navisdk.adapter.BNRoutePlanNode;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.adapter.impl.locallimit.C4304c;
import com.baidu.navisdk.adapter.impl.longdistance.C4310a;
import com.baidu.navisdk.adapter.struct.BNSearchPoi;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.geolocate.InterfaceC4554b;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.mapcontrol.NavMapManager;
import com.baidu.navisdk.comapi.mapcontrol.NavMapModeManager;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.routepreference.C5265d;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5294d;
import com.baidu.navisdk.module.trucknavi.InterfaceC5345a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pbprocess.C5408a;
import com.baidu.navisdk.poisearch.C5411b;
import com.baidu.navisdk.poisearch.InterfaceC5413d;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7359a;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.yellowbannerui.AbstractC7465a;
import com.baidu.navisdk.yellowbannerui.C7467c;
import com.baidu.navisdk.yellowbannerui.controller.C7475b;
import com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a;
import com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b;
import com.baidu.navisdk.yellowtipdata.model.C7491d;
import com.baidu.navisdk.yellowtipdata.model.data.C7495d;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comjni.engine.NAEngine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class BNRouteResultManager implements IBNRouteResultManager {

    /* JADX INFO: renamed from: p */
    private static BNRouteResultManager f21008p;

    /* JADX INFO: renamed from: a */
    private Context f21009a;

    /* JADX INFO: renamed from: d */
    private AbstractC4584a f21012d;

    /* JADX INFO: renamed from: e */
    private C4310a f21013e;

    /* JADX INFO: renamed from: f */
    private C7475b f21014f;

    /* JADX INFO: renamed from: g */
    private C7467c f21015g;

    /* JADX INFO: renamed from: h */
    private InterfaceC7477b f21016h;

    /* JADX INFO: renamed from: o */
    private IBNRouteResultManager.PoiSearchListener f21023o;

    /* JADX INFO: renamed from: b */
    private int f21010b = 0;

    /* JADX INFO: renamed from: c */
    private boolean f21011c = false;

    /* JADX INFO: renamed from: i */
    private IBNRouteResultManager.ICalcRouteByViaListener f21017i = null;

    /* JADX INFO: renamed from: j */
    private IBNRouteResultManager.IRouteClickedListener f21018j = null;

    /* JADX INFO: renamed from: k */
    private IBNRouteResultManager.IThroughNodeClickedListener f21019k = null;

    /* JADX INFO: renamed from: l */
    private final BNMapObserver f21020l = new C4266a();

    /* JADX INFO: renamed from: m */
    private final InterfaceC4554b f21021m = new C4268c();

    /* JADX INFO: renamed from: n */
    private final BroadcastReceiver f21022n = new BroadcastReceiver() { // from class: com.baidu.navisdk.adapter.impl.BNRouteResultManager.4
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            LogUtil.m37974e("BNRouteResultManager", "network changed.");
            if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || BNRouteResultManager.this.f21014f == null) {
                return;
            }
            boolean zM38034b = C7259d0.m38034b(BNRouteResultManager.this.f21009a);
            BNRouteResultManager bNRouteResultManager = BNRouteResultManager.this;
            if (zM38034b) {
                bNRouteResultManager.f21014f.m39434b(2);
            } else {
                bNRouteResultManager.f21014f.m39426a(2, "网络异常，请检查网络设置", BNRouteResultManager.this.f21010b);
            }
        }
    };

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.BNRouteResultManager$a */
    public class C4266a implements BNMapObserver {

        /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.BNRouteResultManager$a$a */
        public class a implements InterfaceC5413d {

            /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.BNRouteResultManager$a$a$a, reason: collision with other inner class name */
            public class C21510a extends AbstractC7421f<String, String> {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ C4918x f21027a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21510a(String str, String str2, C4918x c4918x) {
                    super(str, str2);
                    this.f21027a = c4918x;
                }

                @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
                public String execute() {
                    BNRouteResultManager.this.m18804a(this.f21027a);
                    return null;
                }
            }

            public a() {
            }

            @Override // com.baidu.navisdk.poisearch.InterfaceC5413d
            /* JADX INFO: renamed from: a */
            public void mo18808a(int i10, C4918x c4918x, boolean z10) {
                LogUtil.out("BNRouteResultManager", "handleBkgClick");
                C7418c.m39119a().mo18732a((AbstractC7421f) new C21510a("handleRoutePlanMessage-BNRouteResultManager", null, c4918x), new C7420e(1, 0));
            }
        }

        public C4266a() {
        }

        @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
        public void update(C4543c c4543c, int i10, int i11, Object obj) {
            if (1 == i10) {
                if (i11 == 265) {
                    LogUtil.out("BNRouteResultManager", "update: TYPE_MAP_VIEW --> EVENT_CLICKED_POI_BKG_LAYER");
                    C5411b.m26007a((MapItem) obj, new a());
                    return;
                }
                if (i11 == 514) {
                    MapItem mapItem = (MapItem) obj;
                    LogUtil.out("BNRouteResultManager", "EVENT_CLICKED_ROUTE item= " + mapItem.mItemID);
                    if (BNRouteResultManager.this.f21018j != null) {
                        BNRouteResultManager.this.f21018j.routeClicked(mapItem.mItemID);
                    }
                    BNRouteResultManager.this.m18802a(mapItem.mItemID);
                    return;
                }
                if (i11 != 517) {
                    return;
                }
                LogUtil.out("BNRouteResultManager", "update: TYPE_MAP_VIEW --> EVENT_CLICKED_THROUGH_NODE_LAYER");
                if (BNRouteResultManager.this.f21019k == null) {
                    if (BNRouteResultManager.this.f21013e != null) {
                        BNRouteResultManager.this.f21013e.m19106a((Bundle) obj);
                        return;
                    }
                    return;
                }
                Bundle bundle = (Bundle) obj;
                if (bundle.getSerializable("item") != null) {
                    MapItem mapItem2 = (MapItem) bundle.getSerializable("item");
                    LatLng latLngCoordinate_encryptEx = CoordUtil.Coordinate_encryptEx((float) mapItem2.mLongitudeMc, (float) mapItem2.mLatitudeMc, "bd09mc");
                    int i12 = mapItem2.mItemID - 1;
                    String name = EnumC5120b.INSTANCE.m23679e().get(i12).getName();
                    BNRoutePlanNode bNRoutePlanNodeBuild = new BNRoutePlanNode.Builder().latitude(latLngCoordinate_encryptEx.latitude).longitude(latLngCoordinate_encryptEx.longitude).name(name).build();
                    if (SDKInitializer.getCoordType().equals(CoordType.GCJ02)) {
                        LatLng latLngBaiduToGcj = CoordTrans.baiduToGcj(latLngCoordinate_encryptEx);
                        bNRoutePlanNodeBuild = new BNRoutePlanNode.Builder().latitude(latLngBaiduToGcj.latitude).longitude(latLngBaiduToGcj.longitude).name(name).build();
                    }
                    BNRouteResultManager.this.f21019k.onThroughNodeClicked(i12, bNRoutePlanNodeBuild);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.BNRouteResultManager$b */
    public class ViewOnClickListenerC4267b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4918x f21029a;

        public ViewOnClickListenerC4267b(C4918x c4918x) {
            this.f21029a = c4918x;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BNRouteResultManager.this.m18790b(this.f21029a);
            BNOuterMapViewManager.getInstance().hideInfoWindow();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.BNRouteResultManager$c */
    public class C4268c implements InterfaceC4554b {
        public C4268c() {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onGpsStatusChange(boolean z10, boolean z11) {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onLocationChange(C4906l c4906l) {
            BNRouteResultManager.this.m18787a(c4906l);
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onWGS84LocationChange(C4906l c4906l, C4906l c4906l2) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.BNRouteResultManager$d */
    public class RunnableC4269d implements Runnable {
        public RunnableC4269d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BNRouteResultManager.this.fullView();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.BNRouteResultManager$f */
    public class C4271f extends AbstractC4584a {

        /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.BNRouteResultManager$f$a */
        public class a extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f21034a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ int f21035b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C4587d f21036c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, int i10, int i11, C4587d c4587d) {
                super(str, str2);
                this.f21034a = i10;
                this.f21035b = i11;
                this.f21036c = c4587d;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                BNRouteResultManager.this.m18782a(this.f21034a, this.f21035b, this.f21036c);
                return null;
            }
        }

        public C4271f() {
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "BNRouteResultManager-BNRoutePlanListenerV2: " + hashCode();
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public boolean isPersist() {
            return true;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                BNRouteResultManager.this.m18782a(i10, i11, c4587d);
            } else {
                C7418c.m39119a().mo18732a((AbstractC7421f) new a("handleRoutePlanMessage-BNRouteResultManager", null, i10, i11, c4587d), new C7420e(1, 0));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.BNRouteResultManager$g */
    public class C4272g extends AbstractC7465a {
        public C4272g(BNRouteResultManager bNRouteResultManager) {
        }

        @Override // com.baidu.navisdk.yellowbannerui.AbstractC7465a, com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
        /* JADX INFO: renamed from: a */
        public void mo18820a(int i10, C7495d c7495d) {
            super.mo18820a(i10, c7495d);
        }

        @Override // com.baidu.navisdk.yellowbannerui.AbstractC7465a, com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
        /* JADX INFO: renamed from: b */
        public void mo18821b(int i10, C7495d c7495d) {
            super.mo18821b(i10, c7495d);
        }

        @Override // com.baidu.navisdk.yellowbannerui.AbstractC7465a
        /* JADX INFO: renamed from: l */
        public String mo18822l() {
            return "BNRouteResultManager";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.BNRouteResultManager$h */
    public class C4273h implements InterfaceC4704l.a {
        public C4273h() {
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l.a
        /* JADX INFO: renamed from: a */
        public void mo18823a(ArrayList<C4918x> arrayList) {
            if (arrayList == null || arrayList.size() == 0) {
                if (BNRouteResultManager.this.f21023o != null) {
                    BNRouteResultManager.this.fullView();
                    BNRouteResultManager.this.f21023o.onFailed();
                    return;
                }
                return;
            }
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
            if (BNRouteResultManager.this.f21023o != null) {
                BNRouteResultManager.this.fullView();
                BNRouteResultManager.this.f21023o.onSuccess(arrayList2);
            }
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l.a
        public void onSearchExit() {
            if (BNRouteResultManager.this.f21023o != null) {
                BNRouteResultManager.this.f21023o.onStart();
            }
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4704l.a
        public void onSearchFailed() {
            if (BNRouteResultManager.this.f21023o != null) {
                BNRouteResultManager.this.f21023o.onFailed();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18782a(int i10, int i11, C4587d c4587d) {
        IBNRouteResultManager.ICalcRouteByViaListener iCalcRouteByViaListener;
        IBNRouteResultManager.ICalcRouteByViaListener iCalcRouteByViaListener2;
        LogUtil.out("BNRouteResultManager", "resultType = " + i10 + ", subType = " + i11);
        Handler handler = c4587d != null ? c4587d.m20449e().f21884q : null;
        if (i10 == 1) {
            BNOuterMapViewManager.getInstance().hideInfoWindow();
            C5411b.m26014c();
            this.f21023o = null;
            if (handler == null && c4587d != null && !this.f21011c && (iCalcRouteByViaListener = this.f21017i) != null) {
                iCalcRouteByViaListener.onStart();
            }
            C4310a c4310a = this.f21013e;
            if (c4310a != null) {
                c4310a.m19115e();
                return;
            }
            return;
        }
        if (i10 == 4097) {
            m18783a(i10, c4587d, handler);
            m18799h();
            m18789b(0);
            C4304c.m19054a().mo19041a(0);
            C4304c.m19054a().mo19042b();
            C4304c.m19054a().mo19040a();
            return;
        }
        if (i10 == 4099) {
            m18783a(i10, c4587d, handler);
            return;
        }
        if (i10 == 4103) {
            C4310a c4310a2 = this.f21013e;
            if (c4310a2 != null) {
                c4310a2.m19118g(true);
            }
            m18803a(c4587d, i10);
            return;
        }
        if (i10 == 4109) {
            m18789b(this.f21010b);
            return;
        }
        if (i10 == 3 || i10 == 4) {
            if (handler != null || c4587d == null || this.f21011c || (iCalcRouteByViaListener2 = this.f21017i) == null) {
                return;
            }
            iCalcRouteByViaListener2.onFailed(i11);
            return;
        }
        if (i10 == 177) {
            LogUtil.out("BNRouteResultManager", "WEATHER_UPDATE_SUCCESS");
            m18803a(c4587d, i10);
        } else {
            if (i10 != 178) {
                return;
            }
            LogUtil.out("BNRouteResultManager", "WEATHER_UPDATE_FAILED");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m18790b(C4918x c4918x) {
        RGRoutePlanFunc rGRoutePlanFunc;
        RGRoutePlanFunc rGRoutePlanFunc2;
        if (c4918x == null) {
            return;
        }
        LogUtil.m37974e("BNRouteResultManager", "addThroughNode: poiNode --> " + c4918x);
        GeoPoint geoPoint = c4918x.f23490j;
        if (geoPoint != null) {
            if (EnumC5120b.INSTANCE.m23669b(new C5119a(c4918x.f23485e, c4918x.f23496p, geoPoint)) != -1) {
                BNRoutePlaner.getInstance().f21837v = 25;
                RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
                if (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) {
                    return;
                }
                RoutePlanNode routePlanNode = new RoutePlanNode();
                routePlanNode.setGeoPoint(geoPoint);
                rGRoutePlanFunc.m28231a(routePlanNode, 25);
                return;
            }
            if (!m18794e()) {
                TipTool.onCreateToastDialog(this.f21009a, C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_exceeded));
                return;
            }
            BNRoutePlaner.getInstance().f21837v = 25;
            String str = c4918x.f23485e;
            if (TextUtils.equals("正在获取地址...", str)) {
                str = "地图上的点";
            }
            RGBaseLogicFrame rGBaseLogicFrameM34234k2 = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k2 == null || (rGRoutePlanFunc2 = (RGRoutePlanFunc) rGBaseLogicFrameM34234k2.m21969c("RGRoutePlanFunc")) == null) {
                return;
            }
            rGRoutePlanFunc2.m28238a(geoPoint, str, 25, c4918x.f23496p);
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m18794e() {
        return EnumC5120b.INSTANCE.m23671b().size() < 3;
    }

    /* JADX INFO: renamed from: f */
    public static BNRouteResultManager m18796f() {
        if (f21008p == null) {
            synchronized (BNRouteResultManager.class) {
                try {
                    if (f21008p == null) {
                        f21008p = new BNRouteResultManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f21008p;
    }

    /* JADX INFO: renamed from: g */
    private void m18798g() {
        C4272g c4272g = new C4272g(this);
        this.f21016h = c4272g;
        this.f21014f.m39424a(c4272g, this.f21015g);
        this.f21014f.m39429a(this.f21016h);
    }

    /* JADX INFO: renamed from: h */
    private void m18799h() {
        if (this.f21015g == null) {
            return;
        }
        C7491d c7491d = new C7491d();
        c7491d.m39615a(C5408a.m25982b(), C5408a.m25983c());
        this.f21015g.m39367a(c7491d.m39616b(), isLongDistance(), false);
    }

    /* JADX INFO: renamed from: i */
    private void m18800i() {
        if (this.f21012d == null) {
            this.f21012d = new C4271f();
        }
        BNRoutePlaner.getInstance().m20480a(this.f21012d);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void addYellowTipsToContainer(ViewGroup viewGroup) {
        C7475b c7475b;
        C4815i.m21698b().m21701a("addYellowTipsToContainer");
        if (viewGroup == null || (c7475b = this.f21014f) == null) {
            return;
        }
        ViewGroup viewGroupM39435c = c7475b.m39435c();
        if (viewGroupM39435c != null && viewGroupM39435c.getParent() != null) {
            ((ViewGroup) viewGroupM39435c.getParent()).removeAllViews();
        }
        viewGroup.addView(viewGroupM39435c);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void fullView() {
        C4815i.m21698b().m21701a("fullView");
        Rect rectM18866a = C4281b.m18865d().m18866a();
        if (rectM18866a == null) {
            rectM18866a = new Rect();
            rectM18866a.left = 0;
            rectM18866a.top = 0;
            rectM18866a.right = 0;
            rectM18866a.bottom = 0;
        }
        BNMapController.getInstance().setMapShowScreenRect(rectM18866a.left, rectM18866a.top, BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().getScreenWidth() - rectM18866a.right, BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().getScreenHeight() - rectM18866a.bottom);
        BNMapController.getInstance().resetRouteDetailIndex();
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void fullViewByNode(List<BNRoutePlanNode> list) {
        C4815i.m21698b().m21701a("fullViewByNode");
        if (list == null || list.size() < 2) {
            LogUtil.out("BNRouteResultManager", "fullviewByNode() return for nodes is invalid.");
            return;
        }
        BNRouteGuider.getInstance().setFullViewState(true);
        BNRouteGuider.getInstance().setBrowseStatus(true);
        Rect rectM18866a = C4281b.m18865d().m18866a();
        if (rectM18866a == null) {
            rectM18866a = new Rect(0, 0, 0, 0);
        }
        ArrayList<GeoPoint> arrayList = new ArrayList<>();
        Iterator<BNRoutePlanNode> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C4290d.m18929d().m18931a(it.next()));
        }
        BNMapController.getInstance().updateReservationMap(arrayList, rectM18866a, true);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void handleCheckpointClick(boolean z10) {
        C4815i.m21698b().m21701a("handleCheckpointClick");
        C4310a c4310a = this.f21013e;
        if (c4310a != null) {
            c4310a.m19110b(z10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void handleCityClick(boolean z10) {
        C4815i.m21698b().m21701a("handleCityClick");
        C4310a c4310a = this.f21013e;
        if (c4310a != null) {
            c4310a.m19112c(z10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void handleRouteClick(boolean z10) {
        C4815i.m21698b().m21701a("handleRouteClick");
        C4310a c4310a = this.f21013e;
        if (c4310a != null) {
            c4310a.m19114d(z10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void handleServiceClick(boolean z10) {
        C4815i.m21698b().m21701a("handleServiceClick");
        C4310a c4310a = this.f21013e;
        if (c4310a != null) {
            c4310a.m19116e(z10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void handleWeatherClick(boolean z10) {
        C4815i.m21698b().m21701a("handleWeatherClick");
        C4310a c4310a = this.f21013e;
        if (c4310a != null) {
            c4310a.m19117f(z10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public boolean isLongDistance() {
        C4815i.m21698b().m21701a("isLongDistance");
        return BNRoutePlaner.getInstance().m20331A();
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void onCreate(Context context) {
        C4815i.m21698b().m21701a("onCreate-RR");
        LogUtil.out("BNRouteResultManager", "onCreate");
        this.f21009a = context;
        new Handler().post(new RunnableC4269d());
        C4281b.m18865d().setRealRoadCondition(context, true);
        C7369k.m38753r().mo38670a(context);
        m18800i();
        NAEngine.restartLongLink();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        int i10 = Build.VERSION.SDK_INT;
        Context context2 = this.f21009a;
        if (i10 >= 33) {
            context2.registerReceiver(this.f21022n, intentFilter, 4);
        } else {
            context2.registerReceiver(this.f21022n, intentFilter);
        }
        C7467c c7467c = new C7467c(1, new C4270e(this));
        this.f21015g = c7467c;
        this.f21014f = new C7475b(context, c7467c);
        m18798g();
        if (this.f21013e == null) {
            this.f21013e = new C4310a();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void onDestroy() {
        C4815i.m21698b().m21701a("onDestroy-RR");
        LogUtil.out("BNRouteResultManager", "onDestroy");
        NAEngine.stopLongLink();
        try {
            this.f21009a.unregisterReceiver(this.f21022n);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        C7475b c7475b = this.f21014f;
        if (c7475b != null) {
            c7475b.m39425a();
        }
        this.f21016h = null;
        this.f21014f = null;
        this.f21015g = null;
        C4310a c4310a = this.f21013e;
        if (c4310a != null) {
            c4310a.m19103a();
            this.f21013e = null;
        }
        C7369k.m38753r().mo38676i();
        BNRoutePlaner.getInstance().m20490b(this.f21012d);
        if (!this.f21011c) {
            BNRouteGuider.getInstance().removeRoute(0);
        }
        if (C5098a.m23421a()) {
            BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().setMapTheme(0, new Bundle());
            NavMapManager.getInstance().handleRoadCondition(0);
            NavMapManager.getInstance().setNaviMapMode(0);
        }
        NavMapManager.getInstance().handleMapOverlays(0);
        BNOuterMapViewManager.getInstance().hideInfoWindow();
        this.f21023o = null;
        C5411b.m26014c();
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void onPause() {
        C4815i.m21698b().m21701a("onPause-RR");
        LogUtil.out("BNRouteResultManager", "onPause");
        BNMapController.getInstance().deleteObserver(this.f21020l);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void onResume() {
        C4815i.m21698b().m21701a("onResume-RR");
        LogUtil.out("BNRouteResultManager", "onResume");
        this.f21011c = false;
        BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().setMapTheme(1, new Bundle());
        NavMapModeManager.getInstance().changeMode(true, null);
        BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().set3DGestureEnable(false);
        BNMapController.getInstance().addObserver(this.f21020l);
        C7369k.m38753r().mo38670a(this.f21009a);
        C7369k.m38753r().m38692a(this.f21021m);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void poiSearch(ArrayList<String> arrayList, IBNRouteResultManager.PoiSearchListener poiSearchListener) {
        C4815i.m21698b().m21701a("poiSearch");
        this.f21023o = poiSearchListener;
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19971a(new C4273h());
        }
        C6822r.m34746h().m34755a(arrayList, (ArrayList<String>) null, 20, 0);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void removeYellowTipsFromContainer() {
        ViewGroup viewGroupM39435c;
        C4815i.m21698b().m21701a("removeYellowTipsFromContainer");
        C7475b c7475b = this.f21014f;
        if (c7475b == null || (viewGroupM39435c = c7475b.m39435c()) == null || viewGroupM39435c.getParent() == null) {
            return;
        }
        ((ViewGroup) viewGroupM39435c.getParent()).removeView(viewGroupM39435c);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void selectRoute(int i10) {
        C4815i.m21698b().m21701a("selectRoute");
        m18802a(i10);
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void setCalcRouteByViaListener(IBNRouteResultManager.ICalcRouteByViaListener iCalcRouteByViaListener) {
        C4815i.m21698b().m21701a("setCalcRouteByViaListener");
        this.f21017i = iCalcRouteByViaListener;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void setOnThroughNodeClickListener(IBNRouteResultManager.IThroughNodeClickedListener iThroughNodeClickedListener) {
        C4815i.m21698b().m21701a("setRouteClickedListener");
        this.f21019k = iThroughNodeClickedListener;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void setRouteClickedListener(IBNRouteResultManager.IRouteClickedListener iRouteClickedListener) {
        C4815i.m21698b().m21701a("setRouteClickedListener");
        this.f21018j = iRouteClickedListener;
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public void showTruckLimitIcon(boolean z10) {
        C4815i.m21698b().m21701a("showTruckLimitIcon");
        if (z10) {
            BNMapController.getInstance().setMapFuncTruckLimitInfo(InterfaceC5345a.f26142a, true);
        } else {
            BNMapController.getInstance().setMapFuncTruckLimitInfo(null, false);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRouteResultManager
    public boolean startNavi() {
        C4815i.m21698b().m21701a("startNavi");
        this.f21011c = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public C7475b m18806c() {
        return this.f21014f;
    }

    /* JADX INFO: renamed from: d */
    public int m18807d() {
        return this.f21010b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.BNRouteResultManager$e */
    public class C4270e implements InterfaceC7476a {
        public C4270e(BNRouteResultManager bNRouteResultManager) {
        }

        @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a
        /* JADX INFO: renamed from: a */
        public boolean mo18812a(int i10, String str) {
            return BNSettingManager.saveLocalPreferenceLocal(i10, str);
        }

        @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a
        /* JADX INFO: renamed from: b */
        public void mo18814b(boolean z10) {
            C5265d.m25064i().m25065b(z10);
        }

        @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a
        /* JADX INFO: renamed from: c */
        public boolean mo18815c() {
            return false;
        }

        @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a
        /* JADX INFO: renamed from: d */
        public String mo18816d() {
            return C4814h.m21682a();
        }

        @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a
        /* JADX INFO: renamed from: e */
        public int mo18817e() {
            return 0;
        }

        @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a
        /* JADX INFO: renamed from: f */
        public long mo18818f() {
            return BNSettingManager.getICBCCommercializeYellowBannerTime();
        }

        @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a
        /* JADX INFO: renamed from: g */
        public int mo18819g() {
            return 1;
        }

        @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a
        /* JADX INFO: renamed from: a */
        public void mo18811a(boolean z10) {
        }

        @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a
        /* JADX INFO: renamed from: a */
        public String mo18809a() {
            return BNSettingManager.getPreferenceLocalSubTitle();
        }

        @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a
        /* JADX INFO: renamed from: a */
        public void mo18810a(long j10) {
            BNSettingManager.setICBCCommercializeYellowBannerTime(j10);
        }

        @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a
        /* JADX INFO: renamed from: b */
        public int mo18813b() {
            return BNSettingManager.getPreferenceLocalCountTime();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m18789b(int i10) {
        if (this.f21014f == null) {
            return;
        }
        boolean zM38034b = C7259d0.m38034b(this.f21009a);
        C7475b c7475b = this.f21014f;
        if (!zM38034b) {
            c7475b.m39426a(2, "网络异常，请检查网络设置", i10);
        } else {
            c7475b.m39434b(2);
            this.f21014f.m39436c(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public C5294d m18805b() {
        C4310a c4310a = this.f21013e;
        if (c4310a != null) {
            return c4310a.m19109b();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m18802a(int i10) {
        if (this.f21010b == i10) {
            return;
        }
        this.f21010b = i10;
        BNRoutePlaner.getInstance().m20362n(i10);
        C4310a c4310a = this.f21013e;
        if (c4310a != null) {
            c4310a.m19111c().f25838q = i10;
            if (this.f21013e.m19111c().f25839r) {
                this.f21013e.m19105a(this.f21009a, i10);
            } else {
                m18789b(i10);
            }
        }
        C4304c.m19054a().mo19041a(0);
        C4304c.m19054a().mo19042b();
        C4304c.m19054a().mo19040a();
        C5411b.m26014c();
        BNOuterMapViewManager.getInstance().hideInfoWindow();
    }

    /* JADX INFO: renamed from: a */
    public void m18804a(C4918x c4918x) {
        String str;
        View viewInflate = ((LayoutInflater) this.f21009a.getSystemService("layout_inflater")).inflate(C4662R.layout.nsdk_rr_navi_pass_service_info, (ViewGroup) null);
        StringBuilder sb2 = new StringBuilder();
        ((TextView) viewInflate.findViewById(C4662R.id.car_remain_dis)).setText("距您" + ((Object) sb2) + C7283p0.m38212a(c4918x.f23488h, sb2));
        TextView textView = (TextView) viewInflate.findViewById(C4662R.id.car_remain_time);
        if (c4918x.f23501u != null) {
            str = " " + c4918x.f23501u;
        } else {
            str = "";
        }
        textView.setText(str);
        ((TextView) viewInflate.findViewById(C4662R.id.car_service_tx)).setText(c4918x.f23485e);
        viewInflate.findViewById(C4662R.id.add_node_rl).setOnClickListener(new ViewOnClickListenerC4267b(c4918x));
        Bundle bundleM38262c = C7286r.m38262c(c4918x.f23491k.getLongitudeE6(), c4918x.f23491k.getLatitudeE6());
        BNOuterMapViewManager.getInstance().showInfoWindow(new InfoWindow(viewInflate, C4263a.m18779a(bundleM38262c.getInt("MCx"), bundleM38262c.getInt("MCy")), -100));
    }

    /* JADX INFO: renamed from: a */
    private void m18783a(int i10, C4587d c4587d, Handler handler) {
        IBNRouteResultManager.ICalcRouteByViaListener iCalcRouteByViaListener;
        if (handler == null && c4587d != null && !this.f21011c && (iCalcRouteByViaListener = this.f21017i) != null) {
            iCalcRouteByViaListener.onSuccess();
        }
        C4310a c4310a = this.f21013e;
        if (c4310a != null) {
            c4310a.m19118g(false);
        }
        m18803a(c4587d, i10);
    }

    /* JADX INFO: renamed from: a */
    public void m18803a(C4587d c4587d, int i10) {
        C4310a c4310a = this.f21013e;
        if (c4310a != null) {
            c4310a.m19113d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18787a(C4906l c4906l) {
        if (this.f21011c || c4906l == null) {
            return;
        }
        C7359a.m38638j().m38642c(c4906l);
    }

    /* JADX INFO: renamed from: a */
    public Context m18801a() {
        return this.f21009a;
    }
}
