package com.baidu.mapapi.walknavi.controllers.p081b;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.baidu.entity.p068pb.WalkPlan;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.bikenavi.controllers.BNavigatorWrapper;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer;
import com.baidu.mapapi.map.BackgroundDrawNaviLayer;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.Polyline;
import com.baidu.mapapi.map.PolylineOptions;
import com.baidu.mapapi.map.entity.BackgroundNaviEntity;
import com.baidu.mapapi.map.entity.BackgroundNaviLocEntity;
import com.baidu.mapapi.map.entity.BackgroundNaviRealTimeInfoEntity;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapapi.walknavi.adapter.IWAuthListener;
import com.baidu.mapapi.walknavi.adapter.IWEngineInitListener;
import com.baidu.mapapi.walknavi.adapter.IWMoreNPCModelOnClickListener;
import com.baidu.mapapi.walknavi.adapter.IWNPCLoadAndInitListener;
import com.baidu.mapapi.walknavi.adapter.IWNaviCalcRouteListener;
import com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener;
import com.baidu.mapapi.walknavi.adapter.IWTTSPlayer;
import com.baidu.mapapi.walknavi.adapter.IWalkNaviLocationListener;
import com.baidu.mapapi.walknavi.controllers.C3921a;
import com.baidu.mapapi.walknavi.controllers.WNavigatorWrapper;
import com.baidu.mapapi.walknavi.model.BaseNpcModel;
import com.baidu.mapapi.walknavi.model.MultiRouteDisplayOption;
import com.baidu.mapapi.walknavi.model.WalkNaviDisplayOption;
import com.baidu.mapapi.walknavi.model.WalkNaviLocationResult;
import com.baidu.mapapi.walknavi.model.WalkNaviRotateMode;
import com.baidu.mapapi.walknavi.model.WalkRoutePlanError;
import com.baidu.mapapi.walknavi.model.WalkRouteResult;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.license.ILicenseAuthManager;
import com.baidu.platform.comapi.license.ILicenseAuthManagerListener;
import com.baidu.platform.comapi.license.LicenseAuthManagerProvider;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.WalkNaviModeSwitchListener;
import com.baidu.platform.comapi.walknavi.p184e.InterfaceC7704a;
import com.baidu.platform.comapi.walknavi.p185f.C7706a;
import com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c;
import com.baidu.platform.comapi.walknavi.widget.ArCameraView;
import com.baidu.platform.comapi.walknavi.widget.p204d.C7783b;
import com.baidu.platform.comapi.wnplatform.ArEngineHelper;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.model.C7833b;
import com.baidu.platform.comapi.wnplatform.model.C7834c;
import com.baidu.platform.comapi.wnplatform.model.C7835d;
import com.baidu.platform.comapi.wnplatform.model.C7838f;
import com.baidu.platform.comapi.wnplatform.model.C7839g;
import com.baidu.platform.comapi.wnplatform.model.OverLookingMode;
import com.baidu.platform.comapi.wnplatform.model.datastruct.C7836a;
import com.baidu.platform.comapi.wnplatform.model.datastruct.WLocData;
import com.baidu.platform.comapi.wnplatform.option.EngineOptions;
import com.baidu.platform.comapi.wnplatform.p207b.C7794a;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7812b;
import com.baidu.platform.comapi.wnplatform.p216j.C7823g;
import com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f;
import com.baidu.platform.comapi.wnplatform.p216j.p217j.C7826a;
import com.baidu.platform.comapi.wnplatform.p218k.InterfaceC7828b;
import com.baidu.platform.comapi.wnplatform.p223p.C7856g;
import com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer;
import com.baidu.platform.comapi.wnplatform.walkmap.WNaviBaiduMap;
import com.hjq.permissions.Permission;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mapapi.walknavi.controllers.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3922a {

    /* JADX INFO: renamed from: b */
    private FrameLayout f19792b;

    /* JADX INFO: renamed from: c */
    private FrameLayout f19793c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f19794d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f19795e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f19796f;

    /* JADX INFO: renamed from: g */
    private ArCameraView f19797g;

    /* JADX INFO: renamed from: i */
    private IWAuthListener f19799i;

    /* JADX INFO: renamed from: j */
    private BackgroundDrawNaviLayer f19800j;

    /* JADX INFO: renamed from: k */
    private g f19801k;

    /* JADX INFO: renamed from: l */
    private h f19802l;

    /* JADX INFO: renamed from: m */
    private IWalkNaviLocationListener f19803m;

    /* JADX INFO: renamed from: n */
    private i f19804n;

    /* JADX INFO: renamed from: r */
    private WalkNaviModeSwitchListener f19808r;

    /* JADX INFO: renamed from: s */
    private C7706a f19809s;

    /* JADX INFO: renamed from: a */
    private MapView f19791a = null;

    /* JADX INFO: renamed from: h */
    private final ILicenseAuthManager f19798h = LicenseAuthManagerProvider.getInstance().getMultiScreenWalkingNaviAuthManager();

    /* JADX INFO: renamed from: o */
    private View f19805o = null;

    /* JADX INFO: renamed from: p */
    private View f19806p = null;

    /* JADX INFO: renamed from: q */
    private Context f19807q = null;

    /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.controllers.b.a$a */
    public class a implements InterfaceC7704a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IWEngineInitListener f19810a;

        public a(IWEngineInitListener iWEngineInitListener) {
            this.f19810a = iWEngineInitListener;
        }

        @Override // com.baidu.platform.comapi.walknavi.p184e.InterfaceC7704a
        public void engineInitFail() {
            this.f19810a.engineInitFail();
        }

        @Override // com.baidu.platform.comapi.walknavi.p184e.InterfaceC7704a
        public void engineInitSuccess() {
            C3922a.this.m17205b();
            this.f19810a.engineInitSuccess();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.controllers.b.a$b */
    public class b implements C7783b.n {
        public b() {
        }

        @Override // com.baidu.platform.comapi.walknavi.widget.p204d.C7783b.n
        /* JADX INFO: renamed from: a */
        public void mo17250a() {
            if (C3922a.this.f19809s != null) {
                C3922a.this.f19809s.m41164b();
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.widget.p204d.C7783b.n
        /* JADX INFO: renamed from: b */
        public void mo17251b() {
            if (C3922a.this.f19809s != null) {
                C3922a.this.f19809s.m41165c();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.controllers.b.a$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RelativeLayout f19813a;

        public c(RelativeLayout relativeLayout) {
            this.f19813a = relativeLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = (-this.f19813a.getHeight()) * 2;
            C3922a.this.f19809s.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.controllers.b.a$e */
    public class e implements BaiduMap.OnMapLoadedCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BaiduMap f19817a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ float f19818b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ MapView f19819c;

        public e(BaiduMap baiduMap, float f10, MapView mapView) {
            this.f19817a = baiduMap;
            this.f19818b = f10;
            this.f19819c = mapView;
        }

        @Override // com.baidu.mapapi.map.BaiduMap.OnMapLoadedCallback
        public void onMapLoaded() {
            BaiduMap baiduMap = this.f19817a;
            baiduMap.setMaxAndMinZoomLevel(this.f19818b, baiduMap.getMinZoomLevel());
            this.f19817a.setMapStatus(MapStatusUpdateFactory.zoomTo(Math.min(this.f19819c.getMapLevel(), this.f19818b)));
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.controllers.b.a$f */
    public static /* synthetic */ class f {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f19821a;

        static {
            int[] iArr = new int[WalkNaviRotateMode.values().length];
            f19821a = iArr;
            try {
                iArr[WalkNaviRotateMode.EN_Rotate_Mode_Map.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19821a[WalkNaviRotateMode.EN_Rotate_Mode_Car.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.controllers.b.a$j */
    public static class j implements ILicenseAuthManagerListener {

        /* JADX INFO: renamed from: a */
        private final IWAuthListener f19826a;

        public j(IWAuthListener iWAuthListener) {
            this.f19826a = iWAuthListener;
        }

        @Override // com.baidu.platform.comapi.license.ILicenseAuthManagerListener
        public void onError(String str, String str2, int i10, int i11, String str3) {
            IWAuthListener iWAuthListener = this.f19826a;
            if (iWAuthListener == null) {
                return;
            }
            iWAuthListener.auth(1, i11);
        }

        @Override // com.baidu.platform.comapi.license.ILicenseAuthManagerListener
        public void onSuccess(String str, String str2, int i10, Map<String, Integer> map) {
            Integer num;
            IWAuthListener iWAuthListener = this.f19826a;
            if (iWAuthListener == null) {
                return;
            }
            iWAuthListener.auth(1, (map == null || (num = map.get(str2)) == null || num.intValue() != 0) ? 201 : 0);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m17209k() {
        RelativeLayout relativeLayoutM41039a;
        if (this.f19809s == null && (relativeLayoutM41039a = C7699b.m41013m().m41039a(new b())) != null) {
            C7706a c7706a = new C7706a(this.f19807q);
            this.f19809s = c7706a;
            c7706a.setOnTouchListener(new View.OnTouchListener() { // from class: com.baidu.mapapi.walknavi.controllers.b.b
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return C3922a.m17203a(view, motionEvent);
                }
            });
            relativeLayoutM41039a.addView(this.f19809s, new RelativeLayout.LayoutParams(-1, -1));
            relativeLayoutM41039a.post(new c(relativeLayoutM41039a));
        }
    }

    /* JADX INFO: renamed from: a */
    public List<Polyline> m17210a(MapView mapView, int i10, MultiRouteDisplayOption multiRouteDisplayOption) {
        BaiduMap map;
        List<WalkRouteResult> listM17243j;
        PolylineOptions polylineOptionsM17200a;
        if (mapView == null || (map = mapView.getMap()) == null || (listM17243j = m17243j()) == null) {
            return null;
        }
        int size = listM17243j.size();
        ArrayList arrayList = new ArrayList(size);
        ArrayList arrayList2 = new ArrayList(size * 2);
        WalkRouteResult walkRouteResult = null;
        for (WalkRouteResult walkRouteResult2 : listM17243j) {
            List<LatLng> positions = walkRouteResult2.getPositions();
            if (positions != null && positions.size() >= 2) {
                arrayList2.addAll(positions);
                int routeIndex = walkRouteResult2.getRouteIndex();
                if (routeIndex == i10) {
                    walkRouteResult = walkRouteResult2;
                } else {
                    PolylineOptions polylineOptionsM17200a2 = m17200a(positions, routeIndex, false, multiRouteDisplayOption);
                    if (polylineOptionsM17200a2 != null) {
                        arrayList.add((Polyline) map.addOverlay(polylineOptionsM17200a2));
                    }
                }
            }
        }
        if (walkRouteResult != null && (polylineOptionsM17200a = m17200a(walkRouteResult.getPositions(), walkRouteResult.getRouteIndex(), true, multiRouteDisplayOption)) != null) {
            arrayList.add((Polyline) map.addOverlay(polylineOptionsM17200a));
        }
        if (arrayList2.size() < 2) {
            return null;
        }
        map.setMapStatus(MapStatusUpdateFactory.newLatLngBounds(new LatLngBounds.Builder().include(arrayList2).build(), 100, 100, 100, 100));
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public View m17231b(Activity activity) {
        a aVar = null;
        if (activity == null) {
            return null;
        }
        this.f19807q = activity;
        BaseTTSPlayer.f38316b = activity;
        if (WorkModeConfig.m41893b().m41900d() && !PermissionUtils.getInstance().isWalkARNaviAuthorized()) {
            return null;
        }
        this.f19804n = new i(this, aVar);
        BNavigatorWrapper.getWNavigator().m41123y().m42078a(this.f19804n);
        activity.getWindow().setFlags(128, 128);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (C7699b.m41013m().m41109j() == C7699b.j.LIGHT.m41133a()) {
            FrameLayout frameLayout = new FrameLayout(activity);
            this.f19793c = frameLayout;
            frameLayout.setLayoutParams(layoutParams);
            this.f19806p = C7699b.m41013m().m41084c(activity);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            FrameLayout frameLayout2 = new FrameLayout(activity);
            this.f19794d = frameLayout2;
            frameLayout2.setLayoutParams(layoutParams2);
            C7699b.m41013m().m41053a(this.f19794d);
            MapView mapView = this.f19791a;
            if (mapView != null && mapView.getParent() != null) {
                ((ViewGroup) this.f19791a.getParent()).removeView(this.f19791a);
            }
            this.f19794d.addView(this.f19791a);
            FrameLayout frameLayout3 = this.f19794d;
            if (frameLayout3 != null && frameLayout3.getParent() != null) {
                ((ViewGroup) this.f19794d.getParent()).removeView(this.f19794d);
            }
            this.f19793c.addView(this.f19794d);
            View view = this.f19806p;
            if (view != null && view.getParent() != null) {
                ((ViewGroup) this.f19806p.getParent()).removeView(this.f19806p);
            }
            this.f19793c.addView(this.f19806p);
            return this.f19793c;
        }
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.f19792b = frameLayout4;
        frameLayout4.setLayoutParams(layoutParams);
        this.f19805o = C7699b.m41013m().m41075b(activity);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        RelativeLayout relativeLayout = new RelativeLayout(activity);
        this.f19796f = relativeLayout;
        relativeLayout.setLayoutParams(layoutParams3);
        FrameLayout frameLayout5 = new FrameLayout(activity);
        this.f19794d = frameLayout5;
        frameLayout5.setLayoutParams(layoutParams3);
        C7699b.m41013m().m41053a(this.f19794d);
        MapView mapView2 = this.f19791a;
        if (mapView2 != null && mapView2.getParent() != null) {
            ((ViewGroup) this.f19791a.getParent()).removeView(this.f19791a);
        }
        this.f19794d.addView(this.f19791a);
        RelativeLayout relativeLayout2 = this.f19796f;
        if (relativeLayout2 != null && relativeLayout2.getParent() != null) {
            ((ViewGroup) this.f19796f.getParent()).removeView(this.f19796f);
        }
        this.f19792b.addView(this.f19796f);
        FrameLayout frameLayout6 = this.f19794d;
        if (frameLayout6 != null && frameLayout6.getParent() != null) {
            ((ViewGroup) this.f19794d.getParent()).removeView(this.f19794d);
        }
        this.f19792b.addView(this.f19794d);
        View view2 = this.f19805o;
        if (view2 != null && view2.getParent() != null) {
            ((ViewGroup) this.f19805o.getParent()).removeView(this.f19805o);
        }
        this.f19792b.addView(this.f19805o);
        return this.f19792b;
    }

    /* JADX INFO: renamed from: c */
    public void m17234c(Activity activity) {
        ArEngineHelper.m41871a().m41874a(activity, this.f19796f, true);
        m17209k();
        m17201a(activity);
    }

    /* JADX INFO: renamed from: d */
    public void m17237d(boolean z10) {
        if (!z10) {
            MapView mapView = this.f19791a;
            if (mapView != null && mapView.getParent() != null) {
                ((ViewGroup) this.f19791a.getParent()).removeView(this.f19791a);
            }
            FrameLayout frameLayout = this.f19793c;
            if (frameLayout != null) {
                frameLayout.addView(this.f19791a);
            }
            C7699b c7699bM41013m = C7699b.m41013m();
            C7699b.j jVar = C7699b.j.LIGHT;
            c7699bM41013m.m41090d(jVar.m41133a());
            C7699b.m41013m().m41086c(jVar.m41133a());
        }
        C7699b.m41013m().m41069a(z10);
    }

    /* JADX INFO: renamed from: e */
    public MapView m17238e() {
        return this.f19791a;
    }

    /* JADX INFO: renamed from: f */
    public boolean m17239f() {
        return WNavigatorWrapper.getWNavigator().m41115q();
    }

    /* JADX INFO: renamed from: g */
    public WalkNaviLocationResult m17240g() {
        C7834c c7834cM41096f;
        C7699b wNavigator = BNavigatorWrapper.getWNavigator();
        if (wNavigator == null || (c7834cM41096f = wNavigator.m41096f()) == null) {
            return null;
        }
        C7833b c7833bM42186b = c7834cM41096f.m42186b();
        C7835d c7835dM42187c = c7834cM41096f.m42187c();
        if (c7833bM42186b == null || c7835dM42187c == null) {
            return null;
        }
        WalkNaviLocationResult walkNaviLocationResult = new WalkNaviLocationResult();
        walkNaviLocationResult.setCurRouteShapeIdx(c7833bM42186b.m42181a());
        walkNaviLocationResult.setGpsDirection(c7835dM42187c.m42192a());
        walkNaviLocationResult.setGpsSpeed(c7835dM42187c.m42196d());
        walkNaviLocationResult.setGpsLatitude(c7835dM42187c.m42194b());
        walkNaviLocationResult.setGpsLongitude(c7835dM42187c.m42195c());
        walkNaviLocationResult.setPostDirection(c7835dM42187c.m42197e());
        walkNaviLocationResult.setPostSpeed(c7835dM42187c.m42200h());
        walkNaviLocationResult.setPostLatitude(c7835dM42187c.m42198f());
        walkNaviLocationResult.setPostLongitude(c7835dM42187c.m42199g());
        return walkNaviLocationResult;
    }

    /* JADX INFO: renamed from: h */
    public WalkRouteResult m17241h() {
        C7834c c7834cM41096f;
        C7839g c7839gM42189d;
        C7699b wNavigator = WNavigatorWrapper.getWNavigator();
        if (wNavigator == null || (c7834cM41096f = wNavigator.m41096f()) == null || (c7839gM42189d = c7834cM41096f.m42189d()) == null) {
            return null;
        }
        WalkRouteResult walkRouteResult = new WalkRouteResult();
        walkRouteResult.setDistance(c7839gM42189d.m42226c());
        walkRouteResult.setDuration(c7839gM42189d.m42227d());
        walkRouteResult.setLightCount(m17236d());
        ArrayList<LatLng> arrayListM42225b = c7839gM42189d.m42225b();
        if (arrayListM42225b != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                ArrayList<LatLng> arrayList = new ArrayList<>(arrayListM42225b.size());
                Iterator<LatLng> it = arrayListM42225b.iterator();
                while (it.hasNext()) {
                    LatLng latLngBaiduToGcj = CoordTrans.baiduToGcj(it.next());
                    if (latLngBaiduToGcj != null) {
                        arrayList.add(latLngBaiduToGcj);
                    }
                }
                arrayListM42225b = arrayList;
            }
            walkRouteResult.setPositions(arrayListM42225b);
        }
        return walkRouteResult;
    }

    /* JADX INFO: renamed from: i */
    public ArrayList<BaseNpcModel> m17242i() {
        return C7699b.m41013m().m41024K();
    }

    /* JADX INFO: renamed from: j */
    public List<WalkRouteResult> m17243j() {
        List<C7826a> listM42326b;
        WalkPlan walkPlanM41026M = C7699b.m41013m().m41026M();
        if (walkPlanM41026M == null || (listM42326b = C7856g.m42326b(walkPlanM41026M)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listM42326b.size());
        for (C7826a c7826a : listM42326b) {
            WalkRouteResult walkRouteResult = new WalkRouteResult();
            walkRouteResult.setDistance(c7826a.m42155a());
            walkRouteResult.setDuration(c7826a.m42158b());
            walkRouteResult.setLightCount(c7826a.m42160c());
            walkRouteResult.setPositions(c7826a.m42162d());
            walkRouteResult.setRouteIndex(c7826a.m42164e());
            arrayList.add(walkRouteResult);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public void m17244l() {
        C7699b.m41013m().m41031S();
    }

    /* JADX INFO: renamed from: m */
    public void m17245m() {
        MapView mapView;
        C7823g.m42104c().m42112b();
        if (this.f19804n != null) {
            BNavigatorWrapper.getWNavigator().m41123y().m42081b(this.f19804n);
        }
        if (WorkModeConfig.m41893b().m41900d() && ArEngineHelper.m41871a() != null) {
            ArEngineHelper.m41871a().m41886i();
            ArEngineHelper.m41871a().m41883f();
        }
        MapView mapView2 = this.f19791a;
        if (mapView2 != null) {
            mapView2.getMap().clear();
            this.f19791a.onDestroy();
            this.f19791a = null;
        }
        FrameLayout frameLayout = this.f19794d;
        if (frameLayout != null && (mapView = this.f19791a) != null) {
            frameLayout.removeView(mapView);
        }
        FrameLayout frameLayout2 = this.f19794d;
        if (frameLayout2 != null && frameLayout2.getParent() != null) {
            ((ViewGroup) this.f19794d.getParent()).removeAllViews();
        }
        this.f19794d = null;
        FrameLayout frameLayout3 = this.f19792b;
        if (frameLayout3 != null && frameLayout3.getParent() != null) {
            ((ViewGroup) this.f19792b.getParent()).removeAllViews();
        }
        this.f19792b = null;
        FrameLayout frameLayout4 = this.f19793c;
        if (frameLayout4 != null && frameLayout4.getParent() != null) {
            ((ViewGroup) this.f19793c.getParent()).removeAllViews();
        }
        this.f19793c = null;
    }

    /* JADX INFO: renamed from: n */
    public void m17246n() {
        if (WorkModeConfig.m41893b().m41900d() && ArEngineHelper.m41871a() != null) {
            ArEngineHelper.m41871a().m41884g();
        }
        MapView mapView = this.f19791a;
        if (mapView != null) {
            mapView.onPause();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m17247o() {
        RelativeLayout relativeLayout = this.f19796f;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        MapView mapView = this.f19791a;
        if (mapView == null || this.f19794d == null) {
            return;
        }
        if (mapView.getParent() != null) {
            ((ViewGroup) this.f19791a.getParent()).removeView(this.f19791a);
        }
        this.f19791a.getMap().showSDKLayer();
        this.f19791a.getMap().setPixelFormatTransparent(false);
        C7699b.m41013m().m41117s().m42446j();
        C7699b.m41013m().m41117s().m42436b(true);
        C7699b.m41013m().m41117s().m42447k();
        this.f19791a.getMap().setMapStatus(MapStatusUpdateFactory.zoomTo(19.0f));
        this.f19791a.getMap().setBaiduHeatMapEnabled(false);
        this.f19791a.getMap().setTrafficEnabled(false);
        this.f19794d.addView(this.f19791a);
        this.f19794d.setVisibility(0);
    }

    /* JADX INFO: renamed from: p */
    public void m17248p() {
        ArCameraView arCameraView;
        RelativeLayout relativeLayout = this.f19795e;
        if (relativeLayout == null || (arCameraView = this.f19797g) == null) {
            return;
        }
        relativeLayout.removeView(arCameraView);
        this.f19797g.releaseCamera();
        this.f19797g = null;
        this.f19795e = null;
    }

    /* JADX INFO: renamed from: q */
    public void m17249q() {
        if (WorkModeConfig.m41893b().m41900d() && ArEngineHelper.m41871a() != null) {
            ArEngineHelper.m41871a().m41885h();
        }
        MapView mapView = this.f19791a;
        if (mapView != null) {
            mapView.onResume();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.controllers.b.a$h */
    public class h implements InterfaceC7828b {
        private h() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p218k.InterfaceC7828b
        /* JADX INFO: renamed from: a */
        public void mo16560a(C7836a c7836a) {
            BackgroundDrawNaviLayer backgroundDrawNaviLayer = C3922a.this.f19800j;
            if (backgroundDrawNaviLayer == null) {
                return;
            }
            backgroundDrawNaviLayer.updateHeading(c7836a.f38188d);
        }

        public /* synthetic */ h(C3922a c3922a, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.controllers.b.a$i */
    public class i implements InterfaceC7812b {
        private i() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7812b
        /* JADX INFO: renamed from: a */
        public void mo16561a(C7833b c7833b) {
            if (C3922a.this.f19803m != null) {
                C3922a.this.f19803m.onNaviLocationUpdate(C3922a.this.m17240g());
            }
        }

        public /* synthetic */ i(C3922a c3922a, a aVar) {
            this();
        }

        @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7812b
        /* JADX INFO: renamed from: a */
        public void mo16562a(C7835d c7835d) {
            if (C3922a.this.f19803m != null) {
                C3922a.this.f19803m.onNaviLocationUpdate(C3922a.this.m17240g());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.controllers.b.a$d */
    public class d implements InterfaceC7822f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IWNaviCalcRouteListener f19815a;

        public d(IWNaviCalcRouteListener iWNaviCalcRouteListener) {
            this.f19815a = iWNaviCalcRouteListener;
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        /* JADX INFO: renamed from: a */
        public void mo16550a(int i10) {
            IWNaviCalcRouteListener iWNaviCalcRouteListener = this.f19815a;
            if (iWNaviCalcRouteListener != null) {
                iWNaviCalcRouteListener.onNaviCalcRouteFail(WalkRoutePlanError.PARSE_FAIL);
            }
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        public void onRoutePlanStart() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        public void onRoutePlanSuccess() {
            IWNaviCalcRouteListener iWNaviCalcRouteListener = this.f19815a;
            if (iWNaviCalcRouteListener != null) {
                iWNaviCalcRouteListener.onNaviCalcRouteSuccess();
            }
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        /* JADX INFO: renamed from: a */
        public void mo16549a() {
        }
    }

    /* JADX INFO: renamed from: c */
    public void m17235c(boolean z10) {
        BNavigatorWrapper.getWNavigator().m41091d(z10);
    }

    /* JADX INFO: renamed from: c */
    public AbsBackgroundDrawNaviLayer m17233c() {
        return this.f19800j;
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.controllers.b.a$g */
    public class g implements InterfaceC7811a {

        /* JADX INFO: renamed from: a */
        private final Bundle f19822a = new Bundle();

        public g() {
            onNaviLocationUpdate();
        }

        /* JADX INFO: renamed from: a */
        private GeoPoint m17252a(double d10, double d11) {
            LatLng latLng = new LatLng(d10, d11);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            return CoordUtil.ll2mcDirect(latLng);
        }

        @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
        /* JADX INFO: renamed from: b */
        public void mo16555b(Bundle bundle) {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
        /* JADX INFO: renamed from: c */
        public void mo16556c(Bundle bundle) {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
        /* JADX INFO: renamed from: d */
        public void mo16557d(Bundle bundle) {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
        /* JADX INFO: renamed from: e */
        public void mo16558e(Bundle bundle) {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
        /* JADX INFO: renamed from: f */
        public void mo16559f(Bundle bundle) {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
        public void onNaviLocationUpdate() {
            C7699b wNavigator;
            C7794a c7794aM41116r;
            BackgroundDrawNaviLayer backgroundDrawNaviLayer = C3922a.this.f19800j;
            if (backgroundDrawNaviLayer == null || (wNavigator = BNavigatorWrapper.getWNavigator()) == null || (c7794aM41116r = wNavigator.m41116r()) == null) {
                return;
            }
            this.f19822a.clear();
            if (c7794aM41116r.m41960k(this.f19822a) != 0) {
                return;
            }
            C7838f c7838f = new C7838f(this.f19822a);
            BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity = new BackgroundNaviRealTimeInfoEntity();
            LatLng latLngM42215i = c7838f.m42215i();
            if (latLngM42215i != null) {
                backgroundNaviRealTimeInfoEntity.setStPosX(latLngM42215i.longitude);
                backgroundNaviRealTimeInfoEntity.setStPosY(latLngM42215i.latitude);
            }
            LatLng latLngM42214h = c7838f.m42214h();
            if (latLngM42214h != null) {
                backgroundNaviRealTimeInfoEntity.setStCurStartPosX(latLngM42214h.longitude);
                backgroundNaviRealTimeInfoEntity.setStCurStartPosY(latLngM42214h.latitude);
            }
            LatLng latLngM42213g = c7838f.m42213g();
            if (latLngM42213g != null) {
                backgroundNaviRealTimeInfoEntity.setStCurRouteProjectPosX(latLngM42213g.longitude);
                backgroundNaviRealTimeInfoEntity.setStCurRouteProjectPosY(latLngM42213g.latitude);
            }
            backgroundNaviRealTimeInfoEntity.setnCurRouteShapeIdx(c7838f.m42207a());
            backgroundNaviRealTimeInfoEntity.setRotateAngle(c7838f.m42211e());
            backgroundNaviRealTimeInfoEntity.setRouteAngle(c7838f.m42212f());
            backgroundNaviRealTimeInfoEntity.setbIsNearOrFarawayStatus(c7838f.m42218l());
            backgroundNaviRealTimeInfoEntity.setbMatchPosLinkIsUnverified(c7838f.m42217k());
            backgroundNaviRealTimeInfoEntity.setbGuide(c7838f.m42216j());
            backgroundNaviRealTimeInfoEntity.setMapLevel(c7838f.m42208b());
            backgroundNaviRealTimeInfoEntity.setbRedLine(c7838f.m42219m());
            backgroundNaviRealTimeInfoEntity.setNaviType(c7838f.m42210d());
            backgroundNaviRealTimeInfoEntity.setNaviScene(c7838f.m42209c());
            WalkNaviLocationResult walkNaviLocationResultM17240g = C3922a.this.m17240g();
            BackgroundNaviLocEntity backgroundNaviLocEntity = new BackgroundNaviLocEntity();
            backgroundNaviLocEntity.setCurRouteShapeIdx(walkNaviLocationResultM17240g.getCurRouteShapeIdx());
            backgroundNaviLocEntity.setGpsSpeed(walkNaviLocationResultM17240g.getGpsSpeed());
            backgroundNaviLocEntity.setGpsDirection(walkNaviLocationResultM17240g.getGpsDirection());
            GeoPoint geoPointM17252a = m17252a(walkNaviLocationResultM17240g.getGpsLatitude(), walkNaviLocationResultM17240g.getGpsLongitude());
            backgroundNaviLocEntity.setGpsLatitude(geoPointM17252a.getLatitude());
            backgroundNaviLocEntity.setGpsLongitude(geoPointM17252a.getLongitude());
            backgroundNaviLocEntity.setPostSpeed(walkNaviLocationResultM17240g.getPostSpeed());
            backgroundNaviLocEntity.setPostDirection(walkNaviLocationResultM17240g.getPostDirection());
            GeoPoint geoPointM17252a2 = m17252a(walkNaviLocationResultM17240g.getPostLatitude(), walkNaviLocationResultM17240g.getPostLongitude());
            backgroundNaviLocEntity.setPostLatitude(geoPointM17252a2.getLatitude());
            backgroundNaviLocEntity.setPostLongitude(geoPointM17252a2.getLongitude());
            backgroundDrawNaviLayer.updateNaviRealTimeInfo(backgroundNaviRealTimeInfoEntity, backgroundNaviLocEntity);
        }

        @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
        /* JADX INFO: renamed from: a */
        public void mo16554a(byte[] bArr) {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
        /* JADX INFO: renamed from: a */
        public void mo16553a(Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: d */
    public int m17236d() {
        Bundle[] bundleArrM41113o;
        C7699b wNavigator = WNavigatorWrapper.getWNavigator();
        if (wNavigator == null || (bundleArrM41113o = wNavigator.m41113o()) == null) {
            return -1;
        }
        return bundleArrM41113o.length;
    }

    /* JADX INFO: renamed from: a */
    public void m17216a(Context context, EngineOptions engineOptions, IWEngineInitListener iWEngineInitListener) {
        if (iWEngineInitListener != null) {
            if (SDKInitializer.getAgreePrivacy()) {
                this.f19798h.loadAuth(context, new j(this.f19799i));
                if (this.f19791a == null) {
                    this.f19791a = new MapView(context);
                }
                C7699b.m41013m().m41050a(context, this.f19791a);
                long id2 = WNaviBaiduMap.getId();
                if (engineOptions == null) {
                    engineOptions = new EngineOptions.Builder().setLanguageType(MapLanguage.CHINESE).build();
                }
                if (engineOptions.getLanguageType() == MapLanguage.ENGLISH && !PermissionUtils.getInstance().isEnglishWalkBikeNaviAuthorized()) {
                    engineOptions = engineOptions.newBuilder().setLanguageType(MapLanguage.CHINESE).build();
                }
                C7699b.m41013m().m41049a(context, id2, engineOptions, new a(iWEngineInitListener));
                return;
            }
            iWEngineInitListener.engineInitFail();
            throw new BaiduMapSDKException("not agree privacyMode, if you want to use walk navigation please invoke SDKInitializer.setAgreePrivacy(Context, boolean) function");
        }
        throw new C3921a("BDMapSDKException: engine init listener cannot be null");
    }

    /* JADX INFO: renamed from: a */
    public void m17215a(Activity activity, IWRouteGuidanceListener iWRouteGuidanceListener) {
        WNavigatorWrapper.getWNavigator().m41047a(activity, iWRouteGuidanceListener);
    }

    /* JADX INFO: renamed from: a */
    public void m17220a(IWTTSPlayer iWTTSPlayer) {
        C7823g.m42104c().m42108a(iWTTSPlayer);
    }

    /* JADX INFO: renamed from: a */
    public void m17227a(WLocData wLocData) {
        C7699b.m41013m().m41066a(wLocData);
    }

    /* JADX INFO: renamed from: a */
    public void m17223a(WalkNaviDisplayOption walkNaviDisplayOption) {
        C7699b.m41013m().m41063a(walkNaviDisplayOption);
    }

    /* JADX INFO: renamed from: a */
    public void m17228a(ArrayList<BaseNpcModel> arrayList) {
        C7699b.m41013m().m41087c(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m17222a(BaseNpcModel baseNpcModel) {
        C7699b.m41013m().m41062a(baseNpcModel);
    }

    /* JADX INFO: renamed from: a */
    public void m17218a(IWMoreNPCModelOnClickListener iWMoreNPCModelOnClickListener) {
        C7699b.m41013m().m41058a(iWMoreNPCModelOnClickListener);
    }

    /* JADX INFO: renamed from: a */
    public void m17219a(IWNPCLoadAndInitListener iWNPCLoadAndInitListener) {
        C7699b.m41013m().m41060a(iWNPCLoadAndInitListener);
    }

    /* JADX INFO: renamed from: a */
    public void m17213a(int i10) {
        C7699b.m41013m().m41090d(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m17214a(Activity activity, int i10, WalkNaviModeSwitchListener walkNaviModeSwitchListener) {
        this.f19808r = walkNaviModeSwitchListener;
        if (WorkModeConfig.m41893b().m41904h()) {
            m17247o();
            this.f19808r.onSuccess();
            EngineOptions engineOptionsM41106i = C7699b.m41013m().m41106i();
            float f10 = (engineOptionsM41106i == null || engineOptionsM41106i.getLanguageType() != MapLanguage.ENGLISH) ? 22.0f : 19.0f;
            this.f19791a.getMap().setMaxAndMinZoomLevel(f10, this.f19791a.getMap().getMinZoomLevel());
            this.f19791a.getMap().setMapStatus(MapStatusUpdateFactory.zoomTo(Math.min(f10, this.f19791a.getMapLevel())));
            return;
        }
        if (WorkModeConfig.m41893b().m41900d()) {
            if (!PermissionUtils.getInstance().isWalkARNaviAuthorized()) {
                this.f19808r.onFailed();
            } else if (activity.checkSelfPermission(Permission.CAMERA) != 0) {
                activity.requestPermissions(new String[]{Permission.CAMERA}, 3001);
            } else {
                m17234c(activity);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17201a(Activity activity) {
        MapView mapView;
        FrameLayout frameLayout = this.f19794d;
        if (frameLayout != null && (mapView = this.f19791a) != null) {
            frameLayout.removeView(mapView);
            this.f19794d.setVisibility(8);
        }
        this.f19808r.onSuccess();
    }

    /* JADX INFO: renamed from: a */
    public void m17225a(InterfaceC7752c interfaceC7752c, int i10, IWNaviCalcRouteListener iWNaviCalcRouteListener) {
        WNavigatorWrapper.getWNavigator().m41014A().m42132a(new d(iWNaviCalcRouteListener));
        MapLanguage languageType = MapLanguage.CHINESE;
        EngineOptions engineOptionsM41106i = WNavigatorWrapper.getWNavigator().m41106i();
        if (engineOptionsM41106i != null) {
            languageType = engineOptionsM41106i.getLanguageType();
        }
        WNavigatorWrapper.getWNavigator().m41014A().m42127a(13, interfaceC7752c.mo41461a("route_data_mode", 0), i10, 0, interfaceC7752c.mo41473c("route_buff"), languageType, interfaceC7752c.mo41462a("road_prefer", "0"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m17203a(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public List<Polyline> m17211a(MapView mapView, MultiRouteDisplayOption multiRouteDisplayOption) {
        return m17210a(mapView, 0, multiRouteDisplayOption);
    }

    /* JADX INFO: renamed from: a */
    public void m17224a(WalkNaviRotateMode walkNaviRotateMode) {
        int i10 = f.f19821a[walkNaviRotateMode.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            return;
        }
        BNavigatorWrapper.getWNavigator().m41104h(i11);
    }

    /* JADX INFO: renamed from: a */
    public void m17229a(boolean z10) {
        BNavigatorWrapper.getWNavigator().m41082b(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m17217a(IWAuthListener iWAuthListener) {
        this.f19799i = iWAuthListener;
    }

    /* JADX INFO: renamed from: a */
    public void m17226a(OverLookingMode overLookingMode) {
        BNavigatorWrapper.getWNavigator().m41073a(overLookingMode);
    }

    /* JADX INFO: renamed from: a */
    public void m17221a(IWalkNaviLocationListener iWalkNaviLocationListener) {
        this.f19803m = iWalkNaviLocationListener;
    }

    /* JADX INFO: renamed from: a */
    public boolean m17230a(Context context) {
        C7699b wNavigator = BNavigatorWrapper.getWNavigator();
        if (wNavigator == null) {
            return false;
        }
        if (this.f19800j != null) {
            return true;
        }
        this.f19800j = new BackgroundDrawNaviLayer(context);
        BackgroundNaviEntity backgroundNaviEntity = new BackgroundNaviEntity();
        backgroundNaviEntity.setRouteShapePoints(wNavigator.m41096f().m42190e().m42230a());
        this.f19800j.updateEntity(backgroundNaviEntity);
        this.f19801k = new g();
        wNavigator.m41123y().m42077a(this.f19801k);
        this.f19802l = new h(this, null);
        wNavigator.m41015B().m42174a(this.f19802l);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m17212a() {
        C7699b wNavigator = BNavigatorWrapper.getWNavigator();
        if (wNavigator == null) {
            return;
        }
        if (this.f19801k != null) {
            wNavigator.m41123y().m42080b(this.f19801k);
            this.f19801k = null;
        }
        if (this.f19802l != null) {
            wNavigator.m41015B().m42175b(this.f19802l);
            this.f19802l = null;
        }
        this.f19800j = null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0040 A[PHI: r0 r5 r8
      0x0040: PHI (r0v3 com.baidu.mapapi.map.BitmapDescriptor) = (r0v2 com.baidu.mapapi.map.BitmapDescriptor), (r0v4 com.baidu.mapapi.map.BitmapDescriptor) binds: [B:22:0x0051, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r5v7 int) = (r5v5 int), (r5v8 int) binds: [B:22:0x0051, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:22:0x0051, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    private PolylineOptions m17200a(List<LatLng> list, int i10, boolean z10, MultiRouteDisplayOption multiRouteDisplayOption) {
        int noFocusRouteWidth;
        BitmapDescriptor noFocusRouteBitmapDescriptor = null;
        if (list == null || list.size() < 2) {
            return null;
        }
        PolylineOptions polylineOptions = new PolylineOptions();
        Bundle bundle = new Bundle();
        bundle.putInt("routeIndex", i10);
        polylineOptions.points(list);
        polylineOptions.extraInfo(bundle);
        int i11 = z10 ? -11950337 : -12883501;
        int i12 = 20;
        if (multiRouteDisplayOption != null) {
            if (z10) {
                noFocusRouteBitmapDescriptor = multiRouteDisplayOption.getFocusRouteBitmapDescriptor();
                int focusColor = multiRouteDisplayOption.getFocusColor();
                noFocusRouteWidth = multiRouteDisplayOption.getFocusRouteWidth();
                if (focusColor != 0) {
                    i11 = focusColor;
                }
                if (noFocusRouteWidth != 0) {
                    i12 = noFocusRouteWidth;
                }
            } else {
                noFocusRouteBitmapDescriptor = multiRouteDisplayOption.getNoFocusRouteBitmapDescriptor();
                int noFocusColor = multiRouteDisplayOption.getNoFocusColor();
                noFocusRouteWidth = multiRouteDisplayOption.getNoFocusRouteWidth();
                if (noFocusColor != 0) {
                    i11 = noFocusColor;
                }
                if (noFocusRouteWidth != 0) {
                    i12 = noFocusRouteWidth;
                }
            }
        }
        if (noFocusRouteBitmapDescriptor != null) {
            polylineOptions.customTexture(noFocusRouteBitmapDescriptor).dottedLine(true);
        } else {
            polylineOptions.color(i11);
        }
        polylineOptions.width(i12);
        return polylineOptions;
    }

    /* JADX INFO: renamed from: b */
    public boolean m17232b(boolean z10) {
        if (PermissionUtils.getInstance().isBWNaviTrafficLightAuthorized()) {
            return BNavigatorWrapper.getWNavigator().m41088c(z10);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m17205b() {
        BaiduMap map;
        MapView mapView = this.f19791a;
        if (mapView == null || (map = mapView.getMap()) == null) {
            return;
        }
        EngineOptions engineOptionsM41106i = C7699b.m41013m().m41106i();
        MapLanguage languageType = MapLanguage.CHINESE;
        if (engineOptionsM41106i != null) {
            languageType = engineOptionsM41106i.getLanguageType();
        }
        map.setMapLanguage(languageType);
        MapLanguage mapLanguage = MapLanguage.ENGLISH;
        float f10 = languageType == mapLanguage ? 19.0f : 22.0f;
        map.setMaxAndMinZoomLevel(f10, map.getMinZoomLevel());
        map.setMapStatus(MapStatusUpdateFactory.zoomTo(Math.min(mapView.getMapLevel(), f10)));
        map.setOnMapLoadedCallback(new e(map, f10, mapView));
        map.showOperateLayer(languageType != mapLanguage);
        map.showOperatePoiLayer(languageType != mapLanguage);
    }
}
