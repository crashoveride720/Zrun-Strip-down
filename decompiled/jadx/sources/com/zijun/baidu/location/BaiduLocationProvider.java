package com.zijun.baidu.location;

import com.baidu.location.BDLocation;
import com.zijun.baidu.p263ui.navigation.BDLocationListener;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import no.InterfaceC16556a;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p467lq.C15836a;
import p610rk.C18158g;
import p610rk.InterfaceC18153b;
import p610rk.InterfaceC18157f;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes5.dex */
public final class BaiduLocationProvider implements InterfaceC18153b {
    public static final Companion Companion = new Companion(null);
    public static final long GPS_WAIT_TIMEOUT_MS = 15000;
    private static final String TAG = "BaiduLocationProvider";
    private InFlightRequest inFlightRequest;
    private final BaiduLocationManagerDelegate locationManager;
    private final Object requestLock;
    private final TimeoutScheduler timeoutScheduler;

    public BaiduLocationProvider() {
        this.requestLock = new Object();
        this.locationManager = new BDLocationManagerDelegate();
        this.timeoutScheduler = new HandlerTimeoutScheduler();
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m66775a(BaiduLocationProvider baiduLocationProvider, C15510j0 c15510j0) {
        C18158g fallbackResult;
        synchronized (baiduLocationProvider.requestLock) {
            InFlightRequest inFlightRequest = baiduLocationProvider.inFlightRequest;
            fallbackResult = inFlightRequest != null ? inFlightRequest.getFallbackResult() : null;
        }
        if (fallbackResult != null) {
            C15836a.f84054a.m80962q(TAG).mo80959n("等待GPS海拔超时(15000ms)，使用无海拔的兜底定位结果", new Object[0]);
            requestLocation$complete(baiduLocationProvider, c15510j0, fallbackResult);
        } else {
            C15836a.f84054a.m80962q(TAG).mo80954b("定位超时(15000ms)，未收到任何有效定位结果", new Object[0]);
            requestLocation$complete(baiduLocationProvider, c15510j0, new C18158g(false, 0.0d, 0.0d, 0.0d, null, null, 0, "定位超时", WebSocketProtocol.PAYLOAD_SHORT, null));
        }
        return C20221e0.f100007a;
    }

    private static final void requestLocation$cleanup(C15510j0<TimeoutScheduler.CancelHandle> c15510j0, BaiduLocationProvider baiduLocationProvider) {
        TimeoutScheduler.CancelHandle cancelHandle = c15510j0.f83335a;
        if (cancelHandle != null) {
            cancelHandle.cancel();
        }
        baiduLocationProvider.locationManager.removeListener();
        baiduLocationProvider.locationManager.stopLoc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLocation$complete(BaiduLocationProvider baiduLocationProvider, C15510j0<TimeoutScheduler.CancelHandle> c15510j0, C18158g c18158g) {
        synchronized (baiduLocationProvider.requestLock) {
            InFlightRequest inFlightRequest = baiduLocationProvider.inFlightRequest;
            if (inFlightRequest == null) {
                return;
            }
            if (inFlightRequest.getHasDeliveredResult()) {
                C15836a.f84054a.m80962q(TAG).mo80953a("单次定位请求已完成，忽略后续结果", new Object[0]);
                return;
            }
            inFlightRequest.setHasDeliveredResult(true);
            baiduLocationProvider.inFlightRequest = null;
            List listM97515D0 = C20771a0.m97515D0(inFlightRequest.getCallbacks());
            requestLocation$cleanup(c15510j0, baiduLocationProvider);
            Iterator it = listM97515D0.iterator();
            while (it.hasNext()) {
                ((InterfaceC18157f) it.next()).mo67323a(c18158g);
            }
        }
    }

    @Override // p610rk.InterfaceC18153b
    public boolean isAvailable() {
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.zijun.baidu.location.TimeoutScheduler$CancelHandle] */
    @Override // p610rk.InterfaceC18153b
    public void requestLocation(InterfaceC18157f interfaceC18157f) {
        interfaceC18157f.getClass();
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(TAG).mo80953a("开始百度定位请求", new Object[0]);
        BDLocation lastKnownLocation = this.locationManager.getLastKnownLocation();
        boolean z10 = true;
        boolean z11 = BaiduLocationProviderKt.isUsableCachedLocation(lastKnownLocation) && lastKnownLocation != null && lastKnownLocation.hasAltitude();
        if (z11 && lastKnownLocation != null) {
            aVar.m80962q(TAG).mo80953a("命中带海拔的缓存位置，直接完成单次定位请求", new Object[0]);
            interfaceC18157f.mo67323a(BaiduLocationProviderKt.toLocationResult(lastKnownLocation));
            return;
        }
        synchronized (this.requestLock) {
            try {
                InFlightRequest inFlightRequest = this.inFlightRequest;
                if (inFlightRequest != null) {
                    aVar.m80962q(TAG).mo80953a("复用进行中的单次定位请求", new Object[0]);
                    inFlightRequest.getCallbacks().add(interfaceC18157f);
                    z10 = false;
                } else {
                    this.inFlightRequest = new InFlightRequest(C20803r.m97730q(interfaceC18157f), false, null, 6, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            final C15510j0 c15510j0 = new C15510j0();
            this.locationManager.addListener(new BDLocationListener() { // from class: com.zijun.baidu.location.BaiduLocationProvider$requestLocation$listener$1
                @Override // com.zijun.baidu.p263ui.navigation.BDLocationListener
                public void onReceiveLocation(BDLocation bDLocation) {
                    if (bDLocation == null) {
                        C15836a.f84054a.m80962q("BaiduLocationProvider").mo80954b("定位结果为空", new Object[0]);
                        BaiduLocationProvider.requestLocation$complete(this.this$0, c15510j0, new C18158g(false, 0.0d, 0.0d, 0.0d, null, null, 0, "定位结果为空", WebSocketProtocol.PAYLOAD_SHORT, null));
                        return;
                    }
                    int locType = bDLocation.getLocType();
                    C15836a.a aVar2 = C15836a.f84054a;
                    aVar2.m80962q("BaiduLocationProvider").mo80953a("定位结果: type=" + locType + ", lat=" + bDLocation.getLatitude() + ", lng=" + bDLocation.getLongitude() + ", hasAltitude=" + bDLocation.hasAltitude(), new Object[0]);
                    if (!BaiduLocationProviderKt.isValidRealtimeLocation(bDLocation)) {
                        aVar2.m80962q("BaiduLocationProvider").mo80954b("定位失败，错误码: " + locType, new Object[0]);
                        BaiduLocationProvider.requestLocation$complete(this.this$0, c15510j0, new C18158g(false, 0.0d, 0.0d, 0.0d, null, null, locType, "定位失败，错误码: " + locType, 62, null));
                        return;
                    }
                    if (bDLocation.hasAltitude()) {
                        aVar2.m80962q("BaiduLocationProvider").mo80953a("收到带海拔的定位结果(type=" + locType + ", alt=" + bDLocation.getAltitude() + "m)，完成请求", new Object[0]);
                        BaiduLocationProvider.requestLocation$complete(this.this$0, c15510j0, BaiduLocationProviderKt.toLocationResult(bDLocation));
                        return;
                    }
                    aVar2.m80962q("BaiduLocationProvider").mo80953a("当前结果无海拔(type=" + locType + ")，存为兜底并继续等待GPS定位", new Object[0]);
                    Object obj = this.this$0.requestLock;
                    BaiduLocationProvider baiduLocationProvider = this.this$0;
                    synchronized (obj) {
                        try {
                            InFlightRequest inFlightRequest2 = baiduLocationProvider.inFlightRequest;
                            if (inFlightRequest2 != null) {
                                inFlightRequest2.setFallbackResult(BaiduLocationProviderKt.toLocationResult(bDLocation));
                            }
                            C20221e0 c20221e0 = C20221e0.f100007a;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            });
            c15510j0.f83335a = this.timeoutScheduler.postDelayed(GPS_WAIT_TIMEOUT_MS, new InterfaceC16556a() { // from class: com.zijun.baidu.location.a
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return BaiduLocationProvider.m66775a(this.f69402a, c15510j0);
                }
            });
            if (BaiduLocationSingleShotPolicyKt.shouldStartRealtimeLocation(z11, false)) {
                this.locationManager.startLoc();
            }
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    public BaiduLocationProvider(BaiduLocationManagerDelegate baiduLocationManagerDelegate, TimeoutScheduler timeoutScheduler) {
        baiduLocationManagerDelegate.getClass();
        timeoutScheduler.getClass();
        this.requestLock = new Object();
        this.locationManager = baiduLocationManagerDelegate;
        this.timeoutScheduler = timeoutScheduler;
    }
}
