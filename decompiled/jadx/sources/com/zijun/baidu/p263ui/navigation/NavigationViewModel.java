package com.zijun.baidu.p263ui.navigation;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.location.BDLocation;
import com.baidu.mapapi.bikenavi.BikeNavigateHelper;
import com.baidu.mapapi.bikenavi.adapter.IBEngineInitListener;
import com.baidu.mapapi.bikenavi.adapter.IBRoutePlanListener;
import com.baidu.mapapi.bikenavi.model.BikeRoutePlanError;
import com.baidu.mapapi.bikenavi.params.BikeNaviLaunchParam;
import com.baidu.mapapi.bikenavi.params.BikeRouteNodeInfo;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.geocode.GeoCodeResult;
import com.baidu.mapapi.search.geocode.GeoCoder;
import com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeResult;
import com.baidu.mapapi.search.route.BikingRouteLine;
import com.baidu.mapapi.search.route.BikingRoutePlanOption;
import com.baidu.mapapi.search.route.BikingRouteResult;
import com.baidu.mapapi.search.route.DrivingRouteLine;
import com.baidu.mapapi.search.route.DrivingRoutePlanOption;
import com.baidu.mapapi.search.route.DrivingRouteResult;
import com.baidu.mapapi.search.route.IndoorRouteResult;
import com.baidu.mapapi.search.route.IntegralRouteResult;
import com.baidu.mapapi.search.route.MassTransitRouteResult;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapapi.search.route.RoutePlanSearch;
import com.baidu.mapapi.search.route.TransitRouteResult;
import com.baidu.mapapi.search.route.WalkingRouteLine;
import com.baidu.mapapi.search.route.WalkingRoutePlanOption;
import com.baidu.mapapi.search.route.WalkingRouteResult;
import com.baidu.mapapi.search.sug.OnGetSuggestionResultListener;
import com.baidu.mapapi.search.sug.SuggestionResult;
import com.baidu.mapapi.search.sug.SuggestionSearch;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.mapapi.tts.WNTTSManager;
import com.baidu.mapapi.tts.WNTTsInitConfig;
import com.baidu.mapapi.walknavi.WalkNavigateHelper;
import com.baidu.mapapi.walknavi.adapter.IWEngineInitListener;
import com.baidu.mapapi.walknavi.adapter.IWRoutePlanListener;
import com.baidu.mapapi.walknavi.model.WalkRoutePlanError;
import com.baidu.mapapi.walknavi.params.WalkNaviLaunchParam;
import com.baidu.mapapi.walknavi.params.WalkRouteNodeInfo;
import com.baidu.navisdk.adapter.BNRoutePlanNode;
import com.baidu.navisdk.adapter.BaiduNaviManagerFactory;
import com.baidu.navisdk.adapter.struct.BNTTsInitConfig;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.baidu.R$string;
import com.zijun.baidu.util.BaiduContextProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C15504g0;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p020ap.EnumC1304a;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p583qj.C17709h;
import p610rk.InterfaceC18152a;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationViewModel extends AbstractC1062w0 {
    public static final Companion Companion = new Companion(null);
    private static final long LOCATION_TIMEOUT_MS = 10000;
    private static final String TAG = "NavigationViewModel";
    public static BikingRouteLine currentBikeRouteLine;
    public static LocationInfo currentDriveEndPoint;
    public static DrivingRouteLine currentDriveRouteLine;
    public static LocationInfo currentDriveStartPoint;
    public static LatLng currentLatLng;
    public static MyLocationData currentLocationData;
    public static WalkingRouteLine currentWalkRouteLine;
    public static LatLng testPoint;
    private final InterfaceC2058w<BikingRouteLine> _bikeRouteLine;
    private final InterfaceC2058w<String> _cityName;
    private final InterfaceC2058w<LocationInfo> _currentLocation;
    private final InterfaceC2058w<SearchField> _currentSearchField;
    private final InterfaceC2058w<DrivingRouteLine> _driveRouteLine;
    private final InterfaceC2058w<LocationInfo> _endPoint;
    private final InterfaceC2058w<List<PoiItem>> _historyList;
    private final InterfaceC2058w<NavigationState> _navigationState;
    private final InterfaceC2058w<NavigationType> _navigationType;
    private final InterfaceC2058w<Boolean> _permissionsGranted;
    private final InterfaceC2058w<List<PoiItem>> _poiSearchResults;
    private final InterfaceC2058w<LocationInfo> _startPoint;
    private final InterfaceC2057v<UiEvent> _uiEvents;
    private final InterfaceC2058w<WalkingRouteLine> _walkRouteLine;
    private final InterfaceC2041k0<BikingRouteLine> bikeRouteLine;
    private final InterfaceC2041k0<String> cityName;
    private final InterfaceC2041k0<LocationInfo> currentLocation;
    private final InterfaceC2041k0<SearchField> currentSearchField;
    private final InterfaceC18152a deviceNavController = (InterfaceC18152a) C17709h.m86337d(InterfaceC18152a.class, new Object[0]);
    private InterfaceC20820b2 driveEngineStateJob;
    private final InterfaceC2041k0<DrivingRouteLine> driveRouteLine;
    private Handler driveRoutePlanHandler;
    private final InterfaceC2041k0<LocationInfo> endPoint;
    private boolean firstLocation;
    private final InterfaceC2041k0<List<PoiItem>> historyList;
    private boolean locationInitialized;
    private InterfaceC20820b2 locationTimeoutJob;
    private BikeNaviLaunchParam mBikeParam;
    private GeoCoder mGeoCoder;
    private boolean mNaviBikeEngineOn;
    private boolean mNaviBikeNaviPlanOn;
    private boolean mNaviWalkEngineOn;
    private boolean mNaviWalkNaviPlanOn;
    private RoutePlanSearch mRoutePlanSearch;
    private SpeechSynthesizer mSpeechSynthesizer;
    private SuggestionSearch mSuggestionSearch;
    private WalkNaviLaunchParam mWalkParam;
    private final InterfaceC2041k0<NavigationState> navigationState;
    private final InterfaceC2041k0<NavigationType> navigationType;
    private final InterfaceC2041k0<Boolean> permissionsGranted;
    private final InterfaceC2041k0<List<PoiItem>> poiSearchResults;
    private final InterfaceC2041k0<LocationInfo> startPoint;
    private final InterfaceC2021a0<UiEvent> uiEvents;
    private final InterfaceC2041k0<WalkingRouteLine> walkRouteLine;

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$failDriveNavigation$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$failDriveNavigation$1", m71961f = "NavigationViewModel.kt", m71962l = {BNDynamicOverlay.Key.ROUTE_EXPLAIN_BUBBLE}, m71963m = "invokeSuspend")
    public static final class C122001 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ String $message;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122001(String str, InterfaceC2014e<? super C122001> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$message = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122001(this.$message, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122001) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                NavigationViewModel.this._navigationState.setValue(NavigationState.IDLE);
                InterfaceC2057v interfaceC2057v = NavigationViewModel.this._uiEvents;
                UiEvent.ShowError showError = new UiEvent.ShowError(this.$message);
                this.label = 1;
                if (interfaceC2057v.emit(showError, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$initLocation$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$initLocation$1", m71961f = "NavigationViewModel.kt", m71962l = {328}, m71963m = "invokeSuspend")
    public static final class C122011 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        Object L$0;
        int label;

        public C122011(InterfaceC2014e<? super C122011> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122011(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122011) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                if (NavigationViewModel.this.locationInitialized) {
                    C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("定位已初始化，跳过", new Object[0]);
                    return C20221e0.f100007a;
                }
                NavigationViewModel.this.locationInitialized = true;
                try {
                    C15836a.a aVar = C15836a.f84054a;
                    aVar.m80962q(NavigationViewModel.TAG).mo80953a("开始初始化定位", new Object[0]);
                    NavigationViewModel.this.startLocationTimeout();
                    BDLocationManager bDLocationManager = BDLocationManager.getInstance();
                    final NavigationViewModel navigationViewModel = NavigationViewModel.this;
                    bDLocationManager.addListener(new BDLocationListener() { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel.initLocation.1.1
                        @Override // com.zijun.baidu.p263ui.navigation.BDLocationListener
                        public void onReceiveLocation(BDLocation bDLocation) {
                            if (bDLocation == null) {
                                C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80959n("定位结果为空", new Object[0]);
                                return;
                            }
                            int locType = bDLocation.getLocType();
                            C15836a.a aVar2 = C15836a.f84054a;
                            aVar2.m80962q(NavigationViewModel.TAG).mo80953a("定位结果: type=" + locType + ", lat=" + bDLocation.getLatitude() + ", lng=" + bDLocation.getLongitude() + ", addr=" + bDLocation.getAddrStr(), new Object[0]);
                            if (locType != 61 && locType != 66 && locType != 161) {
                                aVar2.m80962q(NavigationViewModel.TAG).mo80959n("定位失败，错误码: " + locType, new Object[0]);
                                return;
                            }
                            navigationViewModel.cancelLocationTimeout();
                            LatLng latLng = new LatLng(bDLocation.getLatitude(), bDLocation.getLongitude());
                            NavigationViewModel.currentLocationData = new MyLocationData.Builder().latitude(latLng.latitude).longitude(latLng.longitude).accuracy(bDLocation.getRadius()).direction(bDLocation.getDirection()).build();
                            NavigationViewModel.currentLatLng = latLng;
                            C20852i.m97865d(C1064x0.m5375a(navigationViewModel), null, null, new NavigationViewModel$initLocation$1$1$onReceiveLocation$1(navigationViewModel, latLng, bDLocation, null), 3, null);
                        }
                    });
                    BDLocationManager.getInstance().startLoc();
                    aVar.m80962q(NavigationViewModel.TAG).mo80953a("定位服务已启动", new Object[0]);
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80955c(e10, "初始化定位失败", new Object[0]);
                    NavigationViewModel.this.cancelLocationTimeout();
                    InterfaceC2057v interfaceC2057v = NavigationViewModel.this._uiEvents;
                    UiEvent.ShowError showError = new UiEvent.ShowError("定位初始化失败");
                    this.L$0 = C13441l.m71974a(e10);
                    this.label = 1;
                    if (interfaceC2057v.emit(showError, this) == objM10689f) {
                        return objM10689f;
                    }
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$initTTS$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$initTTS$1", m71961f = "NavigationViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C122021 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C122021(InterfaceC2014e<? super C122021> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C122021(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122021) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("初始化TTS", new Object[0]);
            Context context = BaiduContextProvider.INSTANCE.getContext();
            String string = context.getString(R$string.baidu_tts_auth_sn);
            string.getClass();
            String string2 = context.getString(R$string.baidu_tts_app_key);
            string2.getClass();
            String string3 = context.getString(R$string.baidu_tts_secret_key);
            string3.getClass();
            WNTTSManager.getInstance().initTTS(new WNTTsInitConfig.Builder().context(context).appKey(string2).secretKey(string3).authSn(string).build());
            WNTTSManager.getInstance().setOnTTSStateChangedListener(new WNTTSManager.IOnTTSPlayStateChangedListener() { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel.initTTS.1.1
                @Override // com.baidu.mapapi.tts.WNTTSManager.IOnTTSPlayStateChangedListener
                public void onPlayEnd(String str) {
                    C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80956h("TTS播放结束！", new Object[0]);
                }

                @Override // com.baidu.mapapi.tts.WNTTSManager.IOnTTSPlayStateChangedListener
                public void onPlayError(int i10, String str) {
                    C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80954b("TTS播放错误：" + i10 + "  " + str, new Object[0]);
                }

                @Override // com.baidu.mapapi.tts.WNTTSManager.IOnTTSPlayStateChangedListener
                public void onPlayStart() {
                    C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80956h("TTS播放开始！", new Object[0]);
                }
            });
            BaiduNaviManagerFactory.getTTSManager().initTTS(new BNTTsInitConfig.Builder().context(context).appId(context.getString(R$string.baidu_tts_app_id)).appKey(string2).secretKey(string3).authSn(string).build());
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$loadHistory$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$loadHistory$1", m71961f = "NavigationViewModel.kt", m71962l = {420}, m71963m = "invokeSuspend")
    public static final class C122031 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C122031(InterfaceC2014e<? super C122031> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122031(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122031) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                NavigationHistoryRepository navigationHistoryRepository = NavigationHistoryRepository.INSTANCE;
                this.label = 1;
                obj = navigationHistoryRepository.loadHistory(this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            List list = (List) obj;
            InterfaceC2058w interfaceC2058w = NavigationViewModel.this._historyList;
            List list2 = list;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((NavigationHistoryItem) it.next()).toPoiItem());
            }
            interfaceC2058w.setValue(arrayList);
            C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("加载历史记录: " + list.size() + " 条", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$onPermissionResult$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$onPermissionResult$1", m71961f = "NavigationViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C122041 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ boolean $granted;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122041(boolean z10, InterfaceC2014e<? super C122041> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$granted = z10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122041(this.$granted, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122041) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            NavigationViewModel.this._permissionsGranted.setValue(C13431b.m71954a(this.$granted));
            if (this.$granted && !NavigationViewModel.this.locationInitialized) {
                NavigationViewModel.this.initLocation();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$onPoiItemClicked$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$onPoiItemClicked$1", m71961f = "NavigationViewModel.kt", m71962l = {513, 522, 530, BNMapObserver.EventMapView.EVENT_CLICKED_DYNAMIC_LAYER_ITEM}, m71963m = "invokeSuspend")
    public static final class C122051 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ PoiItem $poiItem;
        int label;

        /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$onPoiItemClicked$1$WhenMappings */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SearchField.values().length];
                try {
                    iArr[SearchField.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SearchField.END.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122051(PoiItem poiItem, InterfaceC2014e<? super C122051> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$poiItem = poiItem;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122051(this.$poiItem, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122051) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00dc, code lost:
        
            if (r9.emit(r1, r8) == r0) goto L29;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1 || i10 == 2) {
                    C20234p.m95621b(obj);
                } else if (i10 == 3) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = NavigationViewModel.this._uiEvents;
                    UiEvent.HideKeyboard hideKeyboard = UiEvent.HideKeyboard.INSTANCE;
                    this.label = 4;
                } else {
                    if (i10 != 4) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                NavigationViewModel.this.startRoutePlanning();
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            int i11 = WhenMappings.$EnumSwitchMapping$0[((SearchField) NavigationViewModel.this._currentSearchField.getValue()).ordinal()];
            if (i11 == 1) {
                NavigationViewModel.this._startPoint.setValue(new LocationInfo(this.$poiItem.getLatLng(), this.$poiItem.getName(), (String) NavigationViewModel.this._cityName.getValue()));
                NavigationViewModel navigationViewModel = NavigationViewModel.this;
                PoiItem poiItem = this.$poiItem;
                this.label = 1;
                if (navigationViewModel.saveToHistory(poiItem, this) != objM10689f) {
                }
            } else {
                if (i11 != 2) {
                    C16666h.m83504a();
                    return null;
                }
                NavigationViewModel.this._endPoint.setValue(new LocationInfo(this.$poiItem.getLatLng(), this.$poiItem.getName(), (String) NavigationViewModel.this._cityName.getValue()));
                NavigationViewModel navigationViewModel2 = NavigationViewModel.this;
                PoiItem poiItem2 = this.$poiItem;
                this.label = 2;
                if (navigationViewModel2.saveToHistory(poiItem2, this) != objM10689f) {
                }
            }
            return objM10689f;
            NavigationViewModel.this._poiSearchResults.setValue(C20803r.m97725l());
            InterfaceC2057v interfaceC2057v2 = NavigationViewModel.this._uiEvents;
            UiEvent.HidePoiView hidePoiView = UiEvent.HidePoiView.INSTANCE;
            this.label = 3;
            if (interfaceC2057v2.emit(hidePoiView, this) != objM10689f) {
                InterfaceC2057v interfaceC2057v3 = NavigationViewModel.this._uiEvents;
                UiEvent.HideKeyboard hideKeyboard2 = UiEvent.HideKeyboard.INSTANCE;
                this.label = 4;
            }
            return objM10689f;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$onStartNavigationClicked$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$onStartNavigationClicked$1", m71961f = "NavigationViewModel.kt", m71962l = {816, 829, 835, 843, 850}, m71963m = "invokeSuspend")
    public static final class C122061 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$onStartNavigationClicked$1$WhenMappings */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[NavigationType.values().length];
                try {
                    iArr[NavigationType.WALK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[NavigationType.BIKE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[NavigationType.DRIVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public C122061(InterfaceC2014e<? super C122061> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122061(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122061) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:52:0x00f6  */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
        
            if (r8.emit(r1, r7) == r0) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00ad, code lost:
        
            if (r8.emit(r2, r7) == r0) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d1, code lost:
        
            if (r8.emit(r2, r7) == r0) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00f0, code lost:
        
            if (r8.emit(r2, r7) == r0) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0104, code lost:
        
            if (r8.emit(r1, r7) == r0) goto L54;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                if (i10 == 2) {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                if (i10 == 3) {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                if (i10 == 4) {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                if (i10 == 5) {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            boolean zBooleanValue = ((Boolean) NavigationViewModel.this._permissionsGranted.getValue()).booleanValue();
            NavigationViewModel navigationViewModel = NavigationViewModel.this;
            if (zBooleanValue) {
                int i11 = WhenMappings.$EnumSwitchMapping$0[((NavigationType) navigationViewModel._navigationType.getValue()).ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            C16666h.m83504a();
                            return null;
                        }
                        if (NavigationViewModel.currentDriveEndPoint == null || NavigationViewModel.this._endPoint.getValue() == null) {
                            InterfaceC2057v interfaceC2057v = NavigationViewModel.this._uiEvents;
                            UiEvent.ShowError showError = new UiEvent.ShowError("请在搜索结果列表中选择有效地址！");
                            this.label = 4;
                        } else {
                            InterfaceC2057v interfaceC2057v2 = NavigationViewModel.this._uiEvents;
                            UiEvent.ShowNaviModeDialog showNaviModeDialog = UiEvent.ShowNaviModeDialog.INSTANCE;
                            this.label = 5;
                        }
                    } else if (NavigationViewModel.this.mBikeParam == null) {
                        InterfaceC2057v interfaceC2057v3 = NavigationViewModel.this._uiEvents;
                        UiEvent.ShowError showError2 = new UiEvent.ShowError("请在搜索结果列表中选择有效地址！");
                        this.label = 3;
                    } else {
                        InterfaceC2057v interfaceC2057v4 = NavigationViewModel.this._uiEvents;
                        UiEvent.ShowNaviModeDialog showNaviModeDialog2 = UiEvent.ShowNaviModeDialog.INSTANCE;
                        this.label = 5;
                    }
                } else if (NavigationViewModel.this.mWalkParam == null) {
                    InterfaceC2057v interfaceC2057v5 = NavigationViewModel.this._uiEvents;
                    UiEvent.ShowError showError3 = new UiEvent.ShowError("请在搜索结果列表中选择有效地址！");
                    this.label = 2;
                } else {
                    InterfaceC2057v interfaceC2057v6 = NavigationViewModel.this._uiEvents;
                    UiEvent.ShowNaviModeDialog showNaviModeDialog3 = UiEvent.ShowNaviModeDialog.INSTANCE;
                    this.label = 5;
                }
            } else {
                InterfaceC2057v interfaceC2057v7 = navigationViewModel._uiEvents;
                String string = BaiduContextProvider.INSTANCE.getContext().getString(R$string.navigation_location_permission_required);
                string.getClass();
                UiEvent.ShowError showError4 = new UiEvent.ShowError(string);
                this.label = 1;
            }
            return objM10689f;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$planBikeRoute$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$planBikeRoute$1", m71961f = "NavigationViewModel.kt", m71962l = {693}, m71963m = "invokeSuspend")
    public static final class C122071 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C122071(InterfaceC2014e<? super C122071> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122071(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122071) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = NavigationViewModel.this._uiEvents;
                UiEvent.ShowError showError = new UiEvent.ShowError("路线规划失败");
                this.label = 1;
                if (interfaceC2057v.emit(showError, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            NavigationViewModel.this._navigationState.setValue(NavigationState.IDLE);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$planDriveRoute$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$planDriveRoute$1", m71961f = "NavigationViewModel.kt", m71962l = {803}, m71963m = "invokeSuspend")
    public static final class C122101 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C122101(InterfaceC2014e<? super C122101> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122101(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122101) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = NavigationViewModel.this._uiEvents;
                UiEvent.ShowError showError = new UiEvent.ShowError("路线规划失败");
                this.label = 1;
                if (interfaceC2057v.emit(showError, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            NavigationViewModel.this._navigationState.setValue(NavigationState.IDLE);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$planWalkRoute$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$planWalkRoute$1", m71961f = "NavigationViewModel.kt", m71962l = {747}, m71963m = "invokeSuspend")
    public static final class C122131 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C122131(InterfaceC2014e<? super C122131> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122131(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122131) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = NavigationViewModel.this._uiEvents;
                UiEvent.ShowError showError = new UiEvent.ShowError("路线规划失败");
                this.label = 1;
                if (interfaceC2057v.emit(showError, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            NavigationViewModel.this._navigationState.setValue(NavigationState.IDLE);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$saveToHistory$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel", m71961f = "NavigationViewModel.kt", m71962l = {542, 544}, m71963m = "saveToHistory")
    public static final class C122211 extends AbstractC13433d {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C122211(InterfaceC2014e<? super C122211> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NavigationViewModel.this.saveToHistory(null, this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$searchPoi$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$searchPoi$1", m71961f = "NavigationViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C122221 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C122221(InterfaceC2014e<? super C122221> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122221(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122221) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            NavigationViewModel.this._poiSearchResults.setValue(C20803r.m97725l());
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$setCurrentSearchField$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$setCurrentSearchField$1", m71961f = "NavigationViewModel.kt", m71962l = {554}, m71963m = "invokeSuspend")
    public static final class C122231 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ SearchField $field;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122231(SearchField searchField, InterfaceC2014e<? super C122231> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$field = searchField;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122231(this.$field, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122231) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                NavigationViewModel.this._currentSearchField.setValue(this.$field);
                InterfaceC2057v interfaceC2057v = NavigationViewModel.this._uiEvents;
                UiEvent.ShowPoiView showPoiView = UiEvent.ShowPoiView.INSTANCE;
                this.label = 1;
                if (interfaceC2057v.emit(showPoiView, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$startBikeNavi$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$startBikeNavi$1", m71961f = "NavigationViewModel.kt", m71962l = {1029}, m71963m = "invokeSuspend")
    public static final class C122281 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ int $naviMode;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122281(int i10, InterfaceC2014e<? super C122281> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$naviMode = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122281(this.$naviMode, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122281) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                try {
                    C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("初始化骑行导航引擎", new Object[0]);
                    BikeNavigateHelper bikeNavigateHelper = BikeNavigateHelper.getInstance();
                    Context context = BaiduContextProvider.INSTANCE.getContext();
                    final NavigationViewModel navigationViewModel = NavigationViewModel.this;
                    final int i11 = this.$naviMode;
                    bikeNavigateHelper.initNaviEngine(context, new IBEngineInitListener() { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel.startBikeNavi.1.1
                        @Override // com.baidu.mapapi.bikenavi.adapter.IBEngineInitListener
                        public void engineInitFail() {
                            C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80954b("骑行导航引擎初始化失败", new Object[0]);
                            navigationViewModel.mNaviBikeEngineOn = false;
                            BikeNavigateHelper.getInstance().unInitNaviEngine();
                            C20852i.m97865d(C1064x0.m5375a(navigationViewModel), null, null, new NavigationViewModel$startBikeNavi$1$1$engineInitFail$1(navigationViewModel, null), 3, null);
                        }

                        @Override // com.baidu.mapapi.bikenavi.adapter.IBEngineInitListener
                        public void engineInitSuccess() {
                            C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("骑行导航引擎初始化成功", new Object[0]);
                            navigationViewModel.mNaviBikeEngineOn = true;
                            navigationViewModel.routePlanWithBikeParam(i11);
                        }
                    });
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80955c(e10, "启动骑行导航异常", new Object[0]);
                    InterfaceC2057v interfaceC2057v = NavigationViewModel.this._uiEvents;
                    UiEvent.ShowError showError = new UiEvent.ShowError("启动导航失败");
                    this.L$0 = C13441l.m71974a(e10);
                    this.label = 1;
                    if (interfaceC2057v.emit(showError, this) == objM10689f) {
                        return objM10689f;
                    }
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$startLocationTimeout$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$startLocationTimeout$1", m71961f = "NavigationViewModel.kt", m71962l = {338, 342}, m71963m = "invokeSuspend")
    public static final class C122291 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C122291(InterfaceC2014e<? super C122291> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122291(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122291) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L17;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.label = 1;
                if (C20917x0.m98062a(NavigationViewModel.LOCATION_TIMEOUT_MS, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
            if (NavigationViewModel.this._currentLocation.getValue() == null) {
                C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80959n("定位超时（10000ms）", new Object[0]);
                InterfaceC2057v interfaceC2057v = NavigationViewModel.this._uiEvents;
                UiEvent.ShowError showError = new UiEvent.ShowError("定位超时，请检查GPS和网络设置");
                this.label = 2;
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$startNavigation$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$startNavigation$1", m71961f = "NavigationViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C122301 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ int $naviMode;
        int label;
        final /* synthetic */ NavigationViewModel this$0;

        /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$startNavigation$1$WhenMappings */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[NavigationType.values().length];
                try {
                    iArr[NavigationType.WALK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[NavigationType.BIKE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[NavigationType.DRIVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122301(int i10, NavigationViewModel navigationViewModel, InterfaceC2014e<? super C122301> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$naviMode = i10;
            this.this$0 = navigationViewModel;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C122301(this.$naviMode, this.this$0, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122301) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("开始导航: naviMode=" + this.$naviMode + ", type=" + this.this$0._navigationType.getValue(), new Object[0]);
            int i10 = WhenMappings.$EnumSwitchMapping$0[((NavigationType) this.this$0._navigationType.getValue()).ordinal()];
            if (i10 == 1) {
                this.this$0.startWalkNavi(this.$naviMode);
            } else if (i10 == 2) {
                this.this$0.startBikeNavi(this.$naviMode);
            } else {
                if (i10 != 3) {
                    C16666h.m83504a();
                    return null;
                }
                this.this$0.startDriveNavi(this.$naviMode);
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$startRoutePlanning$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$startRoutePlanning$1", m71961f = "NavigationViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C122311 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$startRoutePlanning$1$WhenMappings */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[NavigationType.values().length];
                try {
                    iArr[NavigationType.WALK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[NavigationType.BIKE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[NavigationType.DRIVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public C122311(InterfaceC2014e<? super C122311> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122311(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122311) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            LocationInfo locationInfo = (LocationInfo) NavigationViewModel.this._startPoint.getValue();
            LocationInfo locationInfo2 = (LocationInfo) NavigationViewModel.this._endPoint.getValue();
            if (locationInfo == null || locationInfo2 == null) {
                C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80959n("起点或终点未设置，无法规划路线", new Object[0]);
                return C20221e0.f100007a;
            }
            C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("开始路线规划: " + NavigationViewModel.this._navigationType.getValue(), new Object[0]);
            NavigationViewModel.this._navigationState.setValue(NavigationState.PLANNING);
            NavigationViewModel.testPoint = locationInfo.getLatLng();
            int i10 = WhenMappings.$EnumSwitchMapping$0[((NavigationType) NavigationViewModel.this._navigationType.getValue()).ordinal()];
            if (i10 == 1) {
                WalkRouteNodeInfo walkRouteNodeInfo = new WalkRouteNodeInfo();
                walkRouteNodeInfo.setLocation(locationInfo.getLatLng());
                WalkRouteNodeInfo walkRouteNodeInfo2 = new WalkRouteNodeInfo();
                walkRouteNodeInfo2.setLocation(locationInfo2.getLatLng());
                NavigationViewModel.this.mWalkParam = new WalkNaviLaunchParam().startNodeInfo(walkRouteNodeInfo).endNodeInfo(walkRouteNodeInfo2);
                NavigationViewModel.this.planWalkRoute(locationInfo.getLatLng(), locationInfo2.getLatLng());
            } else if (i10 == 2) {
                BikeRouteNodeInfo bikeRouteNodeInfo = new BikeRouteNodeInfo();
                bikeRouteNodeInfo.setLocation(locationInfo.getLatLng());
                BikeRouteNodeInfo bikeRouteNodeInfo2 = new BikeRouteNodeInfo();
                bikeRouteNodeInfo2.setLocation(locationInfo2.getLatLng());
                NavigationViewModel.this.mBikeParam = new BikeNaviLaunchParam().startNodeInfo(bikeRouteNodeInfo).endNodeInfo(bikeRouteNodeInfo2);
                BikeNaviLaunchParam bikeNaviLaunchParam = NavigationViewModel.this.mBikeParam;
                if (bikeNaviLaunchParam != null) {
                    bikeNaviLaunchParam.vehicle(1);
                }
                NavigationViewModel.this.planBikeRoute(locationInfo.getLatLng(), locationInfo2.getLatLng(), 1);
            } else {
                if (i10 != 3) {
                    C16666h.m83504a();
                    return null;
                }
                NavigationViewModel.currentDriveStartPoint = locationInfo;
                NavigationViewModel.currentDriveEndPoint = locationInfo2;
                NavigationViewModel.this.planDriveRoute(locationInfo.getLatLng(), locationInfo2.getLatLng());
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$startWalkNavi$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$startWalkNavi$1", m71961f = "NavigationViewModel.kt", m71962l = {1088}, m71963m = "invokeSuspend")
    public static final class C122321 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ int $naviMode;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122321(int i10, InterfaceC2014e<? super C122321> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$naviMode = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122321(this.$naviMode, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122321) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                try {
                    C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("初始化步行导航引擎", new Object[0]);
                    WalkNavigateHelper walkNavigateHelper = WalkNavigateHelper.getInstance();
                    Context context = BaiduContextProvider.INSTANCE.getContext();
                    final NavigationViewModel navigationViewModel = NavigationViewModel.this;
                    final int i11 = this.$naviMode;
                    walkNavigateHelper.initNaviEngine(context, new IWEngineInitListener() { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel.startWalkNavi.1.1
                        @Override // com.baidu.mapapi.walknavi.adapter.IWEngineInitListener
                        public void engineInitFail() {
                            C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80954b("步行导航引擎初始化失败", new Object[0]);
                            navigationViewModel.mNaviWalkEngineOn = false;
                            WalkNavigateHelper.getInstance().unInitNaviEngine();
                            C20852i.m97865d(C1064x0.m5375a(navigationViewModel), null, null, new NavigationViewModel$startWalkNavi$1$1$engineInitFail$1(navigationViewModel, null), 3, null);
                        }

                        @Override // com.baidu.mapapi.walknavi.adapter.IWEngineInitListener
                        public void engineInitSuccess() {
                            C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("步行导航引擎初始化成功", new Object[0]);
                            navigationViewModel.mNaviWalkEngineOn = true;
                            navigationViewModel.routePlanWithWalkParam(i11);
                        }
                    });
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80955c(e10, "启动步行导航异常", new Object[0]);
                    InterfaceC2057v interfaceC2057v = NavigationViewModel.this._uiEvents;
                    UiEvent.ShowError showError = new UiEvent.ShowError("启动导航失败");
                    this.L$0 = C13441l.m71974a(e10);
                    this.label = 1;
                    if (interfaceC2057v.emit(showError, this) == objM10689f) {
                        return objM10689f;
                    }
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$swapStartEndPoints$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$swapStartEndPoints$1", m71961f = "NavigationViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C122331 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C122331(InterfaceC2014e<? super C122331> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122331(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122331) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            LocationInfo locationInfo = (LocationInfo) NavigationViewModel.this._startPoint.getValue();
            NavigationViewModel.this._startPoint.setValue(NavigationViewModel.this._endPoint.getValue());
            NavigationViewModel.this._endPoint.setValue(locationInfo);
            C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("起终点互换", new Object[0]);
            if (NavigationViewModel.this._startPoint.getValue() != null && NavigationViewModel.this._endPoint.getValue() != null) {
                NavigationViewModel.this.startRoutePlanning();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$switchNavigationType$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$switchNavigationType$1", m71961f = "NavigationViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C122341 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ NavigationType $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122341(NavigationType navigationType, InterfaceC2014e<? super C122341> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$type = navigationType;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122341(this.$type, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122341) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            NavigationViewModel.this._navigationType.setValue(this.$type);
            C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("切换导航类型: " + this.$type, new Object[0]);
            if (NavigationViewModel.this._startPoint.getValue() != null && NavigationViewModel.this._endPoint.getValue() != null) {
                NavigationViewModel.this.startRoutePlanning();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$waitDriveEngineThenRoutePlan$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$waitDriveEngineThenRoutePlan$1", m71961f = "NavigationViewModel.kt", m71962l = {897}, m71963m = "invokeSuspend")
    public static final class C122351 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ int $naviMode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122351(int i10, InterfaceC2014e<? super C122351> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$naviMode = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return NavigationViewModel.this.new C122351(this.$naviMode, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122351) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<DriveNaviEngineCoordinator.EngineState> state = DriveNaviEngineCoordinator.INSTANCE.getState();
                final NavigationViewModel navigationViewModel = NavigationViewModel.this;
                final int i11 = this.$naviMode;
                InterfaceC2028e<? super DriveNaviEngineCoordinator.EngineState> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel.waitDriveEngineThenRoutePlan.1.1
                    public final Object emit(DriveNaviEngineCoordinator.EngineState engineState, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (C15526s.m79938b(engineState, DriveNaviEngineCoordinator.EngineState.Ready.INSTANCE)) {
                            InterfaceC20820b2 interfaceC20820b2 = navigationViewModel.driveEngineStateJob;
                            if (interfaceC20820b2 != null) {
                                InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                            }
                            navigationViewModel.driveEngineStateJob = null;
                            navigationViewModel.routePlanWithDriveParam(i11);
                        } else if (engineState instanceof DriveNaviEngineCoordinator.EngineState.Failed) {
                            InterfaceC20820b2 interfaceC20820b3 = navigationViewModel.driveEngineStateJob;
                            if (interfaceC20820b3 != null) {
                                InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
                            }
                            navigationViewModel.driveEngineStateJob = null;
                            DriveNaviEngineCoordinator.EngineState.Failed failed = (DriveNaviEngineCoordinator.EngineState.Failed) engineState;
                            C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80954b("驾车引擎初始化失败: code=" + failed.getErrorCode() + ", message=" + failed.getMessage(), new Object[0]);
                            navigationViewModel.failDriveNavigation("驾车引擎初始化失败");
                        }
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e) {
                        return emit((DriveNaviEngineCoordinator.EngineState) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e);
                    }
                };
                this.label = 1;
                if (state.mo1397a(interfaceC2028e, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    public NavigationViewModel() {
        InterfaceC2058w<LocationInfo> interfaceC2058wM8759a = C2045m0.m8759a(null);
        this._currentLocation = interfaceC2058wM8759a;
        this.currentLocation = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<LocationInfo> interfaceC2058wM8759a2 = C2045m0.m8759a(null);
        this._startPoint = interfaceC2058wM8759a2;
        this.startPoint = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<LocationInfo> interfaceC2058wM8759a3 = C2045m0.m8759a(null);
        this._endPoint = interfaceC2058wM8759a3;
        this.endPoint = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<NavigationType> interfaceC2058wM8759a4 = C2045m0.m8759a(NavigationType.BIKE);
        this._navigationType = interfaceC2058wM8759a4;
        this.navigationType = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<List<PoiItem>> interfaceC2058wM8759a5 = C2045m0.m8759a(C20803r.m97725l());
        this._poiSearchResults = interfaceC2058wM8759a5;
        this.poiSearchResults = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<NavigationState> interfaceC2058wM8759a6 = C2045m0.m8759a(NavigationState.IDLE);
        this._navigationState = interfaceC2058wM8759a6;
        this.navigationState = C2030f.m8696b(interfaceC2058wM8759a6);
        InterfaceC2058w<BikingRouteLine> interfaceC2058wM8759a7 = C2045m0.m8759a(null);
        this._bikeRouteLine = interfaceC2058wM8759a7;
        this.bikeRouteLine = C2030f.m8696b(interfaceC2058wM8759a7);
        InterfaceC2058w<DrivingRouteLine> interfaceC2058wM8759a8 = C2045m0.m8759a(null);
        this._driveRouteLine = interfaceC2058wM8759a8;
        this.driveRouteLine = C2030f.m8696b(interfaceC2058wM8759a8);
        InterfaceC2058w<WalkingRouteLine> interfaceC2058wM8759a9 = C2045m0.m8759a(null);
        this._walkRouteLine = interfaceC2058wM8759a9;
        this.walkRouteLine = C2030f.m8696b(interfaceC2058wM8759a9);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a10 = C2045m0.m8759a(Boolean.FALSE);
        this._permissionsGranted = interfaceC2058wM8759a10;
        this.permissionsGranted = C2030f.m8696b(interfaceC2058wM8759a10);
        InterfaceC2058w<SearchField> interfaceC2058wM8759a11 = C2045m0.m8759a(SearchField.START);
        this._currentSearchField = interfaceC2058wM8759a11;
        this.currentSearchField = C2030f.m8696b(interfaceC2058wM8759a11);
        InterfaceC2058w<String> interfaceC2058wM8759a12 = C2045m0.m8759a("深圳市");
        this._cityName = interfaceC2058wM8759a12;
        this.cityName = C2030f.m8696b(interfaceC2058wM8759a12);
        InterfaceC2058w<List<PoiItem>> interfaceC2058wM8759a13 = C2045m0.m8759a(C20803r.m97725l());
        this._historyList = interfaceC2058wM8759a13;
        this.historyList = C2030f.m8696b(interfaceC2058wM8759a13);
        InterfaceC2057v<UiEvent> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this._uiEvents = interfaceC2057vM8675a;
        this.uiEvents = C2030f.m8695a(interfaceC2057vM8675a);
        this.firstLocation = true;
        C15836a.f84054a.m80962q(TAG).mo80953a("ViewModel 初始化", new Object[0]);
        initSearch();
        loadHistory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelLocationTimeout() {
        InterfaceC20820b2 interfaceC20820b2 = this.locationTimeoutJob;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.locationTimeoutJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failDriveNavigation(String str) {
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122001(str, null), 3, null);
    }

    private final void initSearch() {
        this.mRoutePlanSearch = RoutePlanSearch.newInstance();
        this.mSuggestionSearch = SuggestionSearch.newInstance();
        this.mGeoCoder = GeoCoder.newInstance();
        setupSuggestionListener();
        setupGeoCoderListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void latLngToAddress(LatLng latLng) {
        try {
            GeoCoder geoCoder = this.mGeoCoder;
            if (geoCoder != null) {
                geoCoder.reverseGeoCode(new ReverseGeoCodeOption().location(latLng));
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "逆地理编码失败", new Object[0]);
        }
    }

    private final InterfaceC20820b2 loadHistory() {
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122031(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void planBikeRoute(LatLng latLng, LatLng latLng2, int i10) {
        try {
            OnGetRoutePlanResultListener onGetRoutePlanResultListener = new OnGetRoutePlanResultListener() { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel$planBikeRoute$listener$1
                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetBikingRouteResult(BikingRouteResult bikingRouteResult) {
                    if (bikingRouteResult == null || bikingRouteResult.getRouteLines() == null || bikingRouteResult.getRouteLines().isEmpty()) {
                        C15836a.f84054a.m80962q("NavigationViewModel").mo80959n("骑行路线规划失败或无结果", new Object[0]);
                        C20852i.m97865d(C1064x0.m5375a(this.this$0), null, null, new C12208xf6ec1f48(this.this$0, null), 3, null);
                        return;
                    }
                    BikingRouteLine bikingRouteLine = bikingRouteResult.getRouteLines().get(0);
                    C15836a.f84054a.m80962q("NavigationViewModel").mo80953a("骑行路线规划成功: " + bikingRouteLine.getDistance() + "米, " + bikingRouteLine.getDuration() + "秒", new Object[0]);
                    NavigationViewModel.currentBikeRouteLine = bikingRouteLine;
                    C20852i.m97865d(C1064x0.m5375a(this.this$0), null, null, new C12209xf6ec1f49(this.this$0, bikingRouteLine, null), 3, null);
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetDrivingRouteResult(DrivingRouteResult drivingRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetIndoorRouteResult(IndoorRouteResult indoorRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetIntegralRouteResult(IntegralRouteResult integralRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetMassTransitRouteResult(MassTransitRouteResult massTransitRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetTransitRouteResult(TransitRouteResult transitRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetWalkingRouteResult(WalkingRouteResult walkingRouteResult) {
                }
            };
            RoutePlanSearch routePlanSearch = this.mRoutePlanSearch;
            if (routePlanSearch != null) {
                routePlanSearch.setOnGetRoutePlanResultListener(onGetRoutePlanResultListener);
            }
            PlanNode planNodeWithLocation = PlanNode.withLocation(latLng);
            PlanNode planNodeWithLocation2 = PlanNode.withLocation(latLng2);
            RoutePlanSearch routePlanSearch2 = this.mRoutePlanSearch;
            if (routePlanSearch2 != null) {
                routePlanSearch2.bikingSearch(new BikingRoutePlanOption().from(planNodeWithLocation).m17060to(planNodeWithLocation2).ridingType(i10));
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "骑行路线规划异常", new Object[0]);
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122071(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void planDriveRoute(LatLng latLng, LatLng latLng2) {
        try {
            C15836a.f84054a.m80962q(TAG).mo80953a("开始驾车路线规划: " + latLng + " -> " + latLng2, new Object[0]);
            OnGetRoutePlanResultListener onGetRoutePlanResultListener = new OnGetRoutePlanResultListener() { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel$planDriveRoute$listener$1
                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetBikingRouteResult(BikingRouteResult bikingRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetDrivingRouteResult(DrivingRouteResult drivingRouteResult) {
                    if (drivingRouteResult == null || drivingRouteResult.getRouteLines() == null || drivingRouteResult.getRouteLines().isEmpty()) {
                        C15836a.f84054a.m80962q("NavigationViewModel").mo80959n("驾车路线规划失败或无结果", new Object[0]);
                        C20852i.m97865d(C1064x0.m5375a(this.this$0), null, null, new C12211xbb117888(this.this$0, null), 3, null);
                        return;
                    }
                    DrivingRouteLine drivingRouteLine = drivingRouteResult.getRouteLines().get(0);
                    C15836a.f84054a.m80962q("NavigationViewModel").mo80953a("驾车路线规划成功: " + drivingRouteLine.getDistance() + "米, " + drivingRouteLine.getDuration() + "秒", new Object[0]);
                    NavigationViewModel.currentDriveRouteLine = drivingRouteLine;
                    C20852i.m97865d(C1064x0.m5375a(this.this$0), null, null, new C12212xbb117889(this.this$0, drivingRouteLine, null), 3, null);
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetIndoorRouteResult(IndoorRouteResult indoorRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetIntegralRouteResult(IntegralRouteResult integralRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetMassTransitRouteResult(MassTransitRouteResult massTransitRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetTransitRouteResult(TransitRouteResult transitRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetWalkingRouteResult(WalkingRouteResult walkingRouteResult) {
                }
            };
            RoutePlanSearch routePlanSearch = this.mRoutePlanSearch;
            if (routePlanSearch != null) {
                routePlanSearch.setOnGetRoutePlanResultListener(onGetRoutePlanResultListener);
            }
            PlanNode planNodeWithLocation = PlanNode.withLocation(latLng);
            PlanNode planNodeWithLocation2 = PlanNode.withLocation(latLng2);
            RoutePlanSearch routePlanSearch2 = this.mRoutePlanSearch;
            if (routePlanSearch2 != null) {
                routePlanSearch2.drivingSearch(new DrivingRoutePlanOption().from(planNodeWithLocation).m17067to(planNodeWithLocation2));
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "驾车路线规划异常", new Object[0]);
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122101(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void planWalkRoute(LatLng latLng, LatLng latLng2) {
        try {
            OnGetRoutePlanResultListener onGetRoutePlanResultListener = new OnGetRoutePlanResultListener() { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel$planWalkRoute$listener$1
                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetBikingRouteResult(BikingRouteResult bikingRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetDrivingRouteResult(DrivingRouteResult drivingRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetIndoorRouteResult(IndoorRouteResult indoorRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetIntegralRouteResult(IntegralRouteResult integralRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetMassTransitRouteResult(MassTransitRouteResult massTransitRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetTransitRouteResult(TransitRouteResult transitRouteResult) {
                }

                @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
                public void onGetWalkingRouteResult(WalkingRouteResult walkingRouteResult) {
                    if (walkingRouteResult == null || walkingRouteResult.getRouteLines() == null || walkingRouteResult.getRouteLines().isEmpty()) {
                        C15836a.f84054a.m80962q("NavigationViewModel").mo80959n("步行路线规划失败或无结果", new Object[0]);
                        C20852i.m97865d(C1064x0.m5375a(this.this$0), null, null, new C12214xe10a3ef(this.this$0, null), 3, null);
                        return;
                    }
                    WalkingRouteLine walkingRouteLine = walkingRouteResult.getRouteLines().get(0);
                    C15836a.f84054a.m80962q("NavigationViewModel").mo80953a("步行路线规划成功: " + walkingRouteLine.getDistance() + "米, " + walkingRouteLine.getDuration() + "秒", new Object[0]);
                    NavigationViewModel.currentWalkRouteLine = walkingRouteLine;
                    C20852i.m97865d(C1064x0.m5375a(this.this$0), null, null, new C12215xe10a3f0(this.this$0, walkingRouteLine, null), 3, null);
                }
            };
            RoutePlanSearch routePlanSearch = this.mRoutePlanSearch;
            if (routePlanSearch != null) {
                routePlanSearch.setOnGetRoutePlanResultListener(onGetRoutePlanResultListener);
            }
            PlanNode planNodeWithLocation = PlanNode.withLocation(latLng);
            PlanNode planNodeWithLocation2 = PlanNode.withLocation(latLng2);
            RoutePlanSearch routePlanSearch2 = this.mRoutePlanSearch;
            if (routePlanSearch2 != null) {
                routePlanSearch2.walkingSearch(new WalkingRoutePlanOption().from(planNodeWithLocation).m17103to(planNodeWithLocation2));
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "步行路线规划异常", new Object[0]);
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122131(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeDriveRoutePlanRequest() {
        Handler handler = this.driveRoutePlanHandler;
        if (handler != null) {
            BaiduNaviManagerFactory.getRoutePlanManager().removeRequestByHandler(handler);
        }
        this.driveRoutePlanHandler = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void routePlanWithBikeParam(final int i10) {
        BikeNavigateHelper.getInstance().routePlanWithRouteNode(this.mBikeParam, new IBRoutePlanListener() { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel.routePlanWithBikeParam.1
            @Override // com.baidu.mapapi.bikenavi.adapter.IBRoutePlanListener
            public void onRoutePlanFail(BikeRoutePlanError bikeRoutePlanError) {
                C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80954b("骑行导航算路失败: " + bikeRoutePlanError, new Object[0]);
                C20852i.m97865d(C1064x0.m5375a(NavigationViewModel.this), null, null, new NavigationViewModel$routePlanWithBikeParam$1$onRoutePlanFail$1(NavigationViewModel.this, null), 3, null);
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRoutePlanListener
            public void onRoutePlanStart() {
                C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("骑行导航算路开始", new Object[0]);
                NavigationViewModel.this.mNaviBikeNaviPlanOn = true;
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRoutePlanListener
            public void onRoutePlanSuccess() {
                C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("骑行导航算路成功", new Object[0]);
                InterfaceC18152a interfaceC18152a = NavigationViewModel.this.deviceNavController;
                if (interfaceC18152a != null) {
                    interfaceC18152a.mo70759b(2);
                }
                C20852i.m97865d(C1064x0.m5375a(NavigationViewModel.this), null, null, new C12217xe015af4c(NavigationViewModel.this, i10, null), 3, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void routePlanWithDriveParam(final int i10) {
        removeDriveRoutePlanRequest();
        LocationInfo value = currentDriveStartPoint;
        if (value == null) {
            value = this._startPoint.getValue();
        }
        LocationInfo value2 = currentDriveEndPoint;
        if (value2 == null) {
            value2 = this._endPoint.getValue();
        }
        if (value == null || value2 == null) {
            failDriveNavigation("起终点无效");
            return;
        }
        currentDriveStartPoint = value;
        currentDriveEndPoint = value2;
        BNRoutePlanNode bNRoutePlanNodeBuild = new BNRoutePlanNode.Builder().latitude(value.getLatLng().latitude).longitude(value.getLatLng().longitude).name(value.getAddress()).build();
        BNRoutePlanNode bNRoutePlanNodeBuild2 = new BNRoutePlanNode.Builder().latitude(value2.getLatLng().latitude).longitude(value2.getLatLng().longitude).name(value2.getAddress()).build();
        final C15504g0 c15504g0 = new C15504g0();
        final Looper mainLooper = Looper.getMainLooper();
        Handler handler = new Handler(mainLooper) { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel$routePlanWithDriveParam$handler$1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                message.getClass();
                int i11 = message.what;
                if (i11 == 1000) {
                    C15836a.f84054a.m80962q("NavigationViewModel").mo80953a("驾车专业导航算路开始", new Object[0]);
                    return;
                }
                if (i11 != 8000) {
                    if (i11 == 1002) {
                        C15836a.f84054a.m80962q("NavigationViewModel").mo80953a("驾车专业导航算路成功", new Object[0]);
                        return;
                    } else {
                        if (i11 != 1003) {
                            return;
                        }
                        C15836a.f84054a.m80962q("NavigationViewModel").mo80954b("驾车专业导航算路失败", new Object[0]);
                        this.this$0.removeDriveRoutePlanRequest();
                        this.this$0.failDriveNavigation("驾车导航算路失败");
                        return;
                    }
                }
                C15504g0 c15504g1 = c15504g0;
                if (c15504g1.f83328a) {
                    return;
                }
                c15504g1.f83328a = true;
                C15836a.f84054a.m80962q("NavigationViewModel").mo80953a("驾车专业导航进入导航页", new Object[0]);
                this.this$0.driveRoutePlanHandler = null;
                InterfaceC18152a interfaceC18152a = this.this$0.deviceNavController;
                if (interfaceC18152a != null) {
                    interfaceC18152a.mo70759b(2);
                }
                C20852i.m97865d(C1064x0.m5375a(this.this$0), null, null, new C12218x78338122(this.this$0, i10, null), 3, null);
            }
        };
        this.driveRoutePlanHandler = handler;
        if (BaiduNaviManagerFactory.getRoutePlanManager().routePlan(C20803r.m97728o(bNRoutePlanNodeBuild, bNRoutePlanNodeBuild2), 1, new Bundle(), handler)) {
            return;
        }
        removeDriveRoutePlanRequest();
        failDriveNavigation("驾车导航算路失败");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void routePlanWithWalkParam(final int i10) {
        WalkNavigateHelper.getInstance().routePlanWithRouteNode(this.mWalkParam, new IWRoutePlanListener() { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel.routePlanWithWalkParam.1
            @Override // com.baidu.mapapi.walknavi.adapter.IWRoutePlanListener
            public void onRoutePlanFail(WalkRoutePlanError walkRoutePlanError) {
                C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80954b("步行导航算路失败: " + walkRoutePlanError, new Object[0]);
                C20852i.m97865d(C1064x0.m5375a(NavigationViewModel.this), null, null, new NavigationViewModel$routePlanWithWalkParam$1$onRoutePlanFail$1(NavigationViewModel.this, null), 3, null);
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRoutePlanListener
            public void onRoutePlanStart() {
                C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("步行导航算路开始", new Object[0]);
                NavigationViewModel.this.mNaviWalkNaviPlanOn = true;
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRoutePlanListener
            public void onRoutePlanSuccess() {
                C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("步行导航算路成功", new Object[0]);
                InterfaceC18152a interfaceC18152a = NavigationViewModel.this.deviceNavController;
                if (interfaceC18152a != null) {
                    interfaceC18152a.mo70759b(2);
                }
                C20852i.m97865d(C1064x0.m5375a(NavigationViewModel.this), null, null, new C12220x5d50b134(NavigationViewModel.this, i10, null), 3, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
    
        if (r8 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object saveToHistory(PoiItem poiItem, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C122211 c122211;
        NavigationHistoryItem navigationHistoryItemFromPoiItem;
        if (interfaceC2014e instanceof C122211) {
            c122211 = (C122211) interfaceC2014e;
            int i10 = c122211.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c122211.label = i10 - Integer.MIN_VALUE;
            } else {
                c122211 = new C122211(interfaceC2014e);
            }
        } else {
            c122211 = new C122211(interfaceC2014e);
        }
        Object objLoadHistory = c122211.result;
        Object objM10689f = C2524c.m10689f();
        int i11 = c122211.label;
        if (i11 == 0) {
            C20234p.m95621b(objLoadHistory);
            navigationHistoryItemFromPoiItem = NavigationHistoryItem.Companion.fromPoiItem(poiItem);
            NavigationHistoryRepository navigationHistoryRepository = NavigationHistoryRepository.INSTANCE;
            c122211.L$0 = poiItem;
            c122211.L$1 = C13441l.m71974a(navigationHistoryItemFromPoiItem);
            c122211.label = 1;
            if (navigationHistoryRepository.saveToHistory(navigationHistoryItemFromPoiItem, c122211) != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 == 1) {
            NavigationHistoryItem navigationHistoryItem = (NavigationHistoryItem) c122211.L$1;
            PoiItem poiItem2 = (PoiItem) c122211.L$0;
            C20234p.m95621b(objLoadHistory);
            navigationHistoryItemFromPoiItem = navigationHistoryItem;
            poiItem = poiItem2;
        } else {
            if (i11 != 2) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            poiItem = (PoiItem) c122211.L$0;
            C20234p.m95621b(objLoadHistory);
        }
        InterfaceC2058w<List<PoiItem>> interfaceC2058w = this._historyList;
        List list = (List) objLoadHistory;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((NavigationHistoryItem) it.next()).toPoiItem());
        }
        interfaceC2058w.setValue(arrayList);
        C15836a.f84054a.m80962q(TAG).mo80953a("保存到历史记录: " + poiItem.getName(), new Object[0]);
        return C20221e0.f100007a;
        NavigationHistoryRepository navigationHistoryRepository2 = NavigationHistoryRepository.INSTANCE;
        c122211.L$0 = poiItem;
        c122211.L$1 = C13441l.m71974a(navigationHistoryItemFromPoiItem);
        c122211.label = 2;
        objLoadHistory = navigationHistoryRepository2.loadHistory(c122211);
    }

    private final void setupGeoCoderListener() {
        GeoCoder geoCoder = this.mGeoCoder;
        if (geoCoder != null) {
            geoCoder.setOnGetGeoCodeResultListener(new OnGetGeoCoderResultListener() { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel.setupGeoCoderListener.1
                @Override // com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener
                public void onGetGeoCodeResult(GeoCodeResult geoCodeResult) {
                }

                @Override // com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener
                public void onGetReverseGeoCodeResult(ReverseGeoCodeResult reverseGeoCodeResult) {
                    if (reverseGeoCodeResult == null || reverseGeoCodeResult.error != SearchResult.ERRORNO.NO_ERROR) {
                        C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80959n("找不到该地址", new Object[0]);
                        return;
                    }
                    ReverseGeoCodeResult.AddressComponent addressDetail = reverseGeoCodeResult.getAddressDetail();
                    if (addressDetail != null) {
                        C20852i.m97865d(C1064x0.m5375a(NavigationViewModel.this), null, null, new C12225xcb632e77(NavigationViewModel.this, TextUtils.isEmpty(addressDetail.city) ? "深圳市" : addressDetail.city, null), 3, null);
                    }
                }
            });
        }
    }

    private final void setupSuggestionListener() {
        SuggestionSearch suggestionSearch = this.mSuggestionSearch;
        if (suggestionSearch != null) {
            suggestionSearch.setOnGetSuggestionResultListener(new OnGetSuggestionResultListener() { // from class: com.zijun.baidu.ui.navigation.NavigationViewModel.setupSuggestionListener.1
                @Override // com.baidu.mapapi.search.sug.OnGetSuggestionResultListener
                public void onGetSuggestionResult(SuggestionResult suggestionResult) {
                    List<SuggestionResult.SuggestionInfo> allSuggestions;
                    if (suggestionResult == null || (allSuggestions = suggestionResult.getAllSuggestions()) == null) {
                        return;
                    }
                    List<SuggestionResult.SuggestionInfo> list = allSuggestions;
                    ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
                    for (SuggestionResult.SuggestionInfo suggestionInfo : list) {
                        String str = suggestionInfo.key;
                        if (str == null) {
                            str = "";
                        }
                        String str2 = suggestionInfo.district;
                        String str3 = str2 != null ? str2 : "";
                        LatLng latLng = suggestionInfo.f19638pt;
                        if (latLng == null) {
                            latLng = new LatLng(0.0d, 0.0d);
                        }
                        arrayList.add(new PoiItem(str, str3, latLng, false, 8, null));
                    }
                    C20852i.m97865d(C1064x0.m5375a(NavigationViewModel.this), null, null, new C12227xc98709cf(NavigationViewModel.this, arrayList, null), 3, null);
                    C15836a.f84054a.m80962q(NavigationViewModel.TAG).mo80953a("POI搜索结果: " + arrayList.size() + " 条", new Object[0]);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC20820b2 startBikeNavi(int i10) {
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122281(i10, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startDriveNavi(int i10) {
        InterfaceC20820b2 interfaceC20820b2 = this.driveEngineStateJob;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this._navigationState.setValue(NavigationState.PLANNING);
        DriveNaviEngineCoordinator driveNaviEngineCoordinator = DriveNaviEngineCoordinator.INSTANCE;
        DriveNaviEngineCoordinator.EngineState value = driveNaviEngineCoordinator.getState().getValue();
        if (C15526s.m79938b(value, DriveNaviEngineCoordinator.EngineState.Ready.INSTANCE)) {
            routePlanWithDriveParam(i10);
            return;
        }
        if (C15526s.m79938b(value, DriveNaviEngineCoordinator.EngineState.Initializing.INSTANCE)) {
            waitDriveEngineThenRoutePlan(i10);
            return;
        }
        if (C15526s.m79938b(value, DriveNaviEngineCoordinator.EngineState.Uninitialized.INSTANCE)) {
            driveNaviEngineCoordinator.preWarm(BaiduContextProvider.INSTANCE.getContext());
            waitDriveEngineThenRoutePlan(i10);
            return;
        }
        if (!(value instanceof DriveNaviEngineCoordinator.EngineState.Failed)) {
            C16666h.m83504a();
            return;
        }
        DriveNaviEngineCoordinator.EngineState.Failed failed = (DriveNaviEngineCoordinator.EngineState.Failed) value;
        C15836a.f84054a.m80962q(TAG).mo80954b("驾车引擎不可用: code=" + failed.getErrorCode() + ", message=" + failed.getMessage(), new Object[0]);
        failDriveNavigation("驾车引擎不可用");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startLocationTimeout() {
        InterfaceC20820b2 interfaceC20820b2 = this.locationTimeoutJob;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.locationTimeoutJob = C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122291(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC20820b2 startWalkNavi(int i10) {
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122321(i10, null), 3, null);
    }

    private final void waitDriveEngineThenRoutePlan(int i10) {
        this.driveEngineStateJob = C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122351(i10, null), 3, null);
    }

    public final void cleanup() {
        C15836a.f84054a.m80962q(TAG).mo80953a("清理资源", new Object[0]);
        cancelLocationTimeout();
        InterfaceC20820b2 interfaceC20820b2 = this.driveEngineStateJob;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.driveEngineStateJob = null;
        removeDriveRoutePlanRequest();
        try {
            BDLocationManager.getInstance().stopLoc();
            BDLocationManager.getInstance().removeListener();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "停止定位失败", new Object[0]);
        }
        try {
            RoutePlanSearch routePlanSearch = this.mRoutePlanSearch;
            if (routePlanSearch != null) {
                routePlanSearch.destroy();
            }
            SuggestionSearch suggestionSearch = this.mSuggestionSearch;
            if (suggestionSearch != null) {
                suggestionSearch.destroy();
            }
            GeoCoder geoCoder = this.mGeoCoder;
            if (geoCoder != null) {
                geoCoder.destroy();
            }
        } catch (Exception e11) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e11, "销毁搜索对象失败", new Object[0]);
        }
        try {
            SpeechSynthesizer speechSynthesizer = this.mSpeechSynthesizer;
            if (speechSynthesizer != null) {
                speechSynthesizer.release();
            }
        } catch (Exception e12) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e12, "释放TTS失败", new Object[0]);
        }
        try {
            if (this.mNaviBikeEngineOn) {
                BikeNavigateHelper.getInstance().quit();
                BikeNavigateHelper.getInstance().unInitNaviEngine();
                BikeNavigateHelper.getInstance().onDestroy(true);
            }
            if (this.mNaviWalkEngineOn) {
                WalkNavigateHelper.getInstance().quit();
                WalkNavigateHelper.getInstance().unInitNaviEngine();
                WalkNavigateHelper.getInstance().onDestroy(true);
            }
        } catch (Exception e13) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e13, "清理导航引擎失败", new Object[0]);
        }
    }

    public final InterfaceC2041k0<BikingRouteLine> getBikeRouteLine() {
        return this.bikeRouteLine;
    }

    public final InterfaceC2041k0<String> getCityName() {
        return this.cityName;
    }

    public final InterfaceC2041k0<LocationInfo> getCurrentLocation() {
        return this.currentLocation;
    }

    public final InterfaceC2041k0<SearchField> getCurrentSearchField() {
        return this.currentSearchField;
    }

    public final List<PoiItem> getDisplayPoiList(String str) {
        str.getClass();
        if (str.length() == 0) {
            return this._historyList.getValue();
        }
        List<PoiItem> value = this._poiSearchResults.getValue();
        List<PoiItem> value2 = this._historyList.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value2) {
            PoiItem poiItem = (PoiItem) obj;
            if (C19614g0.m93891Y(poiItem.getName(), str, true) || C19614g0.m93891Y(poiItem.getAddress(), str, true)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C20804s.m97735v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((PoiItem) it.next()).getName());
        }
        Set setM97519H0 = C20771a0.m97519H0(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : value) {
            if (!setM97519H0.contains(((PoiItem) obj2).getName())) {
                arrayList3.add(obj2);
            }
        }
        return C20771a0.m97548n0(arrayList, arrayList3);
    }

    public final InterfaceC2041k0<DrivingRouteLine> getDriveRouteLine() {
        return this.driveRouteLine;
    }

    public final InterfaceC2041k0<LocationInfo> getEndPoint() {
        return this.endPoint;
    }

    public final InterfaceC2041k0<List<PoiItem>> getHistoryList() {
        return this.historyList;
    }

    public final InterfaceC2041k0<NavigationState> getNavigationState() {
        return this.navigationState;
    }

    public final InterfaceC2041k0<NavigationType> getNavigationType() {
        return this.navigationType;
    }

    public final InterfaceC2041k0<Boolean> getPermissionsGranted() {
        return this.permissionsGranted;
    }

    public final InterfaceC2041k0<List<PoiItem>> getPoiSearchResults() {
        return this.poiSearchResults;
    }

    public final InterfaceC2041k0<LocationInfo> getStartPoint() {
        return this.startPoint;
    }

    public final InterfaceC2021a0<UiEvent> getUiEvents() {
        return this.uiEvents;
    }

    public final InterfaceC2041k0<WalkingRouteLine> getWalkRouteLine() {
        return this.walkRouteLine;
    }

    public final InterfaceC20820b2 initLocation() {
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122011(null), 3, null);
    }

    public final InterfaceC20820b2 initTTS(Context context) {
        context.getClass();
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122021(null), 3, null);
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
        C15836a.f84054a.m80962q(TAG).mo80953a("ViewModel onCleared", new Object[0]);
        cleanup();
    }

    public final InterfaceC20820b2 onPermissionResult(boolean z10) {
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122041(z10, null), 3, null);
    }

    public final InterfaceC20820b2 onPoiItemClicked(PoiItem poiItem) {
        poiItem.getClass();
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122051(poiItem, null), 3, null);
    }

    public final InterfaceC20820b2 onStartNavigationClicked() {
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122061(null), 3, null);
    }

    public final void searchPoi(String str) {
        str.getClass();
        if (str.length() == 0) {
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122221(null), 3, null);
            return;
        }
        try {
            SuggestionSearch suggestionSearch = this.mSuggestionSearch;
            if (suggestionSearch != null) {
                suggestionSearch.requestSuggestion(new SuggestionSearchOption().city(this._cityName.getValue()).keyword(str));
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "POI搜索失败", new Object[0]);
        }
    }

    public final InterfaceC20820b2 setCurrentSearchField(SearchField searchField) {
        searchField.getClass();
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122231(searchField, null), 3, null);
    }

    public final boolean shouldFollowGps() {
        LocationInfo value = this._startPoint.getValue();
        if (value == null) {
            return true;
        }
        return C15526s.m79938b(value.getAddress(), "我的位置");
    }

    public final InterfaceC20820b2 startNavigation(int i10) {
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122301(i10, this, null), 3, null);
    }

    public final InterfaceC20820b2 startRoutePlanning() {
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122311(null), 3, null);
    }

    public final InterfaceC20820b2 swapStartEndPoints() {
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122331(null), 3, null);
    }

    public final InterfaceC20820b2 switchNavigationType(NavigationType navigationType) {
        navigationType.getClass();
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new C122341(navigationType, null), 3, null);
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    public static abstract class UiEvent {

        public static final class HideKeyboard extends UiEvent {
            public static final HideKeyboard INSTANCE = new HideKeyboard();

            private HideKeyboard() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof HideKeyboard);
            }

            public int hashCode() {
                return 1704914249;
            }

            public String toString() {
                return "HideKeyboard";
            }
        }

        public static final class HidePoiView extends UiEvent {
            public static final HidePoiView INSTANCE = new HidePoiView();

            private HidePoiView() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof HidePoiView);
            }

            public int hashCode() {
                return 884342381;
            }

            public String toString() {
                return "HidePoiView";
            }
        }

        public static final class NavigateToGuide extends UiEvent {
            private final int naviMode;
            private final NavigationType naviType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToGuide(NavigationType navigationType, int i10) {
                super(null);
                navigationType.getClass();
                this.naviType = navigationType;
                this.naviMode = i10;
            }

            public static /* synthetic */ NavigateToGuide copy$default(NavigateToGuide navigateToGuide, NavigationType navigationType, int i10, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    navigationType = navigateToGuide.naviType;
                }
                if ((i11 & 2) != 0) {
                    i10 = navigateToGuide.naviMode;
                }
                return navigateToGuide.copy(navigationType, i10);
            }

            public final NavigationType component1() {
                return this.naviType;
            }

            public final int component2() {
                return this.naviMode;
            }

            public final NavigateToGuide copy(NavigationType navigationType, int i10) {
                navigationType.getClass();
                return new NavigateToGuide(navigationType, i10);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof NavigateToGuide)) {
                    return false;
                }
                NavigateToGuide navigateToGuide = (NavigateToGuide) obj;
                return this.naviType == navigateToGuide.naviType && this.naviMode == navigateToGuide.naviMode;
            }

            public final int getNaviMode() {
                return this.naviMode;
            }

            public final NavigationType getNaviType() {
                return this.naviType;
            }

            public int hashCode() {
                return (this.naviType.hashCode() * 31) + Integer.hashCode(this.naviMode);
            }

            public String toString() {
                return "NavigateToGuide(naviType=" + this.naviType + ", naviMode=" + this.naviMode + ")";
            }
        }

        public static final class RequestPermissions extends UiEvent {
            public static final RequestPermissions INSTANCE = new RequestPermissions();

            private RequestPermissions() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof RequestPermissions);
            }

            public int hashCode() {
                return 1702356085;
            }

            public String toString() {
                return "RequestPermissions";
            }
        }

        public static final class ShowError extends UiEvent {
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowError(String str) {
                super(null);
                str.getClass();
                this.message = str;
            }

            public static /* synthetic */ ShowError copy$default(ShowError showError, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = showError.message;
                }
                return showError.copy(str);
            }

            public final String component1() {
                return this.message;
            }

            public final ShowError copy(String str) {
                str.getClass();
                return new ShowError(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ShowError) && C15526s.m79938b(this.message, ((ShowError) obj).message);
            }

            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "ShowError(message=" + this.message + ")";
            }
        }

        public static final class ShowNaviModeDialog extends UiEvent {
            public static final ShowNaviModeDialog INSTANCE = new ShowNaviModeDialog();

            private ShowNaviModeDialog() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof ShowNaviModeDialog);
            }

            public int hashCode() {
                return 657973102;
            }

            public String toString() {
                return "ShowNaviModeDialog";
            }
        }

        public static final class ShowPermissionDialog extends UiEvent {
            public static final ShowPermissionDialog INSTANCE = new ShowPermissionDialog();

            private ShowPermissionDialog() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof ShowPermissionDialog);
            }

            public int hashCode() {
                return -1410795756;
            }

            public String toString() {
                return "ShowPermissionDialog";
            }
        }

        public static final class ShowPoiView extends UiEvent {
            public static final ShowPoiView INSTANCE = new ShowPoiView();

            private ShowPoiView() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof ShowPoiView);
            }

            public int hashCode() {
                return 1392912466;
            }

            public String toString() {
                return "ShowPoiView";
            }
        }

        public static final class ShowToast extends UiEvent {
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowToast(String str) {
                super(null);
                str.getClass();
                this.message = str;
            }

            public static /* synthetic */ ShowToast copy$default(ShowToast showToast, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = showToast.message;
                }
                return showToast.copy(str);
            }

            public final String component1() {
                return this.message;
            }

            public final ShowToast copy(String str) {
                str.getClass();
                return new ShowToast(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ShowToast) && C15526s.m79938b(this.message, ((ShowToast) obj).message);
            }

            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "ShowToast(message=" + this.message + ")";
            }
        }

        public static final class UpdateMapRoute extends UiEvent {
            private final NavigationType routeType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateMapRoute(NavigationType navigationType) {
                super(null);
                navigationType.getClass();
                this.routeType = navigationType;
            }

            public static /* synthetic */ UpdateMapRoute copy$default(UpdateMapRoute updateMapRoute, NavigationType navigationType, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    navigationType = updateMapRoute.routeType;
                }
                return updateMapRoute.copy(navigationType);
            }

            public final NavigationType component1() {
                return this.routeType;
            }

            public final UpdateMapRoute copy(NavigationType navigationType) {
                navigationType.getClass();
                return new UpdateMapRoute(navigationType);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof UpdateMapRoute) && this.routeType == ((UpdateMapRoute) obj).routeType;
            }

            public final NavigationType getRouteType() {
                return this.routeType;
            }

            public int hashCode() {
                return this.routeType.hashCode();
            }

            public String toString() {
                return "UpdateMapRoute(routeType=" + this.routeType + ")";
            }
        }

        public static final class ZoomMapToLocation extends UiEvent {
            private final LatLng latLng;
            private final float zoom;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ZoomMapToLocation(LatLng latLng, float f10) {
                super(null);
                latLng.getClass();
                this.latLng = latLng;
                this.zoom = f10;
            }

            public static /* synthetic */ ZoomMapToLocation copy$default(ZoomMapToLocation zoomMapToLocation, LatLng latLng, float f10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    latLng = zoomMapToLocation.latLng;
                }
                if ((i10 & 2) != 0) {
                    f10 = zoomMapToLocation.zoom;
                }
                return zoomMapToLocation.copy(latLng, f10);
            }

            public final LatLng component1() {
                return this.latLng;
            }

            public final float component2() {
                return this.zoom;
            }

            public final ZoomMapToLocation copy(LatLng latLng, float f10) {
                latLng.getClass();
                return new ZoomMapToLocation(latLng, f10);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ZoomMapToLocation)) {
                    return false;
                }
                ZoomMapToLocation zoomMapToLocation = (ZoomMapToLocation) obj;
                return C15526s.m79938b(this.latLng, zoomMapToLocation.latLng) && Float.compare(this.zoom, zoomMapToLocation.zoom) == 0;
            }

            public final LatLng getLatLng() {
                return this.latLng;
            }

            public final float getZoom() {
                return this.zoom;
            }

            public int hashCode() {
                return (this.latLng.hashCode() * 31) + Float.hashCode(this.zoom);
            }

            public String toString() {
                return "ZoomMapToLocation(latLng=" + this.latLng + ", zoom=" + this.zoom + ")";
            }
        }

        public /* synthetic */ UiEvent(C15509j c15509j) {
            this();
        }

        private UiEvent() {
        }
    }
}
