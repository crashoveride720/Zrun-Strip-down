package com.baidu.mapapi.bikenavi.controllers.p079a;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.baidu.entity.p068pb.WalkPlan;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.bikenavi.adapter.IBAuthListener;
import com.baidu.mapapi.bikenavi.adapter.IBEngineInitListener;
import com.baidu.mapapi.bikenavi.adapter.IBNaviCalcRouteListener;
import com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener;
import com.baidu.mapapi.bikenavi.adapter.IBTTSPlayer;
import com.baidu.mapapi.bikenavi.adapter.IBikeNaviLocationListener;
import com.baidu.mapapi.bikenavi.controllers.BNavigatorWrapper;
import com.baidu.mapapi.bikenavi.controllers.UnsupportedBikeNaviException;
import com.baidu.mapapi.bikenavi.model.BikeNaviDisplayOption;
import com.baidu.mapapi.bikenavi.model.BikeNaviLocationResult;
import com.baidu.mapapi.bikenavi.model.BikeNaviRotateMode;
import com.baidu.mapapi.bikenavi.model.BikeRoutePlanError;
import com.baidu.mapapi.bikenavi.model.BikeRouteResult;
import com.baidu.mapapi.bikenavi.model.MultiRouteDisplayOption;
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
import com.baidu.mapapi.walknavi.controllers.WNavigatorWrapper;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.license.ILicenseAuthManager;
import com.baidu.platform.comapi.license.ILicenseAuthManagerListener;
import com.baidu.platform.comapi.license.LicenseAuthManagerProvider;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p184e.InterfaceC7704a;
import com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a;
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
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7812b;
import com.baidu.platform.comapi.wnplatform.p216j.C7819c;
import com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f;
import com.baidu.platform.comapi.wnplatform.p216j.p217j.C7826a;
import com.baidu.platform.comapi.wnplatform.p218k.InterfaceC7828b;
import com.baidu.platform.comapi.wnplatform.p223p.C7856g;
import com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer;
import com.baidu.platform.comapi.wnplatform.walkmap.WNaviBaiduMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mapapi.bikenavi.controllers.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3764a {

    /* JADX INFO: renamed from: d */
    FrameLayout f17977d;

    /* JADX INFO: renamed from: e */
    FrameLayout f17978e;

    /* JADX INFO: renamed from: g */
    private IBAuthListener f17980g;

    /* JADX INFO: renamed from: h */
    private BackgroundDrawNaviLayer f17981h;

    /* JADX INFO: renamed from: i */
    private e f17982i;

    /* JADX INFO: renamed from: j */
    private f f17983j;

    /* JADX INFO: renamed from: k */
    private IBikeNaviLocationListener f17984k;

    /* JADX INFO: renamed from: l */
    private g f17985l;

    /* JADX INFO: renamed from: a */
    private MapView f17974a = null;

    /* JADX INFO: renamed from: b */
    private View f17975b = null;

    /* JADX INFO: renamed from: c */
    private View f17976c = null;

    /* JADX INFO: renamed from: f */
    private final ILicenseAuthManager f17979f = LicenseAuthManagerProvider.getInstance().getMultiScreenRidingNaviAuthManager();

    /* JADX INFO: renamed from: com.baidu.mapapi.bikenavi.controllers.a.a$a */
    public class a implements InterfaceC7704a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IBEngineInitListener f17986a;

        public a(IBEngineInitListener iBEngineInitListener) {
            this.f17986a = iBEngineInitListener;
        }

        @Override // com.baidu.platform.comapi.walknavi.p184e.InterfaceC7704a
        public void engineInitFail() {
            this.f17986a.engineInitFail();
        }

        @Override // com.baidu.platform.comapi.walknavi.p184e.InterfaceC7704a
        public void engineInitSuccess() {
            C3764a.this.m16515b();
            this.f17986a.engineInitSuccess();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.bikenavi.controllers.a.a$c */
    public class c implements BaiduMap.OnMapLoadedCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BaiduMap f17990a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ float f17991b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ MapView f17992c;

        public c(BaiduMap baiduMap, float f10, MapView mapView) {
            this.f17990a = baiduMap;
            this.f17991b = f10;
            this.f17992c = mapView;
        }

        @Override // com.baidu.mapapi.map.BaiduMap.OnMapLoadedCallback
        public void onMapLoaded() {
            BaiduMap baiduMap = this.f17990a;
            baiduMap.setMaxAndMinZoomLevel(this.f17991b, baiduMap.getMinZoomLevel());
            this.f17990a.setMapStatus(MapStatusUpdateFactory.zoomTo(this.f17992c.getMapLevel()));
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.bikenavi.controllers.a.a$d */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f17994a;

        static {
            int[] iArr = new int[BikeNaviRotateMode.values().length];
            f17994a = iArr;
            try {
                iArr[BikeNaviRotateMode.EN_Rotate_Mode_Car.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17994a[BikeNaviRotateMode.EN_Rotate_Mode_Map.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.bikenavi.controllers.a.a$h */
    public static class h implements ILicenseAuthManagerListener {

        /* JADX INFO: renamed from: a */
        private final IBAuthListener f17999a;

        public h(IBAuthListener iBAuthListener) {
            this.f17999a = iBAuthListener;
        }

        @Override // com.baidu.platform.comapi.license.ILicenseAuthManagerListener
        public void onError(String str, String str2, int i10, int i11, String str3) {
            IBAuthListener iBAuthListener = this.f17999a;
            if (iBAuthListener == null) {
                return;
            }
            iBAuthListener.auth(1, i11);
        }

        @Override // com.baidu.platform.comapi.license.ILicenseAuthManagerListener
        public void onSuccess(String str, String str2, int i10, Map<String, Integer> map) {
            Integer num;
            IBAuthListener iBAuthListener = this.f17999a;
            if (iBAuthListener == null) {
                return;
            }
            iBAuthListener.auth(1, (map == null || (num = map.get(str2)) == null || num.intValue() != 0) ? 201 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16515b() {
        BaiduMap map;
        MapView mapView = this.f17974a;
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
        map.setMapStatus(MapStatusUpdateFactory.zoomTo(mapView.getMapLevel()));
        map.setOnMapLoadedCallback(new c(map, f10, mapView));
        map.showOperateLayer(languageType != mapLanguage);
        map.showOperatePoiLayer(languageType != mapLanguage);
    }

    /* JADX INFO: renamed from: a */
    public View m16517a(Activity activity) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        BaseTTSPlayer.f38316b = activity;
        this.f17985l = new g(this, null);
        BNavigatorWrapper.getWNavigator().m41123y().m42078a(this.f17985l);
        if (C7699b.m41013m().m41109j() == C7699b.j.LIGHT.m41133a()) {
            FrameLayout frameLayout = new FrameLayout(activity);
            this.f17978e = frameLayout;
            frameLayout.setLayoutParams(layoutParams);
            this.f17976c = BNavigatorWrapper.getWNavigator().m41084c(activity);
            MapView mapView = this.f17974a;
            if (mapView != null && mapView.getParent() != null) {
                ((ViewGroup) this.f17974a.getParent()).removeView(this.f17974a);
            }
            this.f17978e.addView(this.f17974a);
            View view = this.f17976c;
            if (view != null && view.getParent() != null) {
                ((ViewGroup) this.f17976c.getParent()).removeView(this.f17976c);
            }
            this.f17978e.addView(this.f17976c);
            return this.f17978e;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.f17977d = frameLayout2;
        frameLayout2.setLayoutParams(layoutParams);
        this.f17975b = BNavigatorWrapper.getWNavigator().m41075b(activity);
        MapView mapView2 = this.f17974a;
        if (mapView2 != null && mapView2.getParent() != null) {
            ((ViewGroup) this.f17974a.getParent()).removeView(this.f17974a);
        }
        this.f17977d.addView(this.f17974a);
        View view2 = this.f17975b;
        if (view2 != null && view2.getParent() != null) {
            ((ViewGroup) this.f17975b.getParent()).removeView(this.f17975b);
        }
        this.f17977d.addView(this.f17975b);
        return this.f17977d;
    }

    /* JADX INFO: renamed from: c */
    public void m16537c(boolean z10) {
        BNavigatorWrapper.getWNavigator().m41091d(z10);
    }

    /* JADX INFO: renamed from: d */
    public BikeNaviLocationResult m16538d() {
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
        BikeNaviLocationResult bikeNaviLocationResult = new BikeNaviLocationResult();
        bikeNaviLocationResult.setCurRouteShapeIdx(c7833bM42186b.m42181a());
        bikeNaviLocationResult.setGpsDirection(c7835dM42187c.m42192a());
        bikeNaviLocationResult.setGpsSpeed(c7835dM42187c.m42196d());
        bikeNaviLocationResult.setGpsLatitude(c7835dM42187c.m42194b());
        bikeNaviLocationResult.setGpsLongitude(c7835dM42187c.m42195c());
        bikeNaviLocationResult.setPostDirection(c7835dM42187c.m42197e());
        bikeNaviLocationResult.setPostSpeed(c7835dM42187c.m42200h());
        bikeNaviLocationResult.setPostLatitude(c7835dM42187c.m42198f());
        bikeNaviLocationResult.setPostLongitude(c7835dM42187c.m42199g());
        return bikeNaviLocationResult;
    }

    /* JADX INFO: renamed from: e */
    public BikeRouteResult m16540e() {
        C7834c c7834cM41096f;
        C7839g c7839gM42189d;
        C7699b wNavigator = BNavigatorWrapper.getWNavigator();
        if (wNavigator == null || (c7834cM41096f = wNavigator.m41096f()) == null || (c7839gM42189d = c7834cM41096f.m42189d()) == null) {
            return null;
        }
        BikeRouteResult bikeRouteResult = new BikeRouteResult();
        bikeRouteResult.setDistance(c7839gM42189d.m42226c());
        bikeRouteResult.setDuration(c7839gM42189d.m42227d());
        bikeRouteResult.setLightCount(m16542g());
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
            bikeRouteResult.setPositions(arrayListM42225b);
        }
        return bikeRouteResult;
    }

    /* JADX INFO: renamed from: f */
    public List<BikeRouteResult> m16541f() {
        List<C7826a> listM42326b;
        WalkPlan walkPlanM41026M = C7699b.m41013m().m41026M();
        if (walkPlanM41026M == null || (listM42326b = C7856g.m42326b(walkPlanM41026M)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listM42326b.size());
        for (C7826a c7826a : listM42326b) {
            BikeRouteResult bikeRouteResult = new BikeRouteResult();
            bikeRouteResult.setDistance(c7826a.m42155a());
            bikeRouteResult.setDuration(c7826a.m42158b());
            bikeRouteResult.setLightCount(c7826a.m42160c());
            bikeRouteResult.setPositions(c7826a.m42162d());
            bikeRouteResult.setRouteIndex(c7826a.m42164e());
            arrayList.add(bikeRouteResult);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public int m16542g() {
        Bundle[] bundleArrM41113o;
        C7699b wNavigator = BNavigatorWrapper.getWNavigator();
        if (wNavigator == null || (bundleArrM41113o = wNavigator.m41113o()) == null) {
            return -1;
        }
        return bundleArrM41113o.length;
    }

    /* JADX INFO: renamed from: h */
    public MapView m16543h() {
        return this.f17974a;
    }

    /* JADX INFO: renamed from: i */
    public boolean m16544i() {
        return BNavigatorWrapper.getWNavigator().m41115q();
    }

    /* JADX INFO: renamed from: j */
    public void m16545j() {
        BNavigatorWrapper.getWNavigator().m41031S();
    }

    /* JADX INFO: renamed from: k */
    public void m16546k() {
        C7819c.m42086c().m42093b();
        if (this.f17985l != null) {
            BNavigatorWrapper.getWNavigator().m41123y().m42081b(this.f17985l);
            this.f17985l = null;
        }
        MapView mapView = this.f17974a;
        if (mapView != null) {
            mapView.getMap().clear();
            this.f17974a.onDestroy();
        }
        this.f17974a = null;
        FrameLayout frameLayout = this.f17977d;
        if (frameLayout != null && frameLayout.getParent() != null) {
            ((ViewGroup) this.f17977d.getParent()).removeAllViews();
        }
        this.f17977d = null;
        FrameLayout frameLayout2 = this.f17978e;
        if (frameLayout2 != null && frameLayout2.getParent() != null) {
            ((ViewGroup) this.f17978e.getParent()).removeAllViews();
        }
        this.f17978e = null;
    }

    /* JADX INFO: renamed from: l */
    public void m16547l() {
        MapView mapView = this.f17974a;
        if (mapView != null) {
            mapView.onPause();
        }
    }

    /* JADX INFO: renamed from: m */
    public void m16548m() {
        MapView mapView = this.f17974a;
        if (mapView != null) {
            mapView.onResume();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.bikenavi.controllers.a.a$f */
    public class f implements InterfaceC7828b {
        private f() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p218k.InterfaceC7828b
        /* JADX INFO: renamed from: a */
        public void mo16560a(C7836a c7836a) {
            BackgroundDrawNaviLayer backgroundDrawNaviLayer = C3764a.this.f17981h;
            if (backgroundDrawNaviLayer == null) {
                return;
            }
            backgroundDrawNaviLayer.updateHeading(c7836a.f38188d);
        }

        public /* synthetic */ f(C3764a c3764a, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.bikenavi.controllers.a.a$g */
    public class g implements InterfaceC7812b {
        private g() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7812b
        /* JADX INFO: renamed from: a */
        public void mo16561a(C7833b c7833b) {
            if (C3764a.this.f17984k != null) {
                C3764a.this.f17984k.onNaviLocationUpdate(C3764a.this.m16538d());
            }
        }

        public /* synthetic */ g(C3764a c3764a, a aVar) {
            this();
        }

        @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7812b
        /* JADX INFO: renamed from: a */
        public void mo16562a(C7835d c7835d) {
            if (C3764a.this.f17984k != null) {
                C3764a.this.f17984k.onNaviLocationUpdate(C3764a.this.m16538d());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.bikenavi.controllers.a.a$b */
    public class b implements InterfaceC7822f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IBNaviCalcRouteListener f17988a;

        public b(IBNaviCalcRouteListener iBNaviCalcRouteListener) {
            this.f17988a = iBNaviCalcRouteListener;
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        /* JADX INFO: renamed from: a */
        public void mo16550a(int i10) {
            IBNaviCalcRouteListener iBNaviCalcRouteListener = this.f17988a;
            if (iBNaviCalcRouteListener != null) {
                iBNaviCalcRouteListener.onNaviCalcRouteFail(BikeRoutePlanError.PARSE_FAIL);
            }
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        public void onRoutePlanStart() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        public void onRoutePlanSuccess() {
            IBNaviCalcRouteListener iBNaviCalcRouteListener = this.f17988a;
            if (iBNaviCalcRouteListener != null) {
                iBNaviCalcRouteListener.onNaviCalcRouteSuccess();
            }
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        /* JADX INFO: renamed from: a */
        public void mo16549a() {
        }
    }

    /* JADX INFO: renamed from: c */
    public AbsBackgroundDrawNaviLayer m16536c() {
        return this.f17981h;
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.bikenavi.controllers.a.a$e */
    public class e implements InterfaceC7811a {

        /* JADX INFO: renamed from: a */
        private final Bundle f17995a = new Bundle();

        public e() {
            onNaviLocationUpdate();
        }

        /* JADX INFO: renamed from: a */
        private GeoPoint m16551a(double d10, double d11) {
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
            BackgroundDrawNaviLayer backgroundDrawNaviLayer = C3764a.this.f17981h;
            if (backgroundDrawNaviLayer == null || (wNavigator = BNavigatorWrapper.getWNavigator()) == null || (c7794aM41116r = wNavigator.m41116r()) == null) {
                return;
            }
            this.f17995a.clear();
            if (c7794aM41116r.m41960k(this.f17995a) != 0) {
                return;
            }
            C7838f c7838f = new C7838f(this.f17995a);
            BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity = new BackgroundNaviRealTimeInfoEntity();
            LatLng latLngM42215i = c7838f.m42215i();
            if (latLngM42215i != null) {
                GeoPoint geoPointM16552a = m16552a(latLngM42215i);
                backgroundNaviRealTimeInfoEntity.setStPosX(geoPointM16552a.getLongitude());
                backgroundNaviRealTimeInfoEntity.setStPosY(geoPointM16552a.getLatitude());
            }
            LatLng latLngM42214h = c7838f.m42214h();
            if (latLngM42214h != null) {
                GeoPoint geoPointM16552a2 = m16552a(latLngM42214h);
                backgroundNaviRealTimeInfoEntity.setStCurStartPosX(geoPointM16552a2.getLongitude());
                backgroundNaviRealTimeInfoEntity.setStCurStartPosY(geoPointM16552a2.getLatitude());
            }
            LatLng latLngM42213g = c7838f.m42213g();
            if (latLngM42213g != null) {
                GeoPoint geoPointM16552a3 = m16552a(latLngM42213g);
                backgroundNaviRealTimeInfoEntity.setStCurRouteProjectPosX(geoPointM16552a3.getLongitude());
                backgroundNaviRealTimeInfoEntity.setStCurRouteProjectPosY(geoPointM16552a3.getLatitude());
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
            BikeNaviLocationResult bikeNaviLocationResultM16538d = C3764a.this.m16538d();
            BackgroundNaviLocEntity backgroundNaviLocEntity = new BackgroundNaviLocEntity();
            backgroundNaviLocEntity.setCurRouteShapeIdx(bikeNaviLocationResultM16538d.getCurRouteShapeIdx());
            backgroundNaviLocEntity.setGpsSpeed(bikeNaviLocationResultM16538d.getGpsSpeed());
            backgroundNaviLocEntity.setGpsDirection(bikeNaviLocationResultM16538d.getGpsDirection());
            GeoPoint geoPointM16551a = m16551a(bikeNaviLocationResultM16538d.getGpsLatitude(), bikeNaviLocationResultM16538d.getGpsLongitude());
            backgroundNaviLocEntity.setGpsLatitude(geoPointM16551a.getLatitude());
            backgroundNaviLocEntity.setGpsLongitude(geoPointM16551a.getLongitude());
            backgroundNaviLocEntity.setPostSpeed(bikeNaviLocationResultM16538d.getPostSpeed());
            backgroundNaviLocEntity.setPostDirection(bikeNaviLocationResultM16538d.getPostDirection());
            GeoPoint geoPointM16551a2 = m16551a(bikeNaviLocationResultM16538d.getPostLatitude(), bikeNaviLocationResultM16538d.getPostLongitude());
            backgroundNaviLocEntity.setPostLatitude(geoPointM16551a2.getLatitude());
            backgroundNaviLocEntity.setPostLongitude(geoPointM16551a2.getLongitude());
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

        /* JADX INFO: renamed from: a */
        private GeoPoint m16552a(LatLng latLng) {
            return CoordUtil.ll2mcDirect(CoordTrans.wgsToBaidu(latLng));
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m16535b(boolean z10) {
        if (PermissionUtils.getInstance().isBWNaviTrafficLightAuthorized()) {
            return BNavigatorWrapper.getWNavigator().m41088c(z10);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void m16539d(boolean z10) {
        if (!z10) {
            MapView mapView = this.f17974a;
            if (mapView != null && mapView.getParent() != null) {
                ((ViewGroup) this.f17974a.getParent()).removeView(this.f17974a);
            }
            FrameLayout frameLayout = this.f17978e;
            if (frameLayout != null) {
                frameLayout.addView(this.f17974a);
            }
            C7699b c7699bM41013m = C7699b.m41013m();
            C7699b.j jVar = C7699b.j.LIGHT;
            c7699bM41013m.m41090d(jVar.m41133a());
            C7699b.m41013m().m41086c(jVar.m41133a());
        }
        C7699b.m41013m().m41069a(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m16523a(Context context, EngineOptions engineOptions, IBEngineInitListener iBEngineInitListener) {
        if (iBEngineInitListener != null) {
            if (SDKInitializer.getAgreePrivacy()) {
                this.f17979f.loadAuth(context, new h(this.f17980g));
                if (this.f17974a == null) {
                    this.f17974a = new MapView(context);
                }
                C7699b.m41013m().m41048a(context);
                C7699b.m41013m().m41050a(context, this.f17974a);
                long id2 = WNaviBaiduMap.getId();
                C7799a.m42018b("mapHandle", "mapHandle " + id2);
                if (engineOptions == null) {
                    engineOptions = new EngineOptions.Builder().setLanguageType(MapLanguage.CHINESE).build();
                }
                if (engineOptions.getLanguageType() == MapLanguage.ENGLISH && !PermissionUtils.getInstance().isEnglishWalkBikeNaviAuthorized()) {
                    engineOptions = engineOptions.newBuilder().setLanguageType(MapLanguage.CHINESE).build();
                }
                C7699b.m41013m().m41049a(context, id2, engineOptions, new a(iBEngineInitListener));
                return;
            }
            iBEngineInitListener.engineInitFail();
            throw new BaiduMapSDKException("not agree privacyMode, if you want to use bike navigation, please invoke SDKInitializer.setAgreePrivacy(Context, boolean) function");
        }
        throw new UnsupportedBikeNaviException("BDMapSDKException: engine init listener cannot be null");
    }

    /* JADX INFO: renamed from: a */
    public void m16522a(Activity activity, IBRouteGuidanceListener iBRouteGuidanceListener) {
        BNavigatorWrapper.getWNavigator().m41046a(activity, iBRouteGuidanceListener);
    }

    /* JADX INFO: renamed from: a */
    public void m16525a(IBTTSPlayer iBTTSPlayer) {
        C7819c.m42086c().m42090a(iBTTSPlayer);
    }

    /* JADX INFO: renamed from: a */
    public void m16531a(WLocData wLocData) {
        C7699b.m41013m().m41066a(wLocData);
    }

    /* JADX INFO: renamed from: a */
    public void m16527a(BikeNaviDisplayOption bikeNaviDisplayOption) {
        C7699b.m41013m().m41056a(bikeNaviDisplayOption);
    }

    /* JADX INFO: renamed from: a */
    public void m16532a(String str) {
        BNavigatorWrapper.getWNavigator().m41020G().mo40259a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m16521a(int i10) {
        C7699b.m41013m().m41090d(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m16528a(BikeNaviRotateMode bikeNaviRotateMode) {
        int i10 = d.f17994a[bikeNaviRotateMode.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            } else {
                i11 = 0;
            }
        }
        BNavigatorWrapper.getWNavigator().m41104h(i11);
    }

    /* JADX INFO: renamed from: a */
    public void m16533a(boolean z10) {
        BNavigatorWrapper.getWNavigator().m41082b(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m16524a(IBAuthListener iBAuthListener) {
        this.f17980g = iBAuthListener;
    }

    /* JADX INFO: renamed from: a */
    public void m16530a(OverLookingMode overLookingMode) {
        BNavigatorWrapper.getWNavigator().m41073a(overLookingMode);
    }

    /* JADX INFO: renamed from: a */
    public void m16526a(IBikeNaviLocationListener iBikeNaviLocationListener) {
        this.f17984k = iBikeNaviLocationListener;
    }

    /* JADX INFO: renamed from: a */
    public boolean m16534a(Context context) {
        C7699b wNavigator = BNavigatorWrapper.getWNavigator();
        if (wNavigator == null) {
            return false;
        }
        if (this.f17981h != null) {
            return true;
        }
        this.f17981h = new BackgroundDrawNaviLayer(context);
        BackgroundNaviEntity backgroundNaviEntity = new BackgroundNaviEntity();
        backgroundNaviEntity.setRouteShapePoints(wNavigator.m41096f().m42190e().m42230a());
        this.f17981h.updateEntity(backgroundNaviEntity);
        this.f17982i = new e();
        wNavigator.m41123y().m42077a(this.f17982i);
        this.f17983j = new f(this, null);
        wNavigator.m41015B().m42174a(this.f17983j);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m16520a() {
        C7699b wNavigator = BNavigatorWrapper.getWNavigator();
        if (wNavigator == null) {
            return;
        }
        if (this.f17982i != null) {
            wNavigator.m41123y().m42080b(this.f17982i);
            this.f17982i = null;
        }
        if (this.f17983j != null) {
            wNavigator.m41015B().m42175b(this.f17983j);
            this.f17983j = null;
        }
        this.f17981h = null;
    }

    /* JADX INFO: renamed from: a */
    public List<Polyline> m16519a(MapView mapView, MultiRouteDisplayOption multiRouteDisplayOption) {
        return m16518a(mapView, 0, multiRouteDisplayOption);
    }

    /* JADX INFO: renamed from: a */
    public List<Polyline> m16518a(MapView mapView, int i10, MultiRouteDisplayOption multiRouteDisplayOption) {
        BaiduMap map;
        List<BikeRouteResult> listM16541f;
        PolylineOptions polylineOptionsM16512a;
        if (mapView == null || (map = mapView.getMap()) == null || (listM16541f = m16541f()) == null) {
            return null;
        }
        int size = listM16541f.size();
        ArrayList arrayList = new ArrayList(size);
        ArrayList arrayList2 = new ArrayList(size * 2);
        BikeRouteResult bikeRouteResult = null;
        for (BikeRouteResult bikeRouteResult2 : listM16541f) {
            List<LatLng> positions = bikeRouteResult2.getPositions();
            if (positions != null && positions.size() >= 2) {
                arrayList2.addAll(positions);
                int routeIndex = bikeRouteResult2.getRouteIndex();
                if (routeIndex == i10) {
                    bikeRouteResult = bikeRouteResult2;
                } else {
                    PolylineOptions polylineOptionsM16512a2 = m16512a(positions, routeIndex, false, multiRouteDisplayOption);
                    if (polylineOptionsM16512a2 != null) {
                        arrayList.add((Polyline) map.addOverlay(polylineOptionsM16512a2));
                    }
                }
            }
        }
        if (bikeRouteResult != null && (polylineOptionsM16512a = m16512a(bikeRouteResult.getPositions(), bikeRouteResult.getRouteIndex(), true, multiRouteDisplayOption)) != null) {
            arrayList.add((Polyline) map.addOverlay(polylineOptionsM16512a));
        }
        if (arrayList2.size() < 2) {
            return null;
        }
        map.setMapStatus(MapStatusUpdateFactory.newLatLngBounds(new LatLngBounds.Builder().include(arrayList2).build(), 100, 100, 100, 100));
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m16529a(InterfaceC7750a interfaceC7750a, int i10, IBNaviCalcRouteListener iBNaviCalcRouteListener) {
        WNavigatorWrapper.getWNavigator().m41014A().m42132a(new b(iBNaviCalcRouteListener));
        MapLanguage languageType = MapLanguage.CHINESE;
        EngineOptions engineOptionsM41106i = WNavigatorWrapper.getWNavigator().m41106i();
        if (engineOptionsM41106i != null) {
            languageType = engineOptionsM41106i.getLanguageType();
        }
        WNavigatorWrapper.getWNavigator().m41014A().m42127a(14, interfaceC7750a.mo41445a("route_data_mode", 0), i10, 0, interfaceC7750a.mo41454c("route_buff"), languageType, interfaceC7750a.mo41446a("road_prefer", "0"));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0040 A[PHI: r0 r5 r8
      0x0040: PHI (r0v3 com.baidu.mapapi.map.BitmapDescriptor) = (r0v2 com.baidu.mapapi.map.BitmapDescriptor), (r0v4 com.baidu.mapapi.map.BitmapDescriptor) binds: [B:22:0x0051, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r5v7 int) = (r5v5 int), (r5v8 int) binds: [B:22:0x0051, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:22:0x0051, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    private PolylineOptions m16512a(List<LatLng> list, int i10, boolean z10, MultiRouteDisplayOption multiRouteDisplayOption) {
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
}
